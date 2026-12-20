package com.dhanantry.scapeandrunparasites.entity.projectile;

import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityParasiteBase;
import com.dhanantry.scapeandrunparasites.entity.monster.adapted.EntityRanracAdapted;
import com.dhanantry.scapeandrunparasites.entity.monster.primitive.EntityRanrac;
import com.dhanantry.scapeandrunparasites.init.SRPBlocks;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Blocks;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;

public class EntityProjectilePullball extends EntitySRPProjectile {
   private EntityLivingBase ranrac;
   private byte type;

   public EntityProjectilePullball(World worldIn) {
      super(worldIn);
      this.func_70105_a(0.3F, 0.3F);
   }

   public EntityProjectilePullball(World worldIn, EntityLivingBase shooter, double accelX, double accelY, double accelZ, byte t) {
      super(worldIn, shooter, accelX, accelY, accelZ);
      this.func_70105_a(0.3F, 0.3F);
      this.ranrac = shooter;
      this.type = t;
   }

   protected EnumParticleTypes func_184563_j() {
      return EnumParticleTypes.EXPLOSION_NORMAL;
   }

   protected void func_70227_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         if (result.field_72308_g != null) {
            if (result.field_72308_g instanceof EntityLivingBase) {
            }
         } else {
            this.setWebsAround();
         }

         this.func_70106_y();
      }

   }

   public void func_70071_h_() {
      super.func_70071_h_();
      if (this.field_70173_aa == 5) {
         switch (this.type) {
            case 1:
               this.field_70232_b *= (double)2.0F;
               this.field_70230_d *= (double)2.0F;
               break;
            case 2:
               this.field_70232_b *= (double)4.0F;
               this.field_70230_d *= (double)4.0F;
         }
      }

      if (!this.field_70170_p.field_72995_K) {
         switch (this.type) {
            case 1:
               this.pRanrac();
               break;
            case 2:
               this.aRanrac();
         }
      }

   }

   private void pRanrac() {
      if (this.field_70235_a instanceof EntityRanrac) {
         if (this.field_70235_a != null && !((EntityRanrac)this.field_70235_a).hasTargetedEntity()) {
            AxisAlignedBB axisalignedbb = (new AxisAlignedBB(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70165_t + (double)1.0F, this.field_70163_u + (double)1.0F, this.field_70161_v + (double)1.0F)).func_186662_g((double)2.0F);

            for(EntityLivingBase mob : this.field_70170_p.func_72872_a(EntityLivingBase.class, axisalignedbb)) {
               if (!(mob instanceof EntityParasiteBase) && this.field_70235_a.func_70685_l(mob)) {
                  EntityRanrac ra = (EntityRanrac)this.field_70235_a;
                  if (mob == ra.func_70638_az()) {
                     if (!mob.func_70089_S()) {
                        this.func_70106_y();
                        return;
                     }

                     ra.setParasiteStatus(3);
                     mob.func_70690_d(new PotionEffect(MobEffects.field_76421_d, 60, 2, false, false));
                     ra.setTargetedEntity(mob.func_145782_y());
                     ra.func_70661_as().func_75497_a(mob, (double)0.0F);
                     ra.resetPullSkill();
                  }
               }
            }

         } else {
            this.func_70106_y();
         }
      }
   }

   private void aRanrac() {
      if (this.field_70235_a instanceof EntityRanracAdapted) {
         if (this.field_70235_a != null && !((EntityRanracAdapted)this.field_70235_a).hasTargetedEntity()) {
            AxisAlignedBB axisalignedbb = (new AxisAlignedBB(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70165_t + (double)1.0F, this.field_70163_u + (double)1.0F, this.field_70161_v + (double)1.0F)).func_186662_g((double)2.5F);

            for(EntityLivingBase mob : this.field_70170_p.func_72872_a(EntityLivingBase.class, axisalignedbb)) {
               if (!(mob instanceof EntityParasiteBase) && this.field_70235_a.func_70685_l(mob)) {
                  EntityRanracAdapted ra = (EntityRanracAdapted)this.field_70235_a;
                  if (mob == ra.func_70638_az()) {
                     if (!mob.func_70089_S()) {
                        this.func_70106_y();
                        return;
                     }

                     ra.setParasiteStatus(3);
                     mob.func_70690_d(new PotionEffect(MobEffects.field_76421_d, 60, 2, false, false));
                     ra.setTargetedEntity(mob.func_145782_y());
                     ra.func_70661_as().func_75497_a(mob, (double)0.0F);
                     ra.resetPullSkill();
                  }
               }
            }

         } else {
            this.func_70106_y();
         }
      }
   }

   private void setWebsAround() {
      int totalWebs = this.field_70146_Z.nextInt(3) + 1;
      int[] positionss = new int[]{-1, 0, 1};

      for(int i = 1; i <= totalWebs; ++i) {
         int pox = positionss[this.field_70146_Z.nextInt(3)];
         int poy = positionss[this.field_70146_Z.nextInt(3)];
         int poz = positionss[this.field_70146_Z.nextInt(3)];
         if (this.field_70170_p.func_180495_p(new BlockPos(this.field_70165_t + (double)pox, this.field_70163_u + (double)poy, this.field_70161_v + (double)poz)).func_177230_c() == Blocks.field_150350_a) {
            this.field_70170_p.func_175656_a(new BlockPos(this.field_70165_t + (double)pox, this.field_70163_u + (double)poy, this.field_70161_v + (double)poz), SRPBlocks.SRPWeb.func_176223_P());
         }
      }

   }
}
