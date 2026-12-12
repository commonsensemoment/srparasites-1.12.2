package com.dhanantry.scapeandrunparasites.potion;

import net.minecraft.entity.EntityLivingBase;

public class PotionThornshadeThorns extends SRPEffectBase {
   public PotionThornshadeThorns(String name, boolean isBadEffectIn, int liquidColorIn, int iconIndexX, int iconIndexY) {
      super(name, isBadEffectIn, liquidColorIn, iconIndexX, iconIndexY);
   }

   public void func_76394_a(EntityLivingBase entity, int amplifier) {
   }

   public boolean func_76397_a(int duration, int amplifier) {
      return false;
   }
}
