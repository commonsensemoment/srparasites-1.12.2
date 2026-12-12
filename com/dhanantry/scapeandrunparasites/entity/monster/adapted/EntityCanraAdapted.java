package com.dhanantry.scapeandrunparasites.entity.monster.adapted;

import com.dhanantry.scapeandrunparasites.SRPMain;
import com.dhanantry.scapeandrunparasites.client.particle.SRPEnumParticle;
import com.dhanantry.scapeandrunparasites.entity.EntityBody;
import com.dhanantry.scapeandrunparasites.entity.EntityRemain;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAIAttackMeleeRangeSwitch;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAIAttackMeleeStatus;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAIAttackRangedStatus;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAIBlockResidue;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAIEvade;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAIGetFollowers;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAISkill;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAISwimmingDiving;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAIWaterLeapAtTargetStatus;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityBodyParts;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityCanSummon;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityPAdapted;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityParasiteBase;
import com.dhanantry.scapeandrunparasites.entity.monster.EntityTendril;
import com.dhanantry.scapeandrunparasites.entity.monster.primitive.EntityCanra;
import com.dhanantry.scapeandrunparasites.init.SRPPotions;
import com.dhanantry.scapeandrunparasites.init.SRPSounds;
import com.dhanantry.scapeandrunparasites.network.SRPPacketEntityBodyDead;
import com.dhanantry.scapeandrunparasites.util.ParasiteEventEntity;
import com.dhanantry.scapeandrunparasites.util.ParasiteEventWorld;
import com.dhanantry.scapeandrunparasites.util.SRPAttributes;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfig;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigMobs;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigSystems;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigWorld;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAreaEffectCloud;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.IRangedAttackMob;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.init.MobEffects;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class EntityCanraAdapted extends EntityPAdapted implements EntityCanSummon, EntityBodyParts, IRangedAttackMob {
   private EntityBody leftTendril;
   private EntityBody rightTendril;
   private float leftTendrilHealth;
   private float rightTendrilHealth;
   private int totalP;
   private int actualP;
   private int[] mobID;
   private int[] mobPT;
   int vomit;
   private int limit;
   private int border;
   private boolean skillSummon;

   public EntityCanraAdapted(World worldIn) {
      super(worldIn);
      this.totalP = SRPConfigMobs.canraadaptedtotalactivemobs;
      this.actualP = 0;
      this.mobID = new int[this.totalP + SRPConfigMobs.canraadaptedlimit];
      this.mobPT = new int[this.totalP + SRPConfigMobs.canraadaptedlimit];
      this.func_70105_a(1.3F, 3.3F);
      this.field_70138_W = 1.0F;

      for(int i = 0; i < this.mobID.length; ++i) {
         this.mobID[i] = -777;
      }

      this.leftTendril = new EntityBody(this, 0.6F, 1.7F, 1.0F, 0.9F, 1.8F, 1, 1, true);
      this.rightTendril = new EntityBody(this, 0.6F, 1.7F, 1.0F, 0.9F, 1.8F, -1, 2, true);
      this.leftTendrilHealth = (float)((double)this.func_110138_aP() * SRPConfig.tendrilHealth);
      this.rightTendrilHealth = (float)((double)this.func_110138_aP() * SRPConfig.tendrilHealth);
      this.skillSummon = false;
   }

   public int getParasiteIDRegister() {
      return 53;
   }

   protected void func_184651_r() {
      this.field_70715_bh.func_75776_a(1, new EntityAIHurtByTarget(this, true, new Class[0]));
      this.field_70714_bg.func_75776_a(0, new EntityAISwimmingDiving(this, 0.11));
      this.field_70714_bg.func_75776_a(2, new EntityAIWaterLeapAtTargetStatus(this, 0.7F, (double)1.5F, 3, 20, 0));
      this.field_70714_bg.func_75776_a(2, new EntityAISkill(this, 20 * SRPConfigMobs.canraadaptedsummoningcooldown, 16, true, 1));
      this.field_70714_bg.func_75776_a(6, new EntityAIAttackMeleeRangeSwitch(this, 5.0F));
      this.field_70714_bg.func_75776_a(3, new EntityAIAttackMeleeStatus(this, 1.3, false, (double)8.0F));
      this.field_70714_bg.func_75776_a(4, new EntityAIAttackRangedStatus(this, (double)1.0F, 140, 9.0F, false));
      if (SRPConfig.parasiteGenResidue) {
         this.field_70714_bg.func_75776_a(9, new EntityAIBlockResidue(this, 2));
      }

      this.field_70714_bg.func_75776_a(6, new EntityAIGetFollowers(this, 3, 32));
      this.field_70714_bg.func_75776_a(2, new EntityAIEvade(this, 25, 10, (double)4.0F));
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(SRPAttributes.CANRA_HEALTH + SRPAttributes.CANRA_A_HEALTH);
      this.func_110148_a(SharedMonsterAttributes.field_188791_g).func_111128_a(SRPAttributes.CANRA_ARMOR + SRPAttributes.CANRA_A_ARMOR);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.29);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a(SRPAttributes.CANRA_KD_RESISTANCE + SRPAttributes.CANRA_A_KD_RESISTANCE);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(SRPAttributes.CANRA_ATTACK_DAMAGE + SRPAttributes.CANRA_A_ATTACK_DAMAGE);
      this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(SRPConfig.adaptedFollow);
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (this.leftTendrilHealth > 0.0F) {
         this.leftTendril.func_70071_h_();
      }

      if (this.rightTendrilHealth > 0.0F) {
         this.rightTendril.func_70071_h_();
      }

      if (!this.field_70170_p.field_72995_K && this.field_70146_Z.nextInt(2) == 0 && this.field_70173_aa % 60 == 0) {
         boolean flag = false;
         AxisAlignedBB axisalignedbb = (new AxisAlignedBB(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70165_t + (double)1.0F, this.field_70163_u + (double)1.0F, this.field_70161_v + (double)1.0F)).func_186662_g((double)16.0F);

         for(EntityRemain mob : this.field_70170_p.func_72872_a(EntityRemain.class, axisalignedbb)) {
            if (!mob.getActive()) {
               mob.setPlus(SRPConfigMobs.canraadaptedremainplus);
               mob.setHealth(SRPConfigMobs.canraadaptedremainhealth);
               flag = true;
            }
         }

         if (flag) {
            this.func_184185_a(SRPSounds.ACANRA_SPECIAL, 3.0F, 1.0F);
            this.particleStatus((byte)8);
         }
      }

      if (this.field_70170_p.field_72995_K && this.vomit > 0) {
         --this.vomit;

         for(int i = 0; i < 6; ++i) {
            Vec3d vec3d = this.func_70676_i(1.0F);
            double bon = 1.2;
            double offsetX = this.field_70165_t + vec3d.field_72450_a * bon;
            double offsetY = this.field_70163_u + (double)this.func_70047_e() - 0.2;
            double offsetZ = this.field_70161_v + vec3d.field_72449_c * bon;
            double motionX = (double)(-MathHelper.func_76126_a(this.field_70177_z * (float)Math.PI / 180.0F)) * 0.2;
            double motionZ = (double)MathHelper.func_76134_b(this.field_70177_z * (float)Math.PI / 180.0F) * 0.2;
            double motionY = 0.01 + this.field_70146_Z.nextDouble() * 0.1;
            double spreadFactor = (double)0.25F;
            motionX += (this.field_70146_Z.nextDouble() - (double)0.5F) * spreadFactor;
            motionZ += (this.field_70146_Z.nextDouble() - (double)0.5F) * spreadFactor;
            this.spawnParticles(SRPEnumParticle.GCLOUD, 123, 0, 196, offsetX, offsetY, offsetZ, motionX, motionY, motionZ);
         }
      }

   }

   public boolean func_70652_k(@Nonnull Entity entityIn) {
      boolean flag = super.func_70652_k(entityIn);
      if (flag && entityIn instanceof EntityLivingBase) {
         switch (this.getSkin()) {
            case 5:
               SRPPotions.applyStackPotion(SRPPotions.VIRA_E, (EntityLivingBase)entityIn, 100, 0);
               break;
            case 6:
               SRPPotions.applyStackPotion(SRPPotions.BLEED_E, (EntityLivingBase)entityIn, 100, 0);
         }
      }

      return flag;
   }

   public boolean attackEntityBodyFrom(DamageSource source, float amount, int id, boolean notify) {
      if (this.field_70170_p.field_72995_K) {
         return false;
      } else {
         boolean flag = this.func_70097_a(source, amount);
         if (!flag) {
            return false;
         } else {
            if (this.leftTendril.getId() == id) {
               this.leftTendrilHealth -= amount;
               if (this.leftTendrilHealth <= 0.0F) {
                  EntityTendril tendril = new EntityTendril(this.field_70170_p);
                  tendril.setSkin(3);
                  tendril.func_82149_j(this.leftTendril);
                  this.field_70170_p.func_72838_d(tendril);
                  this.field_70170_p.func_72973_f(this.leftTendril);
                  this.field_70170_p.func_72960_a(this, (byte)11);
                  this.cutResistances(SRPConfig.adaptedPointDamCap / 2);
                  SRPMain.network.sendToAll(new SRPPacketEntityBodyDead(this.func_145782_y(), id));
               }
            } else if (this.rightTendril.getId() == id) {
               this.rightTendrilHealth -= amount;
               if (this.rightTendrilHealth <= 0.0F) {
                  EntityTendril tendril = new EntityTendril(this.field_70170_p);
                  tendril.setSkin(3);
                  tendril.func_82149_j(this.rightTendril);
                  this.field_70170_p.func_72838_d(tendril);
                  this.field_70170_p.func_72973_f(this.rightTendril);
                  this.field_70170_p.func_72960_a(this, (byte)22);
                  this.cutResistances(SRPConfig.adaptedPointDamCap / 2);
                  SRPMain.network.sendToAll(new SRPPacketEntityBodyDead(this.func_145782_y(), id));
               }
            }

            return flag;
         }
      }
   }

   public void setBodyPartDead(int id) {
      if (this.leftTendril.getId() == id) {
         this.field_70170_p.func_72973_f(this.leftTendril);
      } else if (this.rightTendril.getId() == id) {
         this.field_70170_p.func_72973_f(this.rightTendril);
      }

   }

   protected void func_82167_n(Entity entityIn) {
      super.func_82167_n(entityIn);
      if (!this.field_70170_p.field_72995_K) {
         if (entityIn instanceof EntityLivingBase && !(entityIn instanceof EntityParasiteBase) && this.getSkin() == 5) {
            SRPPotions.applyStackPotion(SRPPotions.VIRA_E, (EntityLivingBase)entityIn, 100, 0);
         }

      }
   }

   public int getTotalParasites() {
      return this.totalP;
   }

   public int getActualParasites() {
      return this.actualP;
   }

   public void setActualParasites(int i) {
      this.actualP += i;
   }

   public void addID(int id, int points) {
      for(int i = 0; i < this.mobID.length; ++i) {
         if (this.mobID[i] == -777) {
            this.mobID[i] = id;
            this.mobPT[i] = points;
            return;
         }
      }

   }

   public int IDable() {
      int flag = 0;

      for(int i = 0; i < this.mobID.length; ++i) {
         if (this.mobID[i] == -777) {
            ++flag;
         }
      }

      if (flag > this.totalP) {
         flag = this.totalP;
      }

      return flag;
   }

   public void checkID() {
      for(int i = 0; i < this.mobID.length; ++i) {
         if (this.mobID[i] > 0) {
            Entity flag = this.field_70170_p.func_73045_a(this.mobID[i]);
            if (flag == null) {
               this.mobID[i] = -777;
               int negative = this.mobPT[i] * -1;
               this.setActualParasites(negative);
            }
         }
      }

   }

   public int[] getIDList() {
      return null;
   }

   public int[] getPointList() {
      return null;
   }

   public float func_70047_e() {
      return 1.8F;
   }

   public void func_70645_a(DamageSource cause) {
      if (!this.field_70170_p.field_72995_K) {
         if (!SRPConfigWorld.coloniesActivated && !this.canChangeVariant) {
            super.func_70645_a(cause);
         } else if (ParasiteEventWorld.numberofColonies(this.field_70170_p) < 1 && !this.canChangeVariant) {
            super.func_70645_a(cause);
         } else {
            ParasiteEventEntity.checkColony(this.field_70170_p, cause, this);
            ParasiteEventEntity.spawnNext(this, new EntityCanra(this.field_70170_p), true, false);
         }
      }

   }

   protected SoundEvent func_184639_G() {
      return this.getParasiteStatus() != 0 ? SRPSounds.MOBSILENCE : SRPSounds.ACANRA_GROWL;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return this.field_70146_Z.nextBoolean() && this.getHitStatus() > 0 ? SRPSounds.MOBSILENCE : SRPSounds.ACANRA_HURT;
   }

   protected SoundEvent func_184615_bR() {
      return SRPSounds.ACANRA_DEATH;
   }

   public boolean scaryOrbEffect(EntityLivingBase in, int mobs) {
      boolean flag = super.scaryOrbEffect(in, mobs);
      if (flag) {
         ParasiteEventEntity.orbApplyEffects(in, this, SRPConfigMobs.canraadaptedOrbEffects, mobs);
      }

      return flag;
   }

   protected void func_180429_a(BlockPos pos, Block blockIn) {
      this.func_184185_a(SRPSounds.HEAVY_STEPS_TWO, 0.15F, 1.0F);
   }

   public void func_70106_y() {
      if (this.leftTendril != null) {
         this.field_70170_p.func_72973_f(this.leftTendril);
      }

      if (this.rightTendril != null) {
         this.field_70170_p.func_72973_f(this.rightTendril);
      }

      super.func_70106_y();
   }

   public IEntityLivingData func_180482_a(DifficultyInstance difficulty, IEntityLivingData livingdata) {
      IEntityLivingData floo = super.func_180482_a(difficulty, livingdata);
      if (this.field_70146_Z.nextDouble() < SRPConfig.variantChance || this.phaseCreated >= SRPConfigSystems.evolutionParasiteAlwaysVariant || this.canChangeVariant) {
         switch (this.field_70146_Z.nextInt(3)) {
            case 0:
               this.setSkin(5);
               break;
            case 1:
               this.setSkin(6);
               break;
            case 2:
               this.setSkin(7);
         }
      }

      return floo;
   }

   public void func_70014_b(NBTTagCompound compound) {
      super.func_70014_b(compound);
      compound.func_74776_a("parasiteleftTendril", this.leftTendrilHealth);
      compound.func_74776_a("parasiterightTendril", this.rightTendrilHealth);
   }

   public void func_70037_a(NBTTagCompound compound) {
      super.func_70037_a(compound);
      if (compound.func_150297_b("parasiteleftTendril", 99)) {
         this.leftTendrilHealth = compound.func_74760_g("parasiteleftTendril");
         if (this.leftTendrilHealth <= 0.0F) {
            this.field_70170_p.func_72960_a(this, (byte)11);
         }
      }

      if (compound.func_150297_b("parasiterightTendril", 99)) {
         this.rightTendrilHealth = compound.func_74760_g("parasiterightTendril");
         if (this.rightTendrilHealth <= 0.0F) {
            this.field_70170_p.func_72960_a(this, (byte)22);
         }
      }

   }

   @SideOnly(Side.CLIENT)
   public float getLeft() {
      return this.leftTendrilHealth;
   }

   @SideOnly(Side.CLIENT)
   public float getRight() {
      return this.rightTendrilHealth;
   }

   public void func_82196_d(EntityLivingBase target, float distanceFactor) {
      this.field_70170_p.func_72960_a(this, (byte)100);
      Vec3d vec3d = this.func_70676_i(1.0F);
      double bon = (double)6.5F;
      EntityAreaEffectCloud entityareaeffectcloud = new EntityAreaEffectCloud(this.field_70170_p, this.field_70165_t + vec3d.field_72450_a * bon, this.field_70163_u, this.field_70161_v + vec3d.field_72449_c * bon);
      entityareaeffectcloud.func_184483_a(5.0F);
      entityareaeffectcloud.func_184486_b(100);
      entityareaeffectcloud.func_184487_c(-entityareaeffectcloud.func_184490_j() / (float)entityareaeffectcloud.func_184489_o());
      entityareaeffectcloud.func_184496_a(new PotionEffect(SRPPotions.VOMIT_E, 300, 0, false, true));
      entityareaeffectcloud.func_184496_a(new PotionEffect(SRPPotions.VIRA_E, 300, 40, false, true));
      entityareaeffectcloud.func_184496_a(new PotionEffect(MobEffects.field_76437_t, 300, 40, false, true));
      entityareaeffectcloud.func_184496_a(new PotionEffect(MobEffects.field_76438_s, 300, 40, false, true));
      entityareaeffectcloud.func_184496_a(new PotionEffect(SRPPotions.CORRO_E, 300, 40, false, true));
      this.field_70170_p.func_72838_d(entityareaeffectcloud);
      this.lookAt(target);
      this.setWait(60);
   }

   public void func_184724_a(boolean swingingArms) {
   }

   @SideOnly(Side.CLIENT)
   public void func_70103_a(byte id) {
      if (id == 11) {
         this.leftTendrilHealth = 0.0F;
      } else if (id == 22) {
         this.rightTendrilHealth = 0.0F;
      } else if (id == 100) {
         this.vomit = 40;
      } else {
         super.func_70103_a(id);
      }

   }

   public boolean getFinished(byte attID) {
      switch (attID) {
         case 1:
            return this.skillSummon;
         default:
            return super.getFinished(attID);
      }
   }

   public void setFinished(byte attID, boolean in) {
      switch (attID) {
         case 1:
            this.skillSummon = in;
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
         default:
            super.doSpecialSkill(id);
      }
   }

   private void summon() {
      this.setParasiteStatus(10);
      this.func_70661_as().func_75499_g();
      if (this.field_70173_aa % 20 == 0) {
         ++this.border;
         if (this.field_70170_p.func_180495_p(this.func_180425_c()).func_177230_c() instanceof BlockLiquid) {
            this.skillSummon = true;
            this.setParasiteStatus(0);
            this.border = 0;
            this.limit = 0;
         } else {
            this.checkID();
            if (this.getActualParasites() < this.getTotalParasites() && this.limit < SRPConfigMobs.canraadaptedlimit) {
               this.func_184185_a(SRPSounds.ACANRA_SPECIAL, 3.0F, 1.0F);
               if (ParasiteEventEntity.spawnBiomassFromVomit(this, SRPConfigMobs.canraadaptedmoblist, this.func_70638_az())) {
                  ++this.limit;
                  --this.border;
                  this.particleStatus((byte)8);
               }
            } else {
               ++this.border;
            }

            if (this.limit >= SRPConfigMobs.canraadaptedlimit || this.border > 4) {
               this.skillSummon = true;
               this.setParasiteStatus(0);
               this.border = 0;
               this.limit = 0;
            }

         }
      }
   }
}
