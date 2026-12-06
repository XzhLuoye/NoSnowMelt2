package com.example.nosnowmelt.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.IceBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 冰在方块光下随机刻融化成水。如果你只想关“雪”，不想管冰，
 * 把本类从 nosnowmelt.mixins.json 的 mixins 数组里删掉即可（文件留着不碍事）。
 */
@Mixin(IceBlock.class)
public abstract class IceBlockMixin {

    @Inject(method = "randomTick", at = @At("HEAD"), cancellable = true)
    private void nosnowmelt$cancelIceMelting(BlockState state, ServerLevel level,
                                             BlockPos pos, RandomSource random, CallbackInfo ci) {
        ci.cancel();
    }
}
