package com.dhanantry.scapeandrunparasites.entity.monster.primitive;

import com.dhanantry.scapeandrunparasites.SRPMain;
import com.dhanantry.scapeandrunparasites.client.particle.SRPEnumParticle;
import com.dhanantry.scapeandrunparasites.entity.EntityHitbox;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAIFlightAttack;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAIFlightLimits;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityCanFly;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityCanShoot;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityPPrimitive;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityParasiteBase;
import com.dhanantry.scapeandrunparasites.entity.monster.crude.EntityLesh;
import com.dhanantry.scapeandrunparasites.entity.monster.inborn.EntityAta;
import com.dhanantry.scapeandrunparasites.entity.projectile.EntityBomb;
import com.dhanantry.scapeandrunparasites.entity.projectile.EntityProjectileNade;
import com.dhanantry.scapeandrunparasites.entity.projectile.EntityProjectileSpineball;
import com.dhanantry.scapeandrunparasites.init.SRPSounds;
import com.dhanantry.scapeandrunparasites.network.SRPPacketParticle;
import com.dhanantry.scapeandrunparasites.util.ParasiteEventEntity;
import com.dhanantry.scapeandrunparasites.util.ParasiteEventWorld;
import com.dhanantry.scapeandrunparasites.util.SRPAttributes;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfig;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigMobs;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigWorld;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.MoverType;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityMoveHelper;
import net.minecraft.entity.ai.EntityMoveHelper.Action;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.init.Blocks;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class EntityIki extends EntityPPrimitive implements EntityCanShoot, EntityCanFly {
   private EntityHitbox back;
   protected static final DataParameter<Byte> VEX_FLAGS;
   private int count;

   public EntityIki(World worldIn) {
      super(worldIn);
      this.field_70765_h = new AIMoveControl(this);
      this.func_70105_a(1.1F, 1.4F);
      this.func_189654_d(true);
      this.field_70714_bg.func_85156_a(this.folow);
      this.borderOrb = -1;
      this.field_70158_ak = true;
      if (SRPConfigMobs.emanaMaxY != 256) {
         this.field_70714_bg.func_75776_a(3, new EntityAIFlightLimits(this, SRPConfigMobs.emanaMaxY, true));
      }

      this.back = new EntityHitbox(this, -1.6F, 1.2F, -0.2F, 1.6F, 1.6F, 0.5F);
      this.hitboxes = new EntityHitbox[]{this.back};
   }

   public int getParasiteIDRegister() {
      return 92;
   }

   protected SoundEvent func_184639_G() {
      return this.getParasiteStatus() != 0 ? SRPSounds.MOBSILENCE : SRPSounds.IKI_GROWL;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return this.field_70146_Z.nextBoolean() && this.getHitStatus() > 0 ? SRPSounds.MOBSILENCE : SRPSounds.IKI_HURT;
   }

   protected SoundEvent func_184615_bR() {
      return SRPSounds.IKI_DEATH;
   }

   protected void func_184651_r() {
      super.func_184651_r();
      this.field_70715_bh.func_75776_a(1, new EntityAIHurtByTarget(this, true, new Class[0]));
      this.field_70714_bg.func_75776_a(3, new EntityAIFlightAttack(this, SRPConfig.primitiveFollow));
      this.field_70714_bg.func_75776_a(4, new AIChargeAttack());
      this.field_70714_bg.func_75776_a(5, new AIBomb(this));
      this.field_70714_bg.func_75776_a(7, new AIMoveRandom());
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(SRPAttributes.IKI_HEALTH);
      this.func_110148_a(SharedMonsterAttributes.field_188791_g).func_111128_a(SRPAttributes.IKI_A_ARMOR);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(SRPAttributes.IKI_A_ATTACK_DAMAGE);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a(SRPAttributes.IKI_A_KD_RESISTANCE);
      this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(SRPConfig.primitiveFollow);
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.field_70170_p.field_72995_K) {
         if (this.srpTicks == 10) {
            if (this.field_70122_E && !this.field_70170_p.field_72995_K) {
               this.field_70765_h.func_75642_a(this.field_70165_t, this.field_70163_u + (double)5.0F, this.field_70161_v, (double)0.5F);
            }

            if ((this.field_70170_p.func_180495_p(this.func_180425_c().func_177979_c(1)).func_177230_c() != Blocks.field_150350_a || this.field_70170_p.func_180495_p(this.func_180425_c().func_177979_c(2)).func_177230_c() != Blocks.field_150350_a) && this.func_70638_az() != null) {
               this.field_70181_x = (double)0.5F;
            }
         }
      } else if (this.field_70146_Z.nextInt(25) == 0) {
         for(int i = 0; i <= 20; ++i) {
            if (i % 5 == 0) {
               this.spawnParticlesGoreMouth(SRPEnumParticle.GSPLASH, 0, -1, -1, 0.2, (double)0.0F);
            }
         }
      }

   }

   public void func_70071_h_() {
      super.func_70071_h_();
      this.func_189654_d(true);
   }

   public void func_180430_e(float distance, float damageMultiplier) {
   }

   public float func_70047_e() {
      return 0.7F;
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

   public void func_70091_d(MoverType type, double x, double y, double z) {
      super.func_70091_d(type, x, y, z);
      this.func_145775_I();
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(VEX_FLAGS, (byte)0);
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

   @SideOnly(Side.CLIENT)
   public void func_70103_a(byte id) {
      if (id == 100) {
         for(int i = 0; i <= 1; ++i) {
            this.spawnParticles(EnumParticleTypes.FLAME);
         }
      } else {
         super.func_70103_a(id);
      }

   }

   public EntityFireball getProj(double accelX, double accelY, double accelZ) {
      float pit = 1.0F;
      if (this.count == 4) {
         pit = 2.0F;
      }

      this.func_184185_a(SRPSounds.EMANA_SHOOTING, 2.0F, pit);
      if (this.count >= 4) {
         this.count = 0;
         return new EntityProjectileNade(this.field_70170_p, this, accelX, accelY, accelZ, 3, 60);
      } else {
         EntityProjectileSpineball ball = new EntityProjectileSpineball(this.field_70170_p, this, accelX, accelY, accelZ, SRPAttributes.EMANA_RANGED_DAMAGE);
         ball.setDurationAmplifier(SRPConfigMobs.emanaPoisonDuration, SRPConfigMobs.emanaPoisonAmplifier);
         ball.setGearDamage(SRPConfigMobs.emanaGearD);
         return ball;
      }
   }

   public void playProjSound() {
      ++this.count;
      if (this.count == 4) {
         this.field_70170_p.func_72960_a(this, (byte)100);
         float v = (this.field_70146_Z.nextFloat() - this.field_70146_Z.nextFloat()) * 0.4F + 2.0F;
         this.func_184185_a(this.func_184601_bQ(DamageSource.field_76377_j), 4.0F, v);
      } else {
         this.func_184185_a(SRPSounds.EMANA_SHOOTINGPOST, 2.0F, 1.0F);
      }
   }

   public boolean isCharging() {
      return this.getVexFlag(1);
   }

   public void setCharging(boolean charging) {
      this.setVexFlag(1, charging);
   }

   static {
      VEX_FLAGS = EntityDataManager.func_187226_a(EntityIki.class, DataSerializers.field_187191_a);
   }

   class AIMoveControl extends EntityMoveHelper {
      public AIMoveControl(EntityIki vex) {
         super(vex);
      }

      public void func_75641_c() {
         if (this.field_188491_h == Action.MOVE_TO) {
            double d0 = this.field_75646_b - EntityIki.this.field_70165_t;
            double d1 = this.field_75647_c - EntityIki.this.field_70163_u;
            double d2 = this.field_75644_d - EntityIki.this.field_70161_v;
            double d3 = d0 * d0 + d1 * d1 + d2 * d2;
            d3 = (double)MathHelper.func_76133_a(d3);
            if (d3 < EntityIki.this.func_174813_aQ().func_72320_b()) {
               this.field_188491_h = Action.WAIT;
               EntityIki var10000 = EntityIki.this;
               var10000.field_70159_w *= (double)0.5F;
               var10000 = EntityIki.this;
               var10000.field_70181_x *= (double)0.5F;
               var10000 = EntityIki.this;
               var10000.field_70179_y *= (double)0.5F;
            } else {
               EntityIki var16 = EntityIki.this;
               var16.field_70159_w += d0 / d3 * 0.05 * this.field_75645_e;
               var16 = EntityIki.this;
               var16.field_70181_x += d1 / d3 * 0.05 * this.field_75645_e;
               var16 = EntityIki.this;
               var16.field_70179_y += d2 / d3 * 0.05 * this.field_75645_e;
               if (EntityIki.this.func_70638_az() == null) {
                  EntityIki.this.field_70177_z = -((float)MathHelper.func_181159_b(EntityIki.this.field_70159_w, EntityIki.this.field_70179_y)) * (180F / (float)Math.PI);
                  EntityIki.this.field_70761_aq = EntityIki.this.field_70177_z;
               } else {
                  double d4 = EntityIki.this.func_70638_az().field_70165_t - EntityIki.this.field_70165_t;
                  double d5 = EntityIki.this.func_70638_az().field_70161_v - EntityIki.this.field_70161_v;
                  EntityIki.this.field_70177_z = -((float)MathHelper.func_181159_b(d4, d5)) * (180F / (float)Math.PI);
                  EntityIki.this.field_70761_aq = EntityIki.this.field_70177_z;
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
         return !EntityIki.this.func_70605_aq().func_75640_a() && EntityIki.this.field_70146_Z.nextInt(7) == 0;
      }

      public boolean func_75253_b() {
         return false;
      }

      public void func_75246_d() {
         BlockPos blockpos = new BlockPos(EntityIki.this);
         byte flag = 1;
         double speed = (double)0.5F;
         if (EntityIki.this.func_70638_az() != null) {
            if (EntityIki.this.func_70068_e(EntityIki.this.func_70638_az()) > (double)100.0F) {
               blockpos = new BlockPos(EntityIki.this.func_70638_az());
               flag = 2;
               speed += (double)0.25F;
            } else if (EntityIki.this.func_70068_e(EntityIki.this.func_70638_az()) < (double)36.0F) {
               blockpos = new BlockPos(EntityIki.this.func_70638_az());
               flag = 3;
               speed += (double)0.25F;
            }
         }

         for(int i = 0; i < 3; ++i) {
            BlockPos blockpos1 = blockpos.func_177982_a(EntityIki.this.field_70146_Z.nextInt(15) - 7, EntityIki.this.field_70146_Z.nextInt(11) - 5, EntityIki.this.field_70146_Z.nextInt(15) - 7);
            if (flag == 2) {
               blockpos1 = blockpos.func_177982_a(EntityIki.this.field_70146_Z.nextInt(6) - 2, EntityIki.this.field_70146_Z.nextInt(7) - 2, EntityIki.this.field_70146_Z.nextInt(6) - 2);
            } else if (flag == 3) {
               blockpos1 = blockpos.func_177982_a(EntityIki.this.field_70146_Z.nextInt(4) + 3, EntityIki.this.field_70146_Z.nextInt(5) + 4, EntityIki.this.field_70146_Z.nextInt(4) + 3);
            }

            if (EntityIki.this.field_70170_p.func_175623_d(blockpos1)) {
               EntityIki.this.field_70765_h.func_75642_a((double)blockpos1.func_177958_n() + (double)0.5F, (double)blockpos1.func_177956_o() + (double)0.5F, (double)blockpos1.func_177952_p() + (double)0.5F, speed);
               if (EntityIki.this.func_70638_az() == null) {
                  EntityIki.this.func_70671_ap().func_75650_a((double)blockpos1.func_177958_n() + (double)0.5F, (double)blockpos1.func_177956_o() + (double)0.5F, (double)blockpos1.func_177952_p() + (double)0.5F, 180.0F, 20.0F);
               }
               break;
            }
         }

      }
   }

   class AIChargeAttack extends EntityAIBase {
      public AIChargeAttack() {
         this.func_75248_a(1);
      }

      public boolean func_75250_a() {
         if (EntityIki.this.func_70638_az() != null && EntityIki.this.field_70146_Z.nextInt(5) == 0) {
            return EntityIki.this.func_70068_e(EntityIki.this.func_70638_az()) > (double)4.0F;
         } else {
            return false;
         }
      }

      public boolean func_75253_b() {
         return EntityIki.this.func_70605_aq().func_75640_a() && EntityIki.this.isCharging() && EntityIki.this.func_70638_az() != null && EntityIki.this.func_70638_az().func_70089_S();
      }

      public void func_75249_e() {
         EntityLivingBase entitylivingbase = EntityIki.this.func_70638_az();
         Vec3d vec3d = entitylivingbase.func_174824_e(1.0F);
         EntityIki.this.field_70765_h.func_75642_a(vec3d.field_72450_a, entitylivingbase.field_70163_u + (double)7.0F, vec3d.field_72449_c, 0.2);
         EntityIki.this.setCharging(true);
      }

      public void func_75251_c() {
         EntityIki.this.setCharging(false);
      }

      public void func_75246_d() {
         EntityLivingBase entitylivingbase = EntityIki.this.func_70638_az();
         if (entitylivingbase != null && entitylivingbase.func_70089_S()) {
            if (EntityIki.this.func_174813_aQ().func_72326_a(entitylivingbase.func_174813_aQ())) {
               EntityIki.this.func_70652_k(entitylivingbase);
               EntityIki.this.setCharging(false);
            } else {
               double d0 = EntityIki.this.func_70068_e(entitylivingbase);
               if (d0 < (double)9.0F) {
                  Vec3d vec3d = entitylivingbase.func_174824_e(1.0F);
                  EntityIki.this.field_70765_h.func_75642_a(vec3d.field_72450_a, entitylivingbase.field_70163_u + (double)7.0F, vec3d.field_72449_c, (double)1.0F);
               } else {
                  Vec3d vec3d = entitylivingbase.func_174824_e(1.0F);
                  EntityIki.this.field_70765_h.func_75642_a(vec3d.field_72450_a, entitylivingbase.field_70163_u + (double)7.0F, vec3d.field_72449_c, 1.1);
               }
            }
         }

      }
   }

   class AIBomb extends EntityAIBase {
      private final EntityParasiteBase parent;
      private int ccc;

      public AIBomb(EntityParasiteBase parentIn) {
         this.parent = parentIn;
         this.ccc = 0;
      }

      public boolean func_75250_a() {
         ++this.ccc;
         if (this.ccc >= 20) {
            this.ccc = 0;
            if (this.parent.func_70638_az() != null) {
               EntityLivingBase target = this.parent.func_70638_az();
               if (!target.field_70122_E) {
                  this.ccc = 10;
                  return false;
               }

               if (target.func_70092_e(this.parent.field_70165_t, target.field_70163_u, this.parent.field_70161_v) < (double)256.0F) {
                  return true;
               }
            }
         }

         return false;
      }

      public void func_75246_d() {
         List<Entity> serverList = this.parent.field_70170_p.field_72996_f;
         int count = 0;

         for(int x = 0; x < serverList.size(); ++x) {
            if (serverList.get(x) instanceof EntityAta) {
               ++count;
            }
         }

         if (count < SRPConfig.worldGnatCap) {
            EntityAta out = new EntityAta(this.parent.field_70170_p);
            if (this.parent.func_70638_az() != null) {
               out.func_82149_j(this.parent);
               this.parent.field_70170_p.func_72838_d(out);
               SRPMain.network.sendToAll(new SRPPacketParticle(this.parent.field_70165_t, this.parent.field_70163_u, this.parent.field_70161_v, 0.5F, 0.5F, (byte)10));
            }
         } else {
            EntityBomb bomb = new EntityBomb(this.parent.field_70170_p, this.parent, false);
            if (this.parent.func_70638_az() != null) {
               if (this.parent.func_70638_az().field_70163_u > this.parent.field_70163_u) {
                  return;
               }

               bomb.func_82149_j(this.parent);
               bomb.setFuse(60);
               bomb.setStren(0.0F);
               bomb.setSkin(1);
               bomb.setDamage((float)this.parent.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111125_b(), 2);
               bomb.field_70125_A -= -20.0F;
               this.parent.field_70170_p.func_72838_d(bomb);
               bomb.updateSTR();
               SRPMain.network.sendToAll(new SRPPacketParticle(this.parent.field_70165_t, this.parent.field_70163_u, this.parent.field_70161_v, 0.5F, 0.5F, (byte)10));
            }
         }

      }
   }
}
