package com.dhanantry.scapeandrunparasites.entity.monster.primitive;

import com.dhanantry.scapeandrunparasites.entity.ai.EntityAIAttackMeleeNotGround;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityCanFly;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityCutomAttack;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityPPrimitive;
import com.dhanantry.scapeandrunparasites.init.SRPSounds;
import com.dhanantry.scapeandrunparasites.util.SRPAttributes;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfig;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigSystems;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.MoverType;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityMoveHelper;
import net.minecraft.entity.ai.EntityMoveHelper.Action;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.pathfinding.PathNavigateSwimmer;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.datafix.DataFixer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.World;

public class EntityLum extends EntityPPrimitive implements EntityCanFly, EntityCutomAttack {
   protected static final DataParameter<Byte> VEX_FLAGS;

   public EntityLum(World worldIn) {
      super(worldIn);
      this.func_70105_a(1.3F, 1.8F);
      this.field_70765_h = new AIMoveControl(this);
      this.borderOrb = -1;
      this.field_70714_bg.func_85156_a(this.folow);
      this.field_70714_bg.func_85156_a(this.aiWander);
      this.field_70158_ak = true;
   }

   public int getParasiteIDRegister() {
      return 66;
   }

   protected void func_184651_r() {
      this.field_70715_bh.func_75776_a(1, new EntityAIHurtByTarget(this, true, new Class[0]));
      this.field_70714_bg.func_75776_a(2, new EntityAIAttackMeleeNotGround(this, (double)4.0F, SRPConfig.primitiveFollow, 0.08, false, 0));
      this.field_70714_bg.func_75776_a(6, new AIMoveRandom());
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(SRPAttributes.LUM_HEALTH);
      this.func_110148_a(SharedMonsterAttributes.field_188791_g).func_111128_a(SRPAttributes.LUM_ARMOR);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(SRPAttributes.LUM_ATTACK_DAMAGE);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a(SRPAttributes.LUM_KD_RESISTANCE);
      this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(SRPConfig.primitiveFollow);
   }

   protected PathNavigate func_175447_b(World worldIn) {
      return new PathNavigateSwimmer(this, worldIn);
   }

   public void func_70636_d() {
      if (!this.func_175446_cd()) {
         this.liquidLeap = 0;
         super.func_70636_d();
         if (this.field_70171_ac) {
            this.func_189654_d(true);
         } else {
            this.func_189654_d(false);
         }

         this.liquidLeap = 0;
         if (!this.field_70170_p.field_72995_K) {
            if (this.func_70638_az() != null) {
               this.setParasiteStatus(1);
            }

            if (this.field_70173_aa % 20 == 0) {
            }
         }

      }
   }

   public boolean func_70097_a(DamageSource source, float amount) {
      return super.func_70097_a(source, amount);
   }

   public boolean func_70652_k(Entity entityIn) {
      boolean flag = super.func_70652_k(entityIn);
      if (flag) {
      }

      return flag;
   }

   public boolean attackEntityAsMobAOE(Entity entityIn) {
      return this.func_70652_k(entityIn);
   }

   public float func_70047_e() {
      return 1.0F;
   }

   public static void registerFixesHull(DataFixer fixer) {
      EntityLiving.func_189752_a(fixer, EntityLum.class);
   }

   public void func_70074_a(EntityLivingBase entityLivingIn) {
      super.func_70074_a(entityLivingIn);
   }

   public boolean scaryOrbEffect(EntityLivingBase in, int mobs) {
      boolean flag = super.scaryOrbEffect(in, mobs);
      if (flag) {
      }

      return flag;
   }

   protected SoundEvent func_184639_G() {
      return this.getParasiteStatus() != 0 ? SRPSounds.MOBSILENCE : SRPSounds.LUM_GROWL;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return this.field_70146_Z.nextBoolean() && this.getHitStatus() > 0 ? SRPSounds.MOBSILENCE : SRPSounds.LUM_HURT;
   }

   protected SoundEvent func_184615_bR() {
      return SRPSounds.LUM_DEATH;
   }

   public boolean func_70648_aU() {
      return true;
   }

   public boolean func_70601_bi() {
      return true;
   }

   public boolean func_70058_J() {
      return this.field_70170_p.func_72917_a(this.func_174813_aQ(), this);
   }

   public int func_70627_aG() {
      return 0;
   }

   public boolean func_70692_ba() {
      return true;
   }

   protected int func_70693_a(EntityPlayer player) {
      return 1 + this.field_70170_p.field_73012_v.nextInt(3);
   }

   public void func_70030_z() {
      int i = this.func_70086_ai();
      super.func_70030_z();
      if (!this.func_175446_cd()) {
         if (this.func_70089_S() && !this.func_70090_H()) {
            --i;
            this.func_70050_g(i);
            if (this.func_70086_ai() == -20) {
               this.func_70050_g(0);
               this.func_70097_a(DamageSource.field_76369_e, 2.0F);
            }
         } else {
            this.func_70050_g(300);
         }

      }
   }

   public boolean func_96092_aw() {
      return false;
   }

   public IEntityLivingData func_180482_a(DifficultyInstance difficulty, IEntityLivingData livingdata) {
      IEntityLivingData floo = super.func_180482_a(difficulty, livingdata);
      if (this.field_70146_Z.nextDouble() < SRPConfig.variantChance || this.phaseCreated >= SRPConfigSystems.evolutionParasiteAlwaysVariant || this.canChangeVariant) {
         switch (this.field_70146_Z.nextInt(1)) {
            case 0:
               this.setSkin(7);
         }
      }

      return floo;
   }

   public void func_70091_d(MoverType type, double x, double y, double z) {
      super.func_70091_d(type, x, y, z);
      this.func_145775_I();
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(VEX_FLAGS, (byte)0);
   }

   public static void registerFixesLum(DataFixer fixer) {
      EntityLiving.func_189752_a(fixer, EntityLum.class);
   }

   private boolean getVexFlag(int mask) {
      int i = (Byte)this.field_70180_af.func_187225_a(VEX_FLAGS);
      return (i & mask) != 0;
   }

   private void setVexFlag(int mask, boolean value) {
      int i = (Byte)this.field_70180_af.func_187225_a(VEX_FLAGS);
      if (value) {
         i |= mask;
      } else {
         i &= ~mask;
      }

      this.field_70180_af.func_187227_b(VEX_FLAGS, (byte)(i & 255));
   }

   static {
      VEX_FLAGS = EntityDataManager.func_187226_a(EntityLum.class, DataSerializers.field_187191_a);
   }

   class AIMoveControl extends EntityMoveHelper {
      public AIMoveControl(EntityLum vex) {
         super(vex);
      }

      public void func_75641_c() {
         if (this.field_188491_h == Action.MOVE_TO) {
            double d0 = this.field_75646_b - EntityLum.this.field_70165_t;
            double d1 = this.field_75647_c - EntityLum.this.field_70163_u;
            double d2 = this.field_75644_d - EntityLum.this.field_70161_v;
            double d3 = d0 * d0 + d1 * d1 + d2 * d2;
            d3 = (double)MathHelper.func_76133_a(d3);
            if (d3 < EntityLum.this.func_174813_aQ().func_72320_b()) {
               this.field_188491_h = Action.WAIT;
               EntityLum var10000 = EntityLum.this;
               var10000.field_70159_w *= (double)0.5F;
               var10000 = EntityLum.this;
               var10000.field_70181_x *= (double)0.5F;
               var10000 = EntityLum.this;
               var10000.field_70179_y *= (double)0.5F;
            } else {
               EntityLum var16 = EntityLum.this;
               var16.field_70159_w += d0 / d3 * 0.05 * this.field_75645_e;
               var16 = EntityLum.this;
               var16.field_70181_x += d1 / d3 * 0.05 * this.field_75645_e;
               var16 = EntityLum.this;
               var16.field_70179_y += d2 / d3 * 0.05 * this.field_75645_e;
               if (EntityLum.this.func_70638_az() == null) {
                  EntityLum.this.field_70177_z = -((float)MathHelper.func_181159_b(EntityLum.this.field_70159_w, EntityLum.this.field_70179_y)) * (180F / (float)Math.PI);
                  EntityLum.this.field_70761_aq = EntityLum.this.field_70177_z;
               } else {
                  double d4 = EntityLum.this.func_70638_az().field_70165_t - EntityLum.this.field_70165_t;
                  double d5 = EntityLum.this.func_70638_az().field_70161_v - EntityLum.this.field_70161_v;
                  EntityLum.this.field_70177_z = -((float)MathHelper.func_181159_b(d4, d5)) * (180F / (float)Math.PI);
                  EntityLum.this.field_70761_aq = EntityLum.this.field_70177_z;
               }
            }
         }

      }
   }

   class AIMoveRandom extends EntityAIBase {
      public AIMoveRandom() {
         this.func_75248_a(1);
      }

      public boolean func_75250_a() {
         return EntityLum.this.field_70146_Z.nextInt(7) == 0;
      }

      public boolean func_75253_b() {
         return false;
      }

      public void func_75246_d() {
         BlockPos blockpos = new BlockPos(EntityLum.this);
         byte flag = 1;
         double speed = 0.19;
         if (EntityLum.this.func_70638_az() != null) {
            if (EntityLum.this.func_70068_e(EntityLum.this.func_70638_az()) > (double)100.0F) {
               blockpos = new BlockPos(EntityLum.this.func_70638_az());
               flag = 2;
            } else if (EntityLum.this.func_70068_e(EntityLum.this.func_70638_az()) < (double)36.0F) {
               blockpos = new BlockPos(EntityLum.this.func_70638_az());
               flag = 3;
            }
         }

         for(int i = 0; i < 3; ++i) {
            BlockPos blockpos1 = blockpos.func_177982_a(EntityLum.this.field_70146_Z.nextInt(15) - 7, EntityLum.this.field_70146_Z.nextInt(11) - 5, EntityLum.this.field_70146_Z.nextInt(15) - 7);
            if (flag == 2) {
               blockpos1 = blockpos.func_177982_a(EntityLum.this.field_70146_Z.nextInt(6) - 2, EntityLum.this.field_70146_Z.nextInt(7) - 2, EntityLum.this.field_70146_Z.nextInt(6) - 2);
            } else if (flag == 3) {
               blockpos1 = blockpos.func_177982_a(EntityLum.this.field_70146_Z.nextInt(4) + 3, EntityLum.this.field_70146_Z.nextInt(5) + 4, EntityLum.this.field_70146_Z.nextInt(4) + 3);
            }

            if (EntityLum.this.field_70170_p.func_180495_p(blockpos1).func_185904_a() == Material.field_151586_h) {
               EntityLum.this.field_70765_h.func_75642_a((double)blockpos1.func_177958_n() + (double)0.5F, (double)blockpos1.func_177956_o() + (double)0.5F, (double)blockpos1.func_177952_p() + (double)0.5F, speed);
               if (EntityLum.this.func_70638_az() == null) {
                  EntityLum.this.func_70671_ap().func_75650_a((double)blockpos1.func_177958_n() + (double)0.5F, (double)blockpos1.func_177956_o() + (double)0.5F, (double)blockpos1.func_177952_p() + (double)0.5F, 180.0F, 20.0F);
               }
               break;
            }
         }

      }
   }
}
