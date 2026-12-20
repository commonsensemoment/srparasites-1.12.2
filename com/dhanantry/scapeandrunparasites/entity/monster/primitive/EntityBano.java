package com.dhanantry.scapeandrunparasites.entity.monster.primitive;

import com.dhanantry.scapeandrunparasites.entity.EntityDamage;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAIGetFollowers;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAIGiveEffectsArea;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityPPrimitive;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityParasiteBase;
import com.dhanantry.scapeandrunparasites.entity.monster.adapted.EntityBanoAdapted;
import com.dhanantry.scapeandrunparasites.entity.monster.crude.EntityLesh;
import com.dhanantry.scapeandrunparasites.init.SRPPotions;
import com.dhanantry.scapeandrunparasites.init.SRPSounds;
import com.dhanantry.scapeandrunparasites.util.ParasiteEventEntity;
import com.dhanantry.scapeandrunparasites.util.ParasiteEventWorld;
import com.dhanantry.scapeandrunparasites.util.SRPAttributes;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfig;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigMobs;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigSystems;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAttackMelee;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.datafix.DataFixer;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.World;

public class EntityBano extends EntityPPrimitive {
   private float body = 0.0F;

   public EntityBano(World worldIn) {
      super(worldIn);
      this.func_70105_a(0.9F, 2.9F);
   }

   public int getParasiteIDRegister() {
      return 17;
   }

   protected void func_184651_r() {
      this.field_70715_bh.func_75776_a(1, new EntityAIHurtByTarget(this, true, new Class[0]));
      this.field_70714_bg.func_75776_a(0, new EntityAISwimming(this));
      this.field_70714_bg.func_75776_a(2, new EntityAIAttackMelee(this, (double)1.0F, false));
      this.field_70714_bg.func_75776_a(3, new EntityAIGiveEffectsArea(this, SRPAttributes.ZETMO_CD, SRPAttributes.ZETMO_RANGE, SRPConfigMobs.zetmoEffects));
      this.field_70714_bg.func_75776_a(8, new EntityAILookIdle(this));
      this.field_70714_bg.func_75776_a(6, new EntityAIGetFollowers(this, 2, 16));
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(SRPAttributes.ZETMO_HEALTH);
      this.func_110148_a(SharedMonsterAttributes.field_188791_g).func_111128_a(SRPAttributes.ZETMO_ARMOR);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.19);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a(SRPAttributes.ZETMO_KD_RESISTANCE);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(SRPAttributes.ZETMO_ATTACK_DAMAGE);
      this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(SRPConfig.primitiveFollow);
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (this.getParasiteStatus() == 15) {
         this.setBODY(0.07F);
      } else {
         this.setBODY(-0.07F);
      }

      if (!this.field_70170_p.field_72995_K && this.field_70173_aa % 20 == 0 && this.killcount > SRPConfig.adaptedKills && ParasiteEventEntity.canSpawnNext) {
         ParasiteEventEntity.spawnNext(this, new EntityBanoAdapted(this.field_70170_p), true, true);
      }

   }

   public boolean func_70652_k(Entity entityIn) {
      boolean flag = super.func_70652_k(entityIn);
      if (flag && entityIn instanceof EntityLivingBase) {
         switch (this.getSkin()) {
            case 5:
               SRPPotions.applyStackPotion(SRPPotions.VIRA_E, (EntityLivingBase)entityIn, 40, 0);
         }
      }

      return flag;
   }

   protected void func_82167_n(Entity entityIn) {
      super.func_82167_n(entityIn);
      if (!this.field_70170_p.field_72995_K) {
         if (entityIn instanceof EntityLivingBase && !(entityIn instanceof EntityParasiteBase) && this.getSkin() == 5) {
            SRPPotions.applyStackPotion(SRPPotions.VIRA_E, (EntityLivingBase)entityIn, 40, 0);
         }

      }
   }

   public float func_70047_e() {
      return 2.7F;
   }

   public void func_70645_a(DamageSource cause) {
      if (!this.field_70170_p.field_72995_K) {
         if (!SRPConfigWorld.coloniesActivated && !this.canChangeVariant) {
            super.func_70645_a(cause);
         } else if (ParasiteEventWorld.numberofColonies(this.field_70170_p) < 1 && !this.canChangeVariant) {
            super.func_70645_a(cause);
         } else {
            ParasiteEventEntity.checkColony(this.field_70170_p, cause, this);
            ParasiteEventEntity.spawnNext(this, new EntityLesh(this.field_70170_p), true, false);
         }
      }

   }

   public float getBODY() {
      return this.body;
   }

   public void setBODY(float in) {
      in += this.getBODY();
      if (in > 1.9F) {
         in = 1.9F;
      }

      if (in < 0.0F) {
         in = 0.0F;
      }

      this.body = in;
   }

   public static void registerFixesBano(DataFixer fixer) {
      EntityLiving.func_189752_a(fixer, EntityBano.class);
   }

   public void func_70074_a(EntityLivingBase entityLivingIn) {
      super.func_70074_a(entityLivingIn);
      this.particleStatus((byte)5);
      if (!this.field_70170_p.field_72995_K && this.killcount > SRPConfig.adaptedKills && ParasiteEventEntity.canSpawnNext) {
         ParasiteEventEntity.spawnNext(this, new EntityBanoAdapted(this.field_70170_p), true, true);
      }

   }

   protected SoundEvent func_184639_G() {
      return this.getParasiteStatus() != 0 ? SRPSounds.MOBSILENCE : SRPSounds.ZETMO_GROWL;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return this.field_70146_Z.nextBoolean() && this.getHitStatus() > 0 ? SRPSounds.MOBSILENCE : SRPSounds.ZETMO_HURT;
   }

   protected SoundEvent func_184615_bR() {
      return SRPSounds.ZETMO_DEATH;
   }

   public boolean scaryOrbEffect(EntityLivingBase in, int mobs) {
      boolean flag = super.scaryOrbEffect(in, mobs);
      if (flag) {
         ParasiteEventEntity.orbApplyEffects(in, this, SRPConfigMobs.zetmoOrbEffects, mobs);
      }

      return flag;
   }

   public IEntityLivingData func_180482_a(DifficultyInstance difficulty, IEntityLivingData livingdata) {
      IEntityLivingData floo = super.func_180482_a(difficulty, livingdata);
      if (this.field_70146_Z.nextDouble() < SRPConfig.variantChance || this.phaseCreated >= SRPConfigSystems.evolutionParasiteAlwaysVariant || this.canChangeVariant) {
         switch (this.field_70146_Z.nextInt(2)) {
            case 0:
               this.setSkin(5);
               break;
            case 1:
               this.setSkin(7);
         }
      }

      return floo;
   }

   static class AITentaclePull extends EntityAIBase {
      private final EntityBano parentEntity;

      public AITentaclePull(EntityBano ghast) {
         this.parentEntity = ghast;
      }

      public boolean func_75250_a() {
         return this.parentEntity.func_70638_az() != null || this.parentEntity.getBODY() != 0.0F;
      }

      public void func_75249_e() {
      }

      public void func_75251_c() {
         this.parentEntity.setParasiteStatus(0);
      }

      public void func_75246_d() {
         if (this.parentEntity.func_70638_az() == null) {
            this.parentEntity.setParasiteStatus(0);
         } else if (this.parentEntity.func_70638_az().field_70128_L) {
            this.parentEntity.setParasiteStatus(0);
         } else {
            EntityLivingBase entitylivingbase = this.parentEntity.func_70638_az();
            if (entitylivingbase.func_70068_e(this.parentEntity) < (double)169.0F && this.parentEntity.func_70685_l(entitylivingbase)) {
               this.parentEntity.setParasiteStatus(15);
               if (entitylivingbase.func_70068_e(this.parentEntity) < (double)64.0F && entitylivingbase.func_70068_e(this.parentEntity) > (double)4.0F && this.parentEntity.field_70173_aa % 20 == 0) {
                  Vec3d vec3d = this.parentEntity.func_70676_i(1.0F);
                  float f = (float)MathHelper.func_181159_b(entitylivingbase.field_70161_v - this.parentEntity.field_70161_v, entitylivingbase.field_70165_t - this.parentEntity.field_70165_t);
                  EntityDamage entityevokerfangs = new EntityDamage(this.parentEntity.field_70170_p, entitylivingbase.field_70165_t, entitylivingbase.field_70163_u, entitylivingbase.field_70161_v, f, this.parentEntity, 1.0F, true, 1.0F);
                  this.parentEntity.field_70170_p.func_72838_d(entityevokerfangs);
               }
            } else {
               this.parentEntity.setParasiteStatus(0);
            }
         }

      }
   }
}
