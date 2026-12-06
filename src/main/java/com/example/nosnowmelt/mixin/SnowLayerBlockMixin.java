package com.example.nosnowmelt.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.SnowLayerBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 原版逻辑（1.21.1）：
 * <pre>
 * protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
 *     if (level.getBrightness(LightLayer.BLOCK, pos) &gt; 11) {
 *         dropResources(state, level, pos);
 *         level.removeBlock(pos, false);
 *     }
 * }
 * </pre>
 * 也就是“方块光 &gt; 11 时随机刻移除雪层”。在方法开头直接取消，雪层就再也不会被光照融化。
 * 阳光（LightLayer.SKY）本来就不参与这个判断，所以这里只影响火把、萤石、岩浆等方块光源。
 */
@Mixin(SnowLayerBlock.class)
public abstract class SnowLayerBlockMixin {

    @Inject(method = "randomTick", at = @At("HEAD"), cancellable = true)
    private void nosnowmelt$cancelLightMelting(BlockState state, ServerLevel level,
                                               BlockPos pos, RandomSource random, CallbackInfo ci) {
        ci.cancel();
    }
}
