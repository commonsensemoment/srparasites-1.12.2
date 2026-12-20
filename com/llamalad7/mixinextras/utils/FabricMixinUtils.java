package com.llamalad7.mixinextras.utils;

import org.spongepowered.asm.mixin.extensibility.IMixinConfig;

public class FabricMixinUtils {
   private static final String KEY_COMPATIBILITY = "fabric-compat";

   public static int getCompatibility(IMixinConfig config) {
      return (Integer)CompatibilityHelper.getDecoration(config, "fabric-compat", 0);
   }
}
