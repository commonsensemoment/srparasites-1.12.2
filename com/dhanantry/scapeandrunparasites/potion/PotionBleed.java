package com.dhanantry.scapeandrunparasites.potion;

import com.dhanantry.scapeandrunparasites.util.config.SRPConfigSystems;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.WorldServer;

public class PotionBleed extends SRPEffectBase {
   public PotionBleed(String name, boolean isBadEffectIn, int liquidColorIn, int IconIndexX, int IconIndexY) {
      super(name, isBadEffectIn, liquidColorIn, IconIndexX, IconIndexY);
   }

   public void func_76394_a(EntityLivingBase entity, int amplifier) {
      if (!entity.field_70170_p.field_72995_K) {
         WorldServer ws = (WorldServer)entity.field_70170_p;
         ws.func_180505_a(EnumParticleTypes.DAMAGE_INDICATOR, false, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, 1, 0.15, 0.3, 0.15, (double)0.0F, new int[0]);
         float damage = entity.func_110138_aP() * SRPConfigSystems.bleedingDamage;
         if (entity.field_70165_t != entity.field_70169_q || entity.field_70161_v != entity.field_70166_s) {
            damage *= (float)(amplifier + 1);
         }

         damage = Math.min(damage, SRPConfigSystems.bleedingDamageCap);
         entity.func_70097_a(DamageSource.field_76376_m, damage);
      }
   }
}
