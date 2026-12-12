package com.dhanantry.scapeandrunparasites.potion;

import com.dhanantry.scapeandrunparasites.entity.EntityParasiticScent;
import com.dhanantry.scapeandrunparasites.util.ParasiteEventEntity;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigSystems;
import com.dhanantry.scapeandrunparasites.world.SRPSaveData;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.AxisAlignedBB;

public class PotionPrey extends SRPEffectBase {
   public PotionPrey(String name, boolean isBadEffectIn, int liquidColorIn, int IconIndexX, int IconIndexY) {
      super(name, isBadEffectIn, liquidColorIn, IconIndexX, IconIndexY);
   }

   public void func_76394_a(EntityLivingBase entity, int amplifier) {
      if (!entity.field_70170_p.field_72995_K) {
         if (entity instanceof EntityPlayer) {
            EntityPlayer pa = (EntityPlayer)entity;
            if (pa.func_175149_v() || pa.func_184812_l_()) {
               return;
            }
         }

         if (entity.field_70173_aa % 80 == 0) {
            List<Entity> serverList = entity.field_70170_p.field_72996_f;
            int count = 0;

            for(Entity listedEntity : serverList) {
               if (listedEntity instanceof EntityParasiticScent) {
                  ++count;
               }
            }

            if (count > SRPConfigSystems.scentCap) {
               return;
            }

            AxisAlignedBB axisalignedbb = (new AxisAlignedBB(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, entity.field_70165_t + (double)1.0F, entity.field_70163_u + (double)1.0F, entity.field_70161_v + (double)1.0F)).func_186662_g((double)64.0F);

            for(EntityParasiticScent mob : entity.field_70170_p.func_72872_a(EntityParasiticScent.class, axisalignedbb)) {
               if (mob.getTargetToKill() == entity && mob.getCanFollow()) {
                  return;
               }
            }

            byte phase = SRPSaveData.get(entity.field_70170_p, 109).getEvolutionPhase(entity.field_70170_p.field_73011_w.getDimension());
            EntityParasiticScent nut = new EntityParasiticScent(entity.field_70170_p, 1, entity);
            nut.func_82149_j(entity);
            nut.setScentLife(SRPConfigSystems.scentLifeObserver * 20);
            nut.increaseDanger(ParasiteEventEntity.getScentBonus(phase), true);
            nut.setScentReaction(ParasiteEventEntity.getScentReactionBonus(phase), false);
            nut.setCanFollow(true);
            entity.field_70170_p.func_72838_d(nut);
         }

      }
   }
}
