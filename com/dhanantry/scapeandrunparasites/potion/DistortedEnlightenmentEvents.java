package com.dhanantry.scapeandrunparasites.potion;

import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityParasiteBase;
import com.dhanantry.scapeandrunparasites.entity.monster.derived.EntityHeblu;
import com.dhanantry.scapeandrunparasites.init.SRPPotions;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@EventBusSubscriber(
   modid = "srparasites"
)
public final class DistortedEnlightenmentEvents {
   private DistortedEnlightenmentEvents() {
   }

   @SubscribeEvent
   public static void onLivingHurt(LivingHurtEvent event) {
      EntityLivingBase victim = event.getEntityLiving();
      if (victim != null && !victim.field_70170_p.field_72995_K) {
         Entity trueSource = event.getSource().func_76346_g();
         if (trueSource instanceof EntityLivingBase) {
            EntityLivingBase attacker = (EntityLivingBase)trueSource;
            boolean victimHasEffect = victim.func_70644_a(SRPPotions.DISTORTED_ENLIGHTENMENT_E);
            boolean attackerHasEffect = attacker.func_70644_a(SRPPotions.DISTORTED_ENLIGHTENMENT_E);
            float amount = event.getAmount();
            if (victimHasEffect && isSRPParasite(attacker)) {
               amount *= isDraconite(attacker) ? 5.0F : 0.8F;
            }

            if (attackerHasEffect && isSRPParasite(victim)) {
               amount *= 0.8F;
            }

            event.setAmount(amount);
         }
      }
   }

   private static boolean isSRPParasite(Entity entity) {
      return entity == null ? false : entity instanceof EntityParasiteBase;
   }

   private static boolean isDraconite(Entity entity) {
      return entity == null ? false : entity instanceof EntityHeblu;
   }
}
