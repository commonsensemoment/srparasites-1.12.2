package com.dhanantry.scapeandrunparasites.entity.monster.abomination;

import com.dhanantry.scapeandrunparasites.entity.ai.EntityAIAttackMeleeStatus;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAINearestAttackableTargetStatus;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAISwimmingDiving;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityPRooter;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityParasiteBase;
import com.dhanantry.scapeandrunparasites.init.SRPPotions;
import com.dhanantry.scapeandrunparasites.init.SRPSounds;
import com.dhanantry.scapeandrunparasites.util.ParasiteEventEntity;
import com.dhanantry.scapeandrunparasites.util.SRPAttributes;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfig;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigMobs;
import com.google.common.base.Predicate;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.passive.EntityWaterMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.World;

public class EntityAboBodies extends EntityParasiteBase {
   protected int leemRange;
   protected int leemRangeEffect;
   protected int leemBalls;
   protected int leemCooldown;
   protected int leemCooldownReset;

   public EntityAboBodies(World worldIn) {
      super(worldIn);
      this.func_70105_a(1.95154F, 2.95F);
      this.field_70715_bh.func_75776_a(4, new EntityAINearestAttackableTargetStatus(this, EntityPlayer.class, 0, true, false, (Predicate)null, SRPConfig.pureSneakPen, SRPConfig.pureInviPen));
      if (SRPConfig.mobattacking) {
         this.field_70715_bh.func_75776_a(4, new EntityAINearestAttackableTargetStatus(this, EntityLiving.class, 0, true, false, new Predicate<EntityLiving>() {
            public boolean apply(@Nullable EntityLiving entity) {
               return !(entity instanceof EntityWaterMob) && !(entity instanceof EntityAnimal) && !(entity instanceof EntityVillager) && !ParasiteEventEntity.checkEntity(entity, SRPConfig.mobattackingBlackList, SRPConfig.mobattackingBlackListWhite);
            }
         }, SRPConfig.pureSneakPen, SRPConfig.pureInviPen));
      }

      this.type = 51;
      this.foodSteal = SRPConfig.pureFoodSteal;
      this.MiniDamage = SRPConfigMobs.nuuhMinDamage;
      this.oneMindDeathValue = SRPConfig.pureOneMindDeathV;
      this.attackSpeedT = 6;
      this.field_70728_aV = SRPAttributes.XP_INFECTED * 3;
      this.damageCap = SRPConfig.nexussiCap;
      this.leemRange = SRPConfigMobs.leemRange;
      this.leemRangeEffect = SRPConfigMobs.leemRangeEffect;
      this.leemBalls = SRPConfigMobs.leemlimit;
      this.leemCooldownReset = SRPConfigMobs.leemCooldown;
      this.valueEvDeath = SRPConfig.nexussiLoosingEPValue;
   }

   public int getParasiteIDRegister() {
      return 325;
   }

   protected void func_184651_r() {
      this.field_70715_bh.func_75776_a(1, new EntityAIHurtByTarget(this, false, new Class[0]));
      this.field_70714_bg.func_75776_a(0, new EntityAISwimmingDiving(this, 0.12));
      this.field_70714_bg.func_75776_a(3, new EntityAIAttackMeleeStatus(this, 1.3, false, (double)-1.0F));
      this.field_70714_bg.func_75776_a(8, new EntityAILookIdle(this));
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(SRPAttributes.NUUH_HEALTH);
      this.func_110148_a(SharedMonsterAttributes.field_188791_g).func_111128_a(SRPAttributes.NUUH_ARMOR);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.211037);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(SRPAttributes.NUUH_ATTACK_DAMAGE);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a(SRPAttributes.NUUH_KD_RESISTANCE);
      this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a((double)32.0F);
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K) {
         if (this.srpTicks == 5) {
            --this.leemCooldown;
         }

         if (this.srpTicks == 10 && this.leemCooldown <= 0) {
            this.leemCooldown = this.leemCooldownReset;
            this.func_70690_d(new PotionEffect(MobEffects.field_76428_l, 100, 3, false, false));
            AxisAlignedBB axisalignedbb = (new AxisAlignedBB(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70165_t + (double)1.0F, this.field_70163_u + (double)1.0F, this.field_70161_v + (double)1.0F)).func_72314_b((double)this.leemRangeEffect, (double)this.leemRangeEffect, (double)this.leemRangeEffect);

            for(EntityParasiteBase mob : this.field_70170_p.func_72872_a(EntityParasiteBase.class, axisalignedbb)) {
               if (mob != this && mob.func_70089_S() && !(mob instanceof EntityPRooter) && mob.getParasiteIDRegister() != 314) {
                  mob.func_70690_d(new PotionEffect(SRPPotions.PIVOT_E, 300, 0, false, false));
                  mob.func_70690_d(new PotionEffect(SRPPotions.PARATE_E, 300, 0, false, false));
                  mob.SetRooter(this);
               }
            }
         }
      }

   }

   public boolean func_70652_k(@Nonnull Entity entityIn) {
      boolean flag = super.func_70652_k(entityIn);
      if (flag) {
      }

      return flag;
   }

   public float func_70047_e() {
      return 0.9F;
   }

   public void func_70690_d(PotionEffect potioneffectIn) {
      if (potioneffectIn.func_188419_a() != SRPPotions.PIVOT_E) {
         super.func_70690_d(potioneffectIn);
      }
   }

   public void func_70645_a(DamageSource cause) {
      super.func_70645_a(cause);
   }

   public IEntityLivingData func_180482_a(DifficultyInstance difficulty, IEntityLivingData livingdata) {
      IEntityLivingData floo = super.func_180482_a(difficulty, livingdata);
      return floo;
   }

   protected SoundEvent func_184639_G() {
      return this.getParasiteStatus() != 0 ? SRPSounds.MOBSILENCE : SRPSounds.BODIES_GROWL;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SRPSounds.BODIES_HURT;
   }

   protected SoundEvent func_184615_bR() {
      return SRPSounds.BODIES_GROWL;
   }

   protected void func_180429_a(BlockPos pos, Block blockIn) {
      this.func_184185_a(this.getStepSound(), this.func_70599_aP(), this.func_70647_i());
   }

   protected SoundEvent getStepSound() {
      return SRPSounds.SMALL_STEPS;
   }
}
