package com.dhanantry.scapeandrunparasites.entity.projectile;

import com.dhanantry.scapeandrunparasites.entity.EntityOrbBoom;
import com.dhanantry.scapeandrunparasites.entity.EntityToxicCloud;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityPMalleable;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityParasiteBase;
import com.dhanantry.scapeandrunparasites.entity.monster.derived.EntityHeblu;
import com.dhanantry.scapeandrunparasites.init.SRPPotions;
import com.dhanantry.scapeandrunparasites.util.SRPAttributes;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;

public class EntityProjectileAlafhaBall extends EntitySRPProjectile {
   public EntityProjectileAlafhaBall(World worldIn) {
      super(worldIn);
      this.func_70105_a(0.3F, 0.3F);
   }

   public EntityProjectileAlafhaBall(World worldIn, EntityLivingBase shooter, double accelX, double accelY, double accelZ) {
      super(worldIn, shooter, accelX, accelY, accelZ);
      this.func_70105_a(0.3F, 0.3F);
   }

   protected EnumParticleTypes func_184563_j() {
      return EnumParticleTypes.EXPLOSION_NORMAL;
   }

   protected void func_70227_a(RayTraceResult result) {
      if (!this.field_70170_p.field_72995_K) {
         DamageSource damagesource;
         if (this.field_70235_a == null) {
            damagesource = DamageSource.func_76356_a(this, this);
         } else {
            damagesource = DamageSource.func_76356_a(this, this.field_70235_a);
         }

         for(EntityLivingBase entitylivingbase : this.field_70170_p.func_72872_a(EntityLivingBase.class, this.func_174813_aQ().func_72314_b((double)3.0F, (double)3.0F, (double)3.0F))) {
            if (!(entitylivingbase instanceof EntityParasiteBase)) {
               SRPPotions.applyStackPotion(SRPPotions.DLER_E, entitylivingbase, 300, 0);
               entitylivingbase.func_70097_a(damagesource, SRPAttributes.ALAFHA_ATTACK_DAMAGE);
               this.attackEntityAsMobMinimum(entitylivingbase, (EntityParasiteBase)this.field_70235_a);
            }
         }

         this.field_70170_p.func_184148_a((EntityPlayer)null, this.field_70165_t, this.field_70163_u, this.field_70161_v, SoundEvents.field_187539_bB, SoundCategory.BLOCKS, 4.0F, (1.0F + (this.field_70170_p.field_73012_v.nextFloat() - this.field_70170_p.field_73012_v.nextFloat()) * 0.2F) * 0.7F);
         this.spawnLingeringCloud();
         this.func_70106_y();
      }

   }

   private void spawnLingeringCloud() {
      if (this.field_70235_a != null && this.field_70235_a instanceof EntityHeblu) {
         EntityToxicCloud entityareaeffectcloud = new EntityToxicCloud(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v);
         entityareaeffectcloud.setRadius(5.0F, 0.9F);
         entityareaeffectcloud.setDuration(60);
         entityareaeffectcloud.setRadiusPerTick(-entityareaeffectcloud.getRadius() / (float)entityareaeffectcloud.getDuration());
         entityareaeffectcloud.setOwner((EntityParasiteBase)this.field_70235_a);
         entityareaeffectcloud.addEffect(new PotionEffect(SRPPotions.COTH_E, 300, 0, false, true));
         this.field_70170_p.func_72838_d(entityareaeffectcloud);
         this.field_70170_p.func_72960_a(entityareaeffectcloud, (byte)77);
         EntityOrbBoom orb = new EntityOrbBoom(this.field_70170_p, (EntityPMalleable)this.field_70235_a, 15, 1);
         orb.func_82149_j(entityareaeffectcloud);
         this.field_70170_p.func_72838_d(orb);
      } else {
         EntityToxicCloud entityareaeffectcloud = new EntityToxicCloud(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v);
         entityareaeffectcloud.setRadius(2.0F, 0.5F);
         entityareaeffectcloud.setRadiusOnUse(-0.5F);
         entityareaeffectcloud.setWaitTime(30);
         entityareaeffectcloud.setDuration(60);
         entityareaeffectcloud.setRadiusPerTick(-entityareaeffectcloud.getRadius() / (float)entityareaeffectcloud.getDuration());
         entityareaeffectcloud.addEffect(new PotionEffect(SRPPotions.DLER_E, 360, 0, false, false));
         this.field_70170_p.func_72838_d(entityareaeffectcloud);
      }
   }
}
