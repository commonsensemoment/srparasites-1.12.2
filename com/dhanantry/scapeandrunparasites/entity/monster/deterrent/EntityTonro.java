package com.dhanantry.scapeandrunparasites.entity.monster.deterrent;

import com.dhanantry.scapeandrunparasites.entity.ai.EntityAIAttackMeleeStatusAOE;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAISkill;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityCutomAttack;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityPStationary;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityParasiteBase;
import com.dhanantry.scapeandrunparasites.entity.monster.EntityWave;
import com.dhanantry.scapeandrunparasites.init.SRPSounds;
import com.dhanantry.scapeandrunparasites.util.SRPAttributes;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfig;
import javax.annotation.Nonnull;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class EntityTonro extends EntityPStationary implements EntityCutomAttack {
   private float attackTimer;
   private boolean up;
   private int border;
   private boolean skillshockwave;

   public EntityTonro(World worldIn) {
      super(worldIn);
      this.func_70105_a(0.7F, 4.5F);
      this.field_70728_aV = SRPAttributes.XP_ADAPTED * 2;
      this.type = 40;
      this.buriedT = (double)7.5F;
      this.damageCap = SRPConfig.turretCap;
      this.pointCap = SRPConfig.turretPointCap;
      this.pointReduction = SRPConfig.turretPointRed;
      this.chanceLearn = SRPConfig.turretChanceLe;
      this.chanceLearnFire = SRPConfig.turretChanceLeFire;
      this.DamageTypeCap = SRPConfig.turretPointDamCap;
      this.MiniDamage = SRPConfig.turretMinDamage;
      this.regen = SRPConfig.turretRegen;
   }

   public int getParasiteIDRegister() {
      return 29;
   }

   protected void func_184651_r() {
      this.field_70715_bh.func_75776_a(1, new EntityAIHurtByTarget(this, true, new Class[0]));
      this.field_70714_bg.func_75776_a(3, new EntityAIAttackMeleeStatusAOE(this, (double)0.0F, false, (double)8.0F, (double)7.0F));
      this.field_70714_bg.func_75776_a(8, new EntityAILookIdle(this));
      this.field_70714_bg.func_75776_a(2, new EntityAISkill(this, 20, 16, 1, true, 1));
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(SRPAttributes.TONRO_HEALTH);
      this.func_110148_a(SharedMonsterAttributes.field_188791_g).func_111128_a(SRPAttributes.TONRO_ARMOR);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(SRPAttributes.TONRO_ATTACK_DAMAGE);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a((double)20.0F);
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (this.up) {
         this.attackTimer = (float)((double)this.attackTimer + 0.15);
         if (this.attackTimer > 1.0F) {
            this.up = false;
         }
      } else {
         this.attackTimer = (float)((double)this.attackTimer - 0.2);
      }

   }

   public boolean func_70652_k(@Nonnull Entity entityIn) {
      boolean flag = super.func_70652_k(entityIn);
      if (flag) {
         entityIn.field_70181_x += 0.5000000059604645;
      }

      return flag;
   }

   public boolean attackEntityAsMobAOE(Entity entityIn) {
      this.up = true;
      this.attackTimer = 0.0F;
      this.field_70170_p.func_72960_a(this, (byte)12);
      boolean flag = false;
      this.func_184185_a(SRPSounds.SWIPE, 3.0F, 1.0F);
      AxisAlignedBB axisalignedbb = (new AxisAlignedBB(entityIn.field_70165_t, entityIn.field_70163_u, entityIn.field_70161_v, entityIn.field_70165_t + (double)1.0F, entityIn.field_70163_u + (double)1.0F, entityIn.field_70161_v + (double)1.0F)).func_186662_g((double)2.0F);

      for(EntityLivingBase mob : this.field_70170_p.func_72872_a(EntityLivingBase.class, axisalignedbb)) {
         if (mob != this && !(mob instanceof EntityParasiteBase) && this.func_70685_l(mob) && this.func_70652_k(mob)) {
            flag = true;
         }
      }

      return flag;
   }

   public float func_70047_e() {
      return 3.8F;
   }

   protected SoundEvent func_184639_G() {
      return this.getParasiteStatus() != 0 ? SRPSounds.MOBSILENCE : SRPSounds.TONRO_GROWL;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return this.field_70146_Z.nextBoolean() && this.getHitStatus() > 0 ? SRPSounds.MOBSILENCE : SRPSounds.TONRO_HURT;
   }

   protected SoundEvent func_184615_bR() {
      return SRPSounds.TONRO_DEATH;
   }

   @SideOnly(Side.CLIENT)
   public float getAttackTimer() {
      return this.attackTimer;
   }

   @SideOnly(Side.CLIENT)
   public void func_70103_a(byte id) {
      if (id == 12) {
         this.up = true;
         this.attackTimer = 0.0F;
      } else if (id == 100) {
         for(int i = 0; i <= 1; ++i) {
            this.spawnParticles(EnumParticleTypes.FLAME);
         }
      } else {
         super.func_70103_a(id);
      }

   }

   public boolean getFinished(byte attID) {
      switch (attID) {
         case 1:
            return this.skillshockwave;
         default:
            return super.getFinished(attID);
      }
   }

   public void setFinished(byte attID, boolean in) {
      switch (attID) {
         case 1:
            this.skillshockwave = in;
            return;
         default:
            super.setFinished(attID, in);
      }
   }

   public void doSpecialSkill(byte id) {
      switch (id) {
         case 1:
            this.shockwave();
            return;
         default:
            super.doSpecialSkill(id);
      }
   }

   private void shockwave() {
      this.setParasiteStatus(10);
      this.func_70661_as().func_75499_g();
      if (this.border == 0) {
         float v = (this.field_70146_Z.nextFloat() - this.field_70146_Z.nextFloat()) * 0.4F + 2.0F;
         this.func_184185_a(this.func_184601_bQ(DamageSource.field_76377_j), 4.0F, v);
         ++this.border;
      } else {
         if (this.border <= 2) {
            this.field_70170_p.func_72960_a(this, (byte)100);
         }

         if (this.field_70173_aa % 20 == 0) {
            ++this.border;
            if (this.func_70638_az() == null) {
               this.skillshockwave = true;
               this.setParasiteStatus(0);
               this.border = 0;
            } else if (this.func_70638_az().field_70163_u != this.field_70163_u) {
               this.skillshockwave = true;
               this.setParasiteStatus(0);
               this.border = 0;
            } else {
               if (this.border == 3) {
                  this.spawnShock();
               }

               if (this.border == 5) {
                  this.spawnShock();
               }

               if (this.border > 6) {
                  this.skillshockwave = true;
                  this.setParasiteStatus(0);
                  this.border = 0;
               }

            }
         }
      }
   }

   private void spawnShock() {
      EntityWave wa = new EntityWave(this.field_70170_p);
      float f19 = MathHelper.func_76126_a(this.field_70177_z * ((float)Math.PI / 180F) - this.field_70704_bt * 0.01F);
      float f14 = 0.17453292F;
      float f16 = MathHelper.func_76134_b(f14);
      float f4 = MathHelper.func_76134_b(this.field_70177_z * ((float)Math.PI / 180F) - this.field_70704_bt * 0.01F);
      wa.func_70634_a(this.field_70165_t + (double)-1.0F * (double)(f19 * 2.0F * f16), this.field_70163_u, this.field_70161_v - (double)-1.0F * (double)(f4 * 2.0F * f16));
      if (!wa.field_70170_p.func_184144_a(wa, wa.func_174813_aQ()).isEmpty()) {
         wa.func_70106_y();
         this.skillshockwave = true;
         this.setParasiteStatus(0);
         this.border = 0;
      } else {
         wa.setDamages(this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e() * 0.3, this.MiniDamage, 1, 12);
         this.field_70170_p.func_72838_d(wa);
         wa.func_70624_b(this.func_70638_az());
      }
   }
}
