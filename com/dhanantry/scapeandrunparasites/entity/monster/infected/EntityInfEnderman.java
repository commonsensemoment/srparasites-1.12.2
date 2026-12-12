package com.dhanantry.scapeandrunparasites.entity.monster.infected;

import com.dhanantry.scapeandrunparasites.entity.EntityHitbox;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAIAttackMeleeStatus;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAISwimmingDiving;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityCanMelt;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityPFeral;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityPInfected;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityParasiteBase;
import com.dhanantry.scapeandrunparasites.entity.monster.feral.EntityFerEnderman;
import com.dhanantry.scapeandrunparasites.entity.monster.inborn.EntityMudo;
import com.dhanantry.scapeandrunparasites.init.SRPPotions;
import com.dhanantry.scapeandrunparasites.init.SRPSounds;
import com.dhanantry.scapeandrunparasites.util.SRPAttributes;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfig;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigMobs;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigSystems;
import com.dhanantry.scapeandrunparasites.util.spawn.ParasiteSummon;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.init.SoundEvents;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntityDamageSourceIndirect;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.living.EnderTeleportEvent;

public class EntityInfEnderman extends EntityPInfected {
   private static final UUID ATTACKING_SPEED_BOOST_ID = UUID.fromString("020E0DFB-87AE-4653-9556-831010E291A0");
   private static final AttributeModifier ATTACKING_SPEED_BOOST;
   private static final DataParameter<Boolean> SCREAMING;
   private static final DataParameter<Boolean> CRAWLING;
   private static final DataParameter<Integer> TEXTURE_VARIANT;
   private static final DataParameter<Boolean> ARIRAL;
   private int lastCreepySound;
   private int targetChangeTime;
   private double targetX;
   private double targetY;
   private double targetZ;
   private int ally;
   private EntityParasiteBase toTele;
   private int toTeleCool;
   private int spotCool;
   private String tpPlayerName;
   private EntityHitbox head;
   private int waterHurtCooldown = 0;

   public EntityInfEnderman(World worldIn) {
      super(worldIn);
      this.func_70105_a(0.6F, 2.3F);
      this.canModRender = 0;
      this.type = 14;
      this.field_70714_bg.func_85156_a(this.folow);
      this.killcount = (double)-10.0F;
      this.field_70138_W = 1.0F;
      this.ally = 0;
      this.tpPlayerName = null;
      this.head = new EntityHitbox(this, 0.0F, 0.0F, 2.3F, 0.6F, 0.6F, 1.25F);
      this.hitboxes = new EntityHitbox[]{this.head};
   }

   public int getParasiteIDRegister() {
      return 59;
   }

   public int canSpawnByIDData() {
      return SRPConfigMobs.infendermanCanSpawnAssimilatedNat;
   }

   protected void func_184651_r() {
      this.field_70715_bh.func_75776_a(1, new EntityAIHurtByTarget(this, true, new Class[0]));
      this.field_70714_bg.func_75776_a(0, new EntityAISwimmingDiving(this, 0.08));
      this.field_70714_bg.func_75776_a(3, new EntityAIAttackMeleeStatus(this, 1.2, false, (double)0.0F));
      this.field_70714_bg.func_75776_a(8, new EntityAILookIdle(this));
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(SRPAttributes.INFENDERMAN_HEALTH);
      this.func_110148_a(SharedMonsterAttributes.field_188791_g).func_111128_a(SRPAttributes.INFENDERMAN_ARMOR);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.3F);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a(SRPAttributes.INFENDERMAN_KD_RESISTANCE);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(SRPAttributes.INFENDERMAN_ATTACK_DAMAGE);
      this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a((double)64.0F);
   }

   public void func_70624_b(@Nullable EntityLivingBase entitylivingbaseIn) {
      boolean flag = this.func_70638_az() == null;
      super.func_70624_b(entitylivingbaseIn);
      IAttributeInstance iattributeinstance = this.func_110148_a(SharedMonsterAttributes.field_111263_d);
      if (entitylivingbaseIn == null) {
         this.targetChangeTime = 0;
         this.field_70180_af.func_187227_b(SCREAMING, false);
         iattributeinstance.func_111124_b(ATTACKING_SPEED_BOOST);
      } else {
         this.targetChangeTime = this.field_70173_aa;
         this.field_70180_af.func_187227_b(SCREAMING, true);
         if (flag) {
            this.spotCool = SRPConfigMobs.infendermansaw;
            if (entitylivingbaseIn instanceof EntityPlayer) {
               if (this.tpPlayerName != null) {
                  if (!this.tpPlayerName.equals(entitylivingbaseIn.func_70005_c_())) {
                     this.tpPlayerName = entitylivingbaseIn.func_70005_c_();
                     this.field_70170_p.func_184148_a((EntityPlayer)null, entitylivingbaseIn.field_70169_q, entitylivingbaseIn.field_70167_r, entitylivingbaseIn.field_70166_s, SRPSounds.INFECTEDENDERMAN_PORTAL, this.func_184176_by(), 0.3F, 1.0F);
                  }
               } else {
                  this.tpPlayerName = entitylivingbaseIn.func_70005_c_();
                  this.field_70170_p.func_184148_a((EntityPlayer)null, entitylivingbaseIn.field_70169_q, entitylivingbaseIn.field_70167_r, entitylivingbaseIn.field_70166_s, SRPSounds.INFECTEDENDERMAN_PORTAL, this.func_184176_by(), 0.3F, 1.0F);
               }
            } else {
               this.tpPlayerName = null;
            }
         }

         if (!iattributeinstance.func_180374_a(ATTACKING_SPEED_BOOST)) {
            iattributeinstance.func_111121_a(ATTACKING_SPEED_BOOST);
         }
      }

   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(TEXTURE_VARIANT, 0);
      this.field_70180_af.func_187214_a(SCREAMING, false);
      this.field_70180_af.func_187214_a(CRAWLING, false);
      this.field_70180_af.func_187214_a(ARIRAL, false);
   }

   public int getTextureVariant() {
      return (Integer)this.field_70180_af.func_187225_a(TEXTURE_VARIANT);
   }

   public void setTextureVariant(int variant) {
      this.field_70180_af.func_187227_b(TEXTURE_VARIANT, variant);
   }

   public void playEndermanSound() {
      if (this.field_70173_aa >= this.lastCreepySound + 400) {
         this.lastCreepySound = this.field_70173_aa;
         if (!this.func_174814_R()) {
            this.field_70170_p.func_184134_a(this.field_70165_t, this.field_70163_u + (double)this.func_70047_e(), this.field_70161_v, SoundEvents.field_187533_aW, this.func_184176_by(), 2.5F, 1.0F, false);
         }
      }

   }

   public void func_70636_d() {
      super.func_70636_d();
      if (this.isCrawling()) {
         this.func_70105_a(0.95F, 1.25F);
      }

      if (this.field_70170_p.field_72995_K) {
         for(int i = 0; i < 2; ++i) {
            this.field_70170_p.func_175688_a(EnumParticleTypes.PORTAL, this.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, this.field_70163_u + this.field_70146_Z.nextDouble() * (double)this.field_70131_O - (double)0.25F, this.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)this.field_70130_N, (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, -this.field_70146_Z.nextDouble(), (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)2.0F, new int[0]);
         }
      } else {
         if (SRPConfigMobs.infendermanWaterDamageEnabled && this.func_70090_H()) {
            if (this.waterHurtCooldown-- <= 0) {
               this.func_70097_a(DamageSource.field_76369_e, 2.0F);
               this.waterHurtCooldown = 20;
               this.func_70690_d(new PotionEffect(MobEffects.field_76437_t, 20, 1, false, true));
            }
         } else {
            this.waterHurtCooldown = 0;
         }

         if (this.func_70638_az() != null && this.field_70173_aa % 20 == 0 && this.func_70068_e(this.func_70638_az()) > Math.pow(SRPAttributes.INFENDERMAN_TP_DIST / (double)2.0F, (double)2.0F) && this.field_70146_Z.nextInt(SRPConfigMobs.infendermantelefreq) == 0 && !this.teleportAllies()) {
            this.teleportRandomly();
         }
      }

      if (!this.field_70170_p.field_72995_K) {
         if (this.ally > 0) {
            ++this.ally;
            this.teleportAlly();
         }

         if (this.spotCool >= 0) {
            --this.spotCool;
         }

         if (this.toTeleCool >= 0) {
            --this.toTeleCool;
         }

         if (this.srpTicks == 10 && this.func_70644_a(SRPPotions.RAGE_E)) {
            this.spotCool = 0;
            this.toTeleCool = 0;
         }
      }

      this.field_70703_bu = false;
   }

   public void updateHitboxes() {
      super.updateHitboxes();
      if (this.head != null) {
         boolean isCrawling = this.isCrawling();
         this.head.setRadius(isCrawling ? 0.9F : 0.0F);
         this.head.setAngle(isCrawling ? 1.6F : 0.0F);
         this.head.func_70634_a(this.head.field_70165_t, this.head.field_70163_u - (double)(isCrawling ? 1.625F : 0.0F), this.head.field_70161_v);
      }

   }

   protected boolean teleportAllies() {
      if (this.ally <= 0 && SRPConfigMobs.infendermanteleally && this.toTeleCool <= 0 && this.spotCool <= 0) {
         EntityLivingBase target = this.func_70638_az();
         if (target == null) {
            return false;
         } else {
            AxisAlignedBB axisalignedbb = (new AxisAlignedBB(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70165_t + (double)1.0F, this.field_70163_u + (double)1.0F, this.field_70161_v + (double)1.0F)).func_186662_g((double)64.0F);
            List<EntityPInfected> moblist = this.field_70170_p.func_72872_a(EntityPInfected.class, axisalignedbb);

            for(EntityPInfected mob : moblist) {
               if (mob != this && mob.func_70638_az() == null && mob.getParasiteType() <= 15 && (!(mob instanceof EntityCanMelt) || !((EntityCanMelt)mob).isMelting()) && !(mob.func_110143_aJ() - SRPConfigMobs.infendermanTeleDamage < 2.0F) && this.teleportToEntity(mob, (double)1.0F)) {
                  this.setCoordTarget(target.field_70165_t, target.field_70163_u, target.field_70161_v);
                  this.toTele = mob;
                  this.setWorkTask(false);
                  this.ally = 1;
                  return true;
               }
            }

            for(EntityParasiteBase mob : moblist) {
               if (mob instanceof EntityMudo && mob.func_70638_az() == null && !(mob.func_110143_aJ() - SRPConfigMobs.infendermanTeleDamage < 2.0F) && this.teleportToEntity(mob, (double)1.0F)) {
                  this.setCoordTarget(target.field_70165_t, target.field_70163_u, target.field_70161_v);
                  this.toTele = mob;
                  this.setWorkTask(false);
                  this.ally = 1;
                  return true;
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   private void teleportAlly() {
      if (this.ally >= 8) {
         if (this.toTele != null) {
            if (!this.toTele.func_70089_S()) {
               this.toTele = null;
               this.ally = 0;
               this.setWorkTask(true);
               boolean flag2 = false;

               for(int lag2 = 10; !flag2 && lag2 > 0; --lag2) {
                  flag2 = this.teleportToPos(this.targetX, this.targetY, this.targetZ, (double)8.0F);
               }

               return;
            }

            boolean flag1 = false;

            for(int lag1 = 10; !flag1 && lag1 > 0; --lag1) {
               flag1 = this.teleportToPos(this.targetX, this.targetY, this.targetZ, (double)8.0F);
               if (flag1) {
                  break;
               }
            }

            if (flag1) {
               boolean flag2 = false;
               int lag2 = 12;
               this.toTele.func_82149_j(this);
               if (this.toTele.getParasiteIDRegister() != 59 && this.toTele.getParasiteIDRegister() != 69) {
                  this.toTele.func_70097_a(DamageSource.field_76379_h, SRPConfigMobs.infendermanTeleDamage);
               }

               if (this.func_70027_ad() && this.field_70146_Z.nextInt(4) != 0) {
                  this.toTele.func_70015_d(8);
               }

               this.field_70170_p.func_184148_a((EntityPlayer)null, this.toTele.field_70169_q, this.toTele.field_70167_r, this.toTele.field_70166_s, SRPSounds.INFECTEDENDERMAN_PORTAL, this.func_184176_by(), 1.0F, 1.0F);
               flag2 = true;
               if (flag2) {
                  EntityLivingBase target = this.func_70638_az();
                  if (target != null && target.func_70089_S()) {
                     this.toTele.func_70624_b(target);
                  }
               }
            }
         } else {
            boolean flag2 = false;

            for(int lag2 = 10; !flag2 && lag2 > 0; --lag2) {
               flag2 = this.teleportToPos(this.targetX, this.targetY, this.targetZ, (double)8.0F);
            }
         }

         this.setWorkTask(true);
         this.ally = 0;
         this.toTele = null;
         this.toTeleCool = SRPConfigMobs.infendermanallyCool;
      }
   }

   protected boolean teleportRandomly() {
      if (this.spotCool > 0) {
         return false;
      } else {
         double d0 = this.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)64.0F;
         double d1 = this.field_70163_u + (double)(this.field_70146_Z.nextInt(64) - 32);
         double d2 = this.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * (double)64.0F;
         return this.func_70638_az() != null && this.func_70638_az().func_70011_f(d0, d1, d2) < Math.pow(SRPAttributes.INFENDERMAN_TP_DIST, (double)2.0F) ? false : this.teleportTo(d0, d1, d2);
      }
   }

   protected boolean teleportToEntity(Entity in, double dis) {
      double d1 = in.field_70165_t + (this.field_70146_Z.nextDouble() - (double)0.5F) * dis;
      double d2 = in.field_70163_u + (double)(this.field_70146_Z.nextInt(16) - 8) * dis;
      double d3 = in.field_70161_v + (this.field_70146_Z.nextDouble() - (double)0.5F) * dis;
      return this.teleportTo(d1, d2, d3);
   }

   protected boolean teleportToPos(double x, double y, double z, double dis) {
      double d1 = x + (this.field_70146_Z.nextDouble() - (double)0.5F) * dis;
      double d2 = y + (double)(this.field_70146_Z.nextInt(16) - 8) * dis;
      double d3 = z + (this.field_70146_Z.nextDouble() - (double)0.5F) * dis;
      return this.func_70638_az() != null && this.func_70638_az().func_70011_f(d1, d2, d3) < (double)10.0F ? false : this.teleportTo(d1, d2, d3);
   }

   protected boolean teleportEntityTo(EntityParasiteBase in, double x, double y, double z, double dis) {
      double d1 = x + (this.field_70146_Z.nextDouble() - (double)0.5F) * dis;
      double d2 = y + (double)(this.field_70146_Z.nextInt(16) - 8) * dis;
      double d3 = z + (this.field_70146_Z.nextDouble() - (double)0.5F) * dis;
      return this.teleportTo(in, d1, d2, d3);
   }

   private boolean teleportTo(double x, double y, double z) {
      EnderTeleportEvent event = new EnderTeleportEvent(this, x, y, z, 0.0F);
      if (MinecraftForge.EVENT_BUS.post(event)) {
         return false;
      } else {
         boolean flag = this.func_184595_k(event.getTargetX(), event.getTargetY(), event.getTargetZ());
         if (flag) {
            this.field_70170_p.func_184148_a((EntityPlayer)null, this.field_70169_q, this.field_70167_r, this.field_70166_s, SRPSounds.INFECTEDENDERMAN_PORTAL, this.func_184176_by(), 1.0F, 1.0F);
            this.func_184185_a(SRPSounds.INFECTEDENDERMAN_PORTAL, 1.0F, 1.0F);
         }

         return flag;
      }
   }

   public boolean func_184595_k(double x, double y, double z) {
      double d0 = this.field_70165_t;
      double d1 = this.field_70163_u;
      double d2 = this.field_70161_v;
      this.field_70165_t = x;
      this.field_70163_u = y;
      this.field_70161_v = z;
      boolean flag = false;
      BlockPos blockpos = new BlockPos(this);
      World world = this.field_70170_p;
      Random random = this.func_70681_au();
      if (world.func_175667_e(blockpos)) {
         boolean flag1 = false;

         while(!flag1 && blockpos.func_177956_o() > 0) {
            BlockPos blockpos1 = blockpos.func_177977_b();
            IBlockState iblockstate = world.func_180495_p(blockpos1);
            if (!iblockstate.func_185904_a().func_76230_c() && !(iblockstate.func_177230_c() instanceof BlockLiquid)) {
               --this.field_70163_u;
               blockpos = blockpos1;
            } else {
               flag1 = true;
            }
         }

         if (flag1) {
            this.func_70634_a(this.field_70165_t, this.field_70163_u, this.field_70161_v);
            if (world.func_184144_a(this, this.func_174813_aQ()).isEmpty() && !world.func_72953_d(this.func_174813_aQ())) {
               flag = true;
            }
         }
      }

      if (!flag) {
         this.func_70634_a(d0, d1, d2);
         return false;
      } else {
         int i = 128;

         for(int j = 0; j < 128; ++j) {
            double d6 = (double)j / (double)127.0F;
            float f = (random.nextFloat() - 0.5F) * 0.2F;
            float f1 = (random.nextFloat() - 0.5F) * 0.2F;
            float f2 = (random.nextFloat() - 0.5F) * 0.2F;
            double d3 = d0 + (this.field_70165_t - d0) * d6 + (random.nextDouble() - (double)0.5F) * (double)this.field_70130_N * (double)2.0F;
            double d4 = d1 + (this.field_70163_u - d1) * d6 + random.nextDouble() * (double)this.field_70131_O;
            double d5 = d2 + (this.field_70161_v - d2) * d6 + (random.nextDouble() - (double)0.5F) * (double)this.field_70130_N * (double)2.0F;
            world.func_175688_a(EnumParticleTypes.PORTAL, d3, d4, d5, (double)f, (double)f1, (double)f2, new int[0]);
         }

         if (this instanceof EntityCreature) {
            ((EntityCreature)this).func_70661_as().func_75499_g();
         }

         return true;
      }
   }

   private boolean teleportTo(EntityParasiteBase in, double x, double y, double z) {
      EnderTeleportEvent event = new EnderTeleportEvent(this, x, y, z, 0.0F);
      if (MinecraftForge.EVENT_BUS.post(event)) {
         return false;
      } else {
         boolean flag = in.func_184595_k(event.getTargetX(), event.getTargetY(), event.getTargetZ());
         if (flag) {
            in.field_70170_p.func_184148_a((EntityPlayer)null, in.field_70169_q, in.field_70167_r, in.field_70166_s, SoundEvents.field_187534_aX, in.func_184176_by(), 1.0F, 1.0F);
            in.func_184185_a(SoundEvents.field_187534_aX, 1.0F, 1.0F);
         }

         return flag;
      }
   }

   private void setCoordTarget(double x, double y, double z) {
      this.targetX = x;
      this.targetY = y;
      this.targetZ = z;
   }

   protected void func_70609_aI() {
      super.func_70609_aI();
      if (this.field_70725_aQ == 20 && !this.field_70170_p.field_72995_K && this.field_70146_Z.nextDouble() <= SRPAttributes.INFENDERMAN_HEADCHANCE) {
         ParasiteSummon.spawnM(this, new String[]{"srparasites:sim_endermanhead;1;1"}, 0, false, this.func_95999_t());
      }

   }

   public boolean func_70097_a(@Nonnull DamageSource source, float amount) {
      this.spotCool = 0;
      if (this.func_180431_b(source)) {
         return false;
      } else if (source instanceof EntityDamageSourceIndirect) {
         for(int i = 0; i < 64; ++i) {
            if (this.teleportRandomly()) {
               return true;
            }
         }

         return false;
      } else {
         boolean flag = super.func_70097_a(source, amount);
         if (source.func_76363_c() && this.field_70146_Z.nextInt(SRPConfigMobs.infendermantelefreq) == 0 && !this.teleportAllies()) {
            this.teleportRandomly();
         }

         return flag;
      }
   }

   public void cycleManualVariant() {
      if (this.isAriral()) {
         this.setAriral(false);
         this.setTextureVariant(0);
      } else if (this.getTextureVariant() == 0) {
         this.setTextureVariant(1);
         this.setAriral(false);
      } else {
         this.setTextureVariant(0);
         this.setAriral(true);
      }
   }

   public boolean func_70652_k(@Nonnull Entity entityIn) {
      boolean flag = super.func_70652_k(entityIn);
      if (flag) {
         if (this.field_70146_Z.nextDouble() < (double)SRPConfig.infectedBleedingChance && entityIn instanceof EntityLivingBase) {
            SRPPotions.applyStackPotion(SRPPotions.BLEED_E, (EntityLivingBase)entityIn, 100, 0);
         }

         if (this.field_70146_Z.nextInt(SRPConfigMobs.infendermantelefreq) == 0 && !this.teleportAllies()) {
            this.teleportRandomly();
         }
      }

      return flag;
   }

   public void func_70074_a(EntityLivingBase entityLivingIn) {
      super.func_70074_a(entityLivingIn);
      this.tpPlayerName = null;
   }

   public boolean isScreaming() {
      return (Boolean)this.field_70180_af.func_187225_a(SCREAMING);
   }

   public boolean isCrawling() {
      return (Boolean)this.field_70180_af.func_187225_a(CRAWLING);
   }

   public void setCrawling(boolean in) {
      this.field_70180_af.func_187227_b(CRAWLING, in);
   }

   public float func_70047_e() {
      return this.field_70131_O * 0.88F;
   }

   protected SoundEvent func_184639_G() {
      return this.getParasiteStatus() != 0 ? SRPSounds.MOBSILENCE : SRPSounds.INFECTEDENDERMAN_GROWL;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return SRPSounds.INFECTEDENDERMAN_HURT;
   }

   protected SoundEvent func_184615_bR() {
      return SRPSounds.INFECTEDENDERMAN_DEATH;
   }

   protected SoundEvent getStepSound() {
      return SoundEvents.field_187939_hm;
   }

   public EntityPFeral getFeral(World in) {
      return new EntityFerEnderman(in);
   }

   protected void func_180429_a(BlockPos pos, Block blockIn) {
      this.func_184185_a(this.getStepSound(), 0.15F, 1.0F);
   }

   public void func_70014_b(NBTTagCompound compound) {
      super.func_70014_b(compound);
      compound.func_74768_a("SRPTextureVariant", this.getTextureVariant());
      compound.func_74757_a("thiscancrawl", this.isCrawling());
      compound.func_74757_a("SRPAriral", this.isAriral());
   }

   public void func_70037_a(NBTTagCompound compound) {
      super.func_70037_a(compound);
      if (compound.func_74764_b("SRPAriral")) {
         this.setAriral(compound.func_74767_n("SRPAriral"));
      }

      if (compound.func_74764_b("SRPTextureVariant")) {
         this.setTextureVariant(compound.func_74762_e("SRPTextureVariant"));
      }

      if (compound.func_150297_b("thiscancrawl", 99)) {
         this.setCrawling(compound.func_74767_n("thiscancrawl"));
         if (this.isCrawling()) {
         }
      }

   }

   public IEntityLivingData func_180482_a(DifficultyInstance difficulty, IEntityLivingData livingdata) {
      livingdata = super.func_180482_a(difficulty, livingdata);
      this.setTextureVariant(this.field_70146_Z.nextBoolean() ? 1 : 0);
      if (this.field_70146_Z.nextDouble() < SRPConfig.variantChance || this.phaseCreated >= SRPConfigSystems.evolutionParasiteAlwaysVariant) {
         this.setCrawling(true);
      }

      return livingdata;
   }

   public boolean isAriral() {
      return (Boolean)this.field_70180_af.func_187225_a(ARIRAL);
   }

   public void setAriral(boolean value) {
      this.field_70180_af.func_187227_b(ARIRAL, value);
   }

   static {
      ATTACKING_SPEED_BOOST = (new AttributeModifier(ATTACKING_SPEED_BOOST_ID, "Attacking speed boost", (double)0.15F, 0)).func_111168_a(false);
      SCREAMING = EntityDataManager.func_187226_a(EntityInfEnderman.class, DataSerializers.field_187198_h);
      CRAWLING = EntityDataManager.func_187226_a(EntityInfEnderman.class, DataSerializers.field_187198_h);
      TEXTURE_VARIANT = EntityDataManager.func_187226_a(EntityInfEnderman.class, DataSerializers.field_187192_b);
      ARIRAL = EntityDataManager.func_187226_a(EntityInfEnderman.class, DataSerializers.field_187198_h);
   }
}
