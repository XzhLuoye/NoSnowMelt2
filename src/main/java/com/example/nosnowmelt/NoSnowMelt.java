package com.example.nosnowmelt;

import net.neoforged.fml.common.Mod;

/**
 * 本模组没有注册任何方块/物品，全部逻辑由 mixin 完成。
 * 这个类只用来给 FML 一个“模组入口”，并让 ModDevGradle 能把 sources 绑定到这个 modid 上。
 */
@Mod(NoSnowMelt.MOD_ID)
public class NoSnowMelt {
    public static final String MOD_ID = "nosnowmelt";

    public NoSnowMelt() {
    }
}
