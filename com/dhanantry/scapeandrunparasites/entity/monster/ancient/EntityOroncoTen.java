package com.dhanantry.scapeandrunparasites.entity.monster.ancient;

import com.dhanantry.scapeandrunparasites.client.particle.SRPEnumParticle;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityParasiteBase;
import com.dhanantry.scapeandrunparasites.util.ParasiteEventEntity;
import com.dhanantry.scapeandrunparasites.util.SRPAttributes;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfig;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.World;

public class EntityOroncoTen extends EntityParasiteBase {
   private int ticksGround;
   private int maxMobs;

   public EntityOroncoTen(World worldIn) {
      super(worldIn);
      this.func_70105_a(1.0F, 0.7F);
      this.field_70714_bg.func_85156_a(this.aiWander);
      this.field_70714_bg.func_85156_a(this.folow);
      this.field_70158_ak = true;
      this.canD = SRPConfig.ancientdespawn;
      this.killcount = (double)-10.0F;
      this.type = 62;
   }

   public int getParasiteIDRegister() {
      return 35;
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(SRPAttributes.ORONCO_HEALTH * (double)0.25F);
      this.func_110148_a(SharedMonsterAttributes.field_188791_g).func_111128_a(SRPAttributes.ORONCO_ARMOR * (double)0.25F);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)2.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a((double)64.0F);
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (this.field_70122_E) {
         ++this.ticksGround;
         if (this.ticksGround > 200 && !this.field_70170_p.field_72995_K) {
            if (this.ticksGround % 20 == 0 && this.nearbydangerous() && this.maxMobs < 10) {
               if (ParasiteEventEntity.SummonM(this, new String[]{"srparasites:lodo;1;1"}, 2, this.func_70638_az())) {
                  ++this.maxMobs;
               } else if (this.maxMobs >= 10) {
                  this.func_70106_y();
               }
            }
         } else if (this.field_70170_p.field_72995_K && this.ticksGround > 200) {
            this.spawnParticles(SRPEnumParticle.GCLOUD, 91, 81, 75);
            this.spawnParticles(SRPEnumParticle.GCLOUD, 164, 174, 180);
            this.spawnParticles(SRPEnumParticle.GCLOUD, 91, 81, 75);
            this.spawnParticles(SRPEnumParticle.GCLOUD, 164, 174, 180);
         }
      }

   }

   private boolean nearbydangerous() {
      int k = 0;
      AxisAlignedBB axisalignedbb = (new AxisAlignedBB(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70165_t + (double)1.0F, this.field_70163_u + (double)1.0F, this.field_70161_v + (double)1.0F)).func_186662_g((double)16.0F);

      for(EntityLivingBase mob : this.field_70170_p.func_72872_a(EntityLivingBase.class, axisalignedbb)) {
         if (mob != this && mob instanceof EntityParasiteBase && mob.func_70089_S()) {
            --k;
         } else if (mob.func_70089_S()) {
            ++k;
         }
      }

      return k > 0;
   }

   public void func_180430_e(float distance, float damageMultiplier) {
   }

   public float func_70047_e() {
      return 0.5F;
   }
}
