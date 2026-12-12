package com.dhanantry.scapeandrunparasites.entity.monster.derived;

import com.dhanantry.scapeandrunparasites.client.SRPClientParticles;
import com.dhanantry.scapeandrunparasites.entity.EntityOrbVoid;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAIAttackMeleeStatus;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAIKirinBlink;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAISkill;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAISwimmingDiving;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityPCosmical;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityPDerived;
import com.dhanantry.scapeandrunparasites.entity.projectile.EntityProjectileKirinSlash;
import com.dhanantry.scapeandrunparasites.init.SRPSounds;
import com.dhanantry.scapeandrunparasites.util.SRPAttributes;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import javax.annotation.Nonnull;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class EntityKirin extends EntityPDerived {
   private int voidCool;
   private int voidCoolTotal;
   private int floatBob;
   private final ArrayList<KirinPendingSlash> pendingJudgementCuts = new ArrayList();
   private static final int FLOAT_GROUND_SCAN = 24;
   private static final double FLOAT_HOVER_HEIGHT = 0.35;
   private static final double FLOAT_BOB_AMPLITUDE = 0.06;
   private int noGroundTicks = 0;
   private static final double FLOAT_UP_MAX = 0.16;
   private static final double FLOAT_DOWN_MAX = -0.16;
   private static final DataParameter<BlockPos> BLINK_POS;
   private static final DataParameter<Integer> BLINK_TICKS;
   private static final DataParameter<Integer> JUDGEMENT_CUT_CHARGE_TICKS;
   private static final DataParameter<Integer> JUDGEMENT_CUT_AURA_END_TICKS;
   private int limit;
   private int border;
   private boolean skillSummon;
   private boolean skillJudgementCut;
   private int judgementCutSkillTicks;
   private boolean judgementCutQueued;

   public EntityKirin(World worldIn) {
      super(worldIn);
      this.func_70105_a(2.1271334F, 8.85F);
      this.field_70138_W = 1.0F;
      this.field_70714_bg.func_85156_a(this.folow);
      this.voidCoolTotal = 5;
      this.voidCool = this.voidCoolTotal;
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(BLINK_POS, BlockPos.field_177992_a);
      this.field_70180_af.func_187214_a(BLINK_TICKS, 0);
      this.field_70180_af.func_187214_a(JUDGEMENT_CUT_CHARGE_TICKS, 0);
      this.field_70180_af.func_187214_a(JUDGEMENT_CUT_AURA_END_TICKS, 0);
   }

   public void setBlinkCharge(BlockPos pos, int ticks) {
      if (pos == null) {
         pos = BlockPos.field_177992_a;
      }

      this.field_70180_af.func_187227_b(BLINK_POS, pos);
      this.field_70180_af.func_187227_b(BLINK_TICKS, Math.max(0, ticks));
   }

   public void clearBlinkCharge() {
      this.field_70180_af.func_187227_b(BLINK_POS, BlockPos.field_177992_a);
      this.field_70180_af.func_187227_b(BLINK_TICKS, 0);
   }

   public void setJudgementCutChargeTicks(int ticks) {
      this.field_70180_af.func_187227_b(JUDGEMENT_CUT_CHARGE_TICKS, Math.max(0, ticks));
   }

   public int getJudgementCutChargeTicks() {
      return (Integer)this.field_70180_af.func_187225_a(JUDGEMENT_CUT_CHARGE_TICKS);
   }

   public void setJudgementCutAuraEndTicks(int ticks) {
      this.field_70180_af.func_187227_b(JUDGEMENT_CUT_AURA_END_TICKS, Math.max(0, ticks));
   }

   public int getJudgementCutAuraEndTicks() {
      return (Integer)this.field_70180_af.func_187225_a(JUDGEMENT_CUT_AURA_END_TICKS);
   }

   public boolean isChargingJudgementCut() {
      return this.getJudgementCutChargeTicks() > 0 || this.getJudgementCutAuraEndTicks() > 0;
   }

   protected SoundEvent func_184639_G() {
      return this.getParasiteStatus() != 0 ? SRPSounds.MOBSILENCE : SRPSounds.KIRIN_GROWL;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return this.field_70146_Z.nextBoolean() && this.getHitStatus() > 0 ? SRPSounds.MOBSILENCE : SRPSounds.KIRIN_HURT;
   }

   protected SoundEvent func_184615_bR() {
      return SRPSounds.KIRIN_DEATH;
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      if (this.field_70170_p.field_72995_K) {
         int ticks = (Integer)this.field_70180_af.func_187225_a(BLINK_TICKS);
         if (ticks > 0) {
            BlockPos p = (BlockPos)this.field_70180_af.func_187225_a(BLINK_POS);
            if (p != null && !Objects.equals(p, BlockPos.field_177992_a)) {
               float t = 1.0F - (float)ticks / 60.0F;
               double y = (double)p.func_177956_o() + (double)1.5F + (double)t;
               double cx = (double)p.func_177958_n() + (double)0.5F;
               double cz = (double)p.func_177952_p() + (double)0.5F;
               float sizeBig = 6.0F;
               float sizeSmall = 5.5F;
               double base = 0.35;
               double accel = (double)1.25F;
               double spd = base + (double)t * accel;
               float angSmall = (float)((double)this.field_70173_aa * spd % (Math.PI * 2D));
               float angBig = (float)((double)this.field_70173_aa * -spd % (Math.PI * 2D));
               SRPClientParticles.spawnKirinWarning(this.field_70170_p, cx, y, cz, sizeSmall, angSmall, 1);
               SRPClientParticles.spawnKirinWarning(this.field_70170_p, cx, y, cz, sizeBig, angBig, 1);
            }
         }
      }

   }

   public int getParasiteIDRegister() {
      return 67;
   }

   protected void func_184651_r() {
      this.field_70715_bh.func_75776_a(1, new EntityAIHurtByTarget(this, true, new Class[0]));
      this.field_70714_bg.func_75776_a(0, new EntityAISwimmingDiving(this, 0.08));
      this.field_70714_bg.func_75776_a(2, new EntityAIKirinBlink(this));
      this.field_70714_bg.func_75776_a(3, new EntityAIAttackMeleeStatus(this, (double)1.0F, true, (double)0.0F));
      this.field_70714_bg.func_75776_a(2, new EntityAISkill(this, 80, 35, true, 1));
      this.field_70714_bg.func_75776_a(2, new EntityAISkill(this, 80, 35, true, 2));
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(SRPAttributes.KIRIN_HEALTH);
      this.func_110148_a(SharedMonsterAttributes.field_188791_g).func_111128_a(SRPAttributes.KIRIN_ARMOR);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.24);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a(SRPAttributes.KIRIN_KD_RESISTANCE);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(SRPAttributes.KIRIN_ATTACK_DAMAGE);
      this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(SRPConfig.derivedFollow);
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K) {
         this.updateFloating();
         this.updatePendingJudgementCuts();
         int chargeTicks = this.getJudgementCutChargeTicks();
         if (chargeTicks > 0) {
            this.setJudgementCutChargeTicks(chargeTicks - 1);
            if (chargeTicks - 1 <= 0) {
               this.setJudgementCutAuraEndTicks(24);
            }
         }

         int auraEndTicks = this.getJudgementCutAuraEndTicks();
         if (auraEndTicks > 0) {
            this.setJudgementCutAuraEndTicks(auraEndTicks - 1);
         }
      }

      if (this.field_70170_p.field_72995_K) {
         for(int i = 0; i < 4; ++i) {
            this.field_70170_p.func_175688_a(EnumParticleTypes.PORTAL, this.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N * (double)3.0F, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)this.field_70131_O - (double)0.25F, this.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N * (double)3.0F, (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, -this.field_70146_Z.nextDouble(), (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, new int[0]);
         }

         if (this.isChargingJudgementCut()) {
            this.spawnJudgementCutChargeParticles();
         }
      }

   }

   public boolean func_70097_a(@Nonnull DamageSource source, float amount) {
      boolean flag = super.func_70097_a(source, amount);
      if (flag) {
      }

      return flag;
   }

   public boolean func_70652_k(@Nonnull Entity entityIn) {
      boolean flag = super.func_70652_k(entityIn);
      if (flag) {
      }

      return flag;
   }

   public float func_70047_e() {
      return 5.7F;
   }

   public boolean scaryOrbEffect(EntityLivingBase in, int mobs) {
      boolean flag = super.scaryOrbEffect(in, mobs);
      if (flag) {
      }

      return flag;
   }

   public void func_70014_b(NBTTagCompound compound) {
      super.func_70014_b(compound);
   }

   protected float func_70599_aP() {
      return 5.0F;
   }

   public void func_70037_a(NBTTagCompound compound) {
      super.func_70037_a(compound);
   }

   protected EntityPCosmical getThis() {
      return new EntityKirin(this.field_70170_p);
   }

   public boolean getFinished(byte attID) {
      switch (attID) {
         case 1:
            return this.skillSummon;
         case 2:
            return this.skillJudgementCut;
         default:
            return super.getFinished(attID);
      }
   }

   public void setFinished(byte attID, boolean in) {
      switch (attID) {
         case 1:
            this.skillSummon = in;
            return;
         case 2:
            this.skillJudgementCut = in;
            if (!in) {
               this.judgementCutSkillTicks = 0;
               this.judgementCutQueued = false;
            }

            return;
         default:
            super.setFinished(attID, in);
      }
   }

   public void doSpecialSkill(byte id) {
      switch (id) {
         case 1:
            this.summon();
            return;
         case 2:
            this.summonJudgementCutsOnly();
            return;
         default:
            super.doSpecialSkill(id);
      }
   }

   private void summonJudgementCutsOnly() {
      this.field_70181_x = (double)0.0F;
      this.field_70163_u = this.field_70167_r;
      this.setParasiteStatus(30);
      this.func_70661_as().func_75499_g();
      EntityLivingBase target = this.func_70638_az();
      if (!this.getCloneC() && target != null && target.func_70089_S()) {
         if (!this.judgementCutQueued) {
            this.spawnJudgementCuts(target);
            this.judgementCutQueued = true;
         }

         ++this.judgementCutSkillTicks;
         if (this.judgementCutSkillTicks > 80) {
            this.skillJudgementCut = true;
            this.setParasiteStatus(0);
            this.judgementCutSkillTicks = 0;
            this.judgementCutQueued = false;
         }

      } else {
         this.skillJudgementCut = true;
         this.setParasiteStatus(0);
         this.judgementCutSkillTicks = 0;
         this.judgementCutQueued = false;
      }
   }

   public void spawnJudgementCuts(EntityLivingBase target) {
      if (!this.field_70170_p.field_72995_K && target != null && !target.field_70128_L) {
         this.field_70170_p.func_184148_a((EntityPlayer)null, this.field_70165_t, this.field_70163_u + (double)this.field_70131_O * 0.55, this.field_70161_v, SRPSounds.KIRIN_PROJECTILE_CHARGE, SoundCategory.HOSTILE, 4.0F, 0.95F + this.field_70146_Z.nextFloat() * 0.08F);
         int chargeDelayTicks = 60;
         this.setJudgementCutChargeTicks(chargeDelayTicks);
         this.setJudgementCutAuraEndTicks(0);
         boolean targetIsPlayer = target instanceof EntityPlayer;
         int count = 42;
         float damage = targetIsPlayer ? 8.0F : 10.0F;

         for(int i = 0; i < count; ++i) {
            double passAngle = this.field_70146_Z.nextDouble() * Math.PI * (double)2.0F;
            double dirX = Math.cos(passAngle);
            double dirZ = Math.sin(passAngle);
            double beforeTarget = (double)22.0F + this.field_70146_Z.nextDouble() * (double)16.0F;
            double sideOffset;
            double verticalOffset;
            if (targetIsPlayer) {
               float closeRoll = this.field_70146_Z.nextFloat();
               if (closeRoll < 0.55F) {
                  sideOffset = this.getRandomSignedRange(2.4, 5.2);
               } else if (closeRoll < 0.88F) {
                  sideOffset = this.getRandomSignedRange((double)5.5F, (double)10.0F);
               } else {
                  sideOffset = this.getRandomSignedRange((double)10.0F, (double)22.0F);
               }

               float heightRoll = this.field_70146_Z.nextFloat();
               if (heightRoll < 0.62F) {
                  verticalOffset = (this.field_70146_Z.nextDouble() - (double)0.5F) * 2.2;
               } else if (heightRoll < 0.9F) {
                  verticalOffset = (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)5.0F;
               } else {
                  verticalOffset = (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)9.0F;
               }
            } else {
               float closeRoll = this.field_70146_Z.nextFloat();
               if (closeRoll < 0.7F) {
                  sideOffset = (this.field_70146_Z.nextDouble() - (double)0.5F) * 1.2;
               } else if (closeRoll < 0.92F) {
                  sideOffset = (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)3.0F;
               } else {
                  sideOffset = this.getRandomSignedRange((double)4.0F, (double)8.0F);
               }

               float heightRoll = this.field_70146_Z.nextFloat();
               if (heightRoll < 0.75F) {
                  verticalOffset = (this.field_70146_Z.nextDouble() - (double)0.5F) * Math.max((double)1.0F, (double)target.field_70131_O * 0.45);
               } else if (heightRoll < 0.94F) {
                  verticalOffset = (this.field_70146_Z.nextDouble() - (double)0.5F) * Math.max((double)2.0F, (double)target.field_70131_O * 0.8);
               } else {
                  verticalOffset = (this.field_70146_Z.nextDouble() - (double)0.5F) * Math.max((double)3.0F, (double)target.field_70131_O * 1.2);
               }
            }

            float yaw = (float)(Math.atan2(dirX, dirZ) * (double)180.0F / Math.PI);
            float pitch;
            if (targetIsPlayer) {
               if (this.field_70146_Z.nextFloat() < 0.1F) {
                  pitch = -60.0F + this.field_70146_Z.nextFloat() * 120.0F;
               } else {
                  pitch = -14.0F + this.field_70146_Z.nextFloat() * 28.0F;
               }
            } else if (this.field_70146_Z.nextFloat() < 0.08F) {
               pitch = -35.0F + this.field_70146_Z.nextFloat() * 70.0F;
            } else {
               pitch = -8.0F + this.field_70146_Z.nextFloat() * 16.0F;
            }

            float roll = (float)(this.field_70146_Z.nextDouble() * (double)360.0F);
            float length = 110.0F + this.field_70146_Z.nextFloat() * 75.0F;
            int delayTicks = chargeDelayTicks + i + this.field_70146_Z.nextInt(5);
            int growTicks = 4 + this.field_70146_Z.nextInt(8);
            int lifeTicks = 55 + this.field_70146_Z.nextInt(18);
            this.pendingJudgementCuts.add(new KirinPendingSlash(target.func_145782_y(), delayTicks, dirX, dirZ, beforeTarget, sideOffset, verticalOffset, yaw, pitch, roll, length, damage, growTicks, lifeTicks));
         }

      }
   }

   private void updatePendingJudgementCuts() {
      if (!this.field_70170_p.field_72995_K && !this.pendingJudgementCuts.isEmpty()) {
         Iterator<KirinPendingSlash> iterator = this.pendingJudgementCuts.iterator();

         while(iterator.hasNext()) {
            KirinPendingSlash slash = (KirinPendingSlash)iterator.next();
            --slash.delay;
            if (slash.delay <= 0) {
               Entity entity = this.field_70170_p.func_73045_a(slash.targetId);
               if (entity instanceof EntityLivingBase && !entity.field_70128_L) {
                  EntityLivingBase target = (EntityLivingBase)entity;
                  double cx = target.field_70165_t;
                  double var10001 = (double)target.field_70131_O;
                  double cy = target.func_174813_aQ().field_72338_b + var10001 * 0.55;
                  double cz = target.field_70161_v;
                  double sideX = -slash.dirZ;
                  double sideZ = slash.dirX;
                  double x = cx - slash.dirX * slash.beforeTarget + sideX * slash.sideOffset;
                  double y = cy + slash.verticalOffset;
                  double z = cz - slash.dirZ * slash.beforeTarget + sideZ * slash.sideOffset;
                  EntityProjectileKirinSlash entitySlash = new EntityProjectileKirinSlash(this.field_70170_p, this, x, y, z, slash.yaw, slash.pitch, slash.roll, slash.length, slash.damage, 0, slash.growTicks, slash.lifeTicks);
                  this.field_70170_p.func_72838_d(entitySlash);
                  this.field_70170_p.func_184148_a((EntityPlayer)null, x, y, z, SRPSounds.KIRIN_PROJECTILE_SUMMON, SoundCategory.HOSTILE, 0.85F, 0.9F + this.field_70146_Z.nextFloat() * 0.25F);
                  iterator.remove();
               } else {
                  iterator.remove();
               }
            }
         }

      }
   }

   private void spawnJudgementCutChargeParticles() {
      int chargeTicks = this.getJudgementCutChargeTicks();
      float progress = 1.0F - Math.max(0.0F, Math.min((float)chargeTicks / 60.0F, 1.0F));
      int count = 4 + (int)(progress * 6.0F);
      double targetX = this.field_70165_t;
      double targetY = this.field_70163_u + (double)this.field_70131_O * 0.58;
      double targetZ = this.field_70161_v;

      for(int i = 0; i < count; ++i) {
         double angle = this.field_70146_Z.nextDouble() * Math.PI * (double)2.0F;
         double outerRadius = (double)12.0F + this.field_70146_Z.nextDouble() * (double)8.0F;
         double innerRadius = (double)2.0F + this.field_70146_Z.nextDouble() * (double)2.0F;
         double radius = outerRadius + (innerRadius - outerRadius) * (double)progress;
         double spawnX = this.field_70165_t + Math.cos(angle) * radius;
         double spawnY = this.field_70163_u + (double)0.5F + this.field_70146_Z.nextDouble() * ((double)this.field_70131_O + (double)3.0F);
         double spawnZ = this.field_70161_v + Math.sin(angle) * radius;
         this.field_70170_p.func_175688_a(EnumParticleTypes.REDSTONE, spawnX, spawnY, spawnZ, (double)1.0F, (double)1.0F, (double)1.0F, new int[0]);
      }

      if (this.field_70146_Z.nextInt(2) == 0) {
         this.field_70170_p.func_175688_a(EnumParticleTypes.REDSTONE, targetX + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N * 1.6, targetY + (this.field_70146_Z.nextDouble() - (double)0.5F) * 1.4, targetZ + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N * 1.6, (double)1.0F, (double)1.0F, (double)1.0F, new int[0]);
      }

   }

   private void summon() {
      this.field_70181_x = (double)0.0F;
      this.field_70163_u = this.field_70167_r;
      this.setParasiteStatus(30);
      this.func_70661_as().func_75499_g();
      if (this.field_70173_aa % 20 == 0) {
         ++this.border;
         this.field_70170_p.func_72960_a(this, (byte)100);
         if (!this.getCloneC() && this.func_70638_az() != null) {
            if (!this.func_70638_az().func_70089_S()) {
               ++this.border;
            }
         } else {
            this.skillSummon = true;
            this.setParasiteStatus(0);
            this.border = 0;
            this.limit = 0;
         }

         if (this.border == 3) {
            EntityOrbVoid orb = new EntityOrbVoid(this.field_70170_p, this, 8, 80, true);
            orb.func_82149_j(this);
            double off = (double)10.0F;
            orb.field_70163_u += (double)this.field_70131_O + off;
            orb.offsetOrb = off;
            this.field_70170_p.func_72838_d(orb);
            this.func_184185_a(SRPSounds.KIRIN_SHOOT, this.func_70599_aP() * 2.0F, (this.field_70146_Z.nextFloat() - this.field_70146_Z.nextFloat()) * 0.2F + 1.0F);
            this.spawnJudgementCuts(this.func_70638_az());
         }

         if (this.border > 12) {
            this.skillSummon = true;
            this.setParasiteStatus(0);
            this.border = 0;
            this.limit = 0;
         }

      }
   }

   private double getRandomSignedRange(double min, double max) {
      double value = min + this.field_70146_Z.nextDouble() * (max - min);
      return this.field_70146_Z.nextBoolean() ? value : -value;
   }

   private void updateFloating() {
      this.field_70143_R = 0.0F;
      ++this.floatBob;
      double bob = Math.sin((double)(this.field_70173_aa + this.floatBob) * 0.12) * 0.06;
      BlockPos base = new BlockPos(this.field_70165_t, this.field_70163_u + 0.1, this.field_70161_v);
      BlockPos ground = null;

      for(int i = 0; i <= 24; ++i) {
         BlockPos p = base.func_177979_c(i);
         if (this.field_70170_p.func_180495_p(p).func_185917_h()) {
            ground = p;
            break;
         }
      }

      if (ground == null) {
         this.field_70181_x = (double)0.0F;
         ++this.noGroundTicks;
         if (!this.field_70170_p.field_72995_K && this.noGroundTicks >= 40 && EntityAIKirinBlink.tryBlinkToNearbyLand(this, 48, 20)) {
            this.noGroundTicks = 0;
         }

      } else {
         this.noGroundTicks = 0;
         double targetY = (double)ground.func_177956_o() + (double)1.0F + 0.35 + bob;
         double dy = targetY - this.field_70163_u;
         double accel = dy > (double)0.0F ? dy * 0.12 : dy * 0.06;
         this.field_70181_x += accel;
         if (this.field_70181_x > 0.16) {
            this.field_70181_x = 0.16;
         }

         if (this.field_70181_x < -0.16) {
            this.field_70181_x = -0.16;
         }

      }
   }

   static {
      BLINK_POS = EntityDataManager.func_187226_a(EntityKirin.class, DataSerializers.field_187200_j);
      BLINK_TICKS = EntityDataManager.func_187226_a(EntityKirin.class, DataSerializers.field_187192_b);
      JUDGEMENT_CUT_CHARGE_TICKS = EntityDataManager.func_187226_a(EntityKirin.class, DataSerializers.field_187192_b);
      JUDGEMENT_CUT_AURA_END_TICKS = EntityDataManager.func_187226_a(EntityKirin.class, DataSerializers.field_187192_b);
   }

   private static class KirinPendingSlash {
      int targetId;
      int delay;
      double dirX;
      double dirZ;
      double beforeTarget;
      double sideOffset;
      double verticalOffset;
      float yaw;
      float pitch;
      float roll;
      float length;
      float damage;
      int growTicks;
      int lifeTicks;

      KirinPendingSlash(int targetId, int delay, double dirX, double dirZ, double beforeTarget, double sideOffset, double verticalOffset, float yaw, float pitch, float roll, float length, float damage, int growTicks, int lifeTicks) {
         this.targetId = targetId;
         this.delay = delay;
         this.dirX = dirX;
         this.dirZ = dirZ;
         this.beforeTarget = beforeTarget;
         this.sideOffset = sideOffset;
         this.verticalOffset = verticalOffset;
         this.yaw = yaw;
         this.pitch = pitch;
         this.roll = roll;
         this.length = length;
         this.damage = damage;
         this.growTicks = growTicks;
         this.lifeTicks = lifeTicks;
      }
   }
}
