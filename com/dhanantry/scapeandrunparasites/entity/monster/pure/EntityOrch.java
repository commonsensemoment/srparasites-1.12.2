package com.dhanantry.scapeandrunparasites.entity.monster.pure;

import com.dhanantry.scapeandrunparasites.block.IMetaName;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAIAttackMeleeStatusAOE;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAIAttackProjectile;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAIEvadeDash;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAISkill;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAISwimmingDiving;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAIWaterLeapAtTargetStatus;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityCanShoot;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityCutomAttack;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityPPure;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityParasiteBase;
import com.dhanantry.scapeandrunparasites.entity.monster.inborn.EntityLodo;
import com.dhanantry.scapeandrunparasites.entity.projectile.EntityProjectileWebball;
import com.dhanantry.scapeandrunparasites.init.SRPBlocks;
import com.dhanantry.scapeandrunparasites.init.SRPSounds;
import com.dhanantry.scapeandrunparasites.util.ParasiteEventEntity;
import com.dhanantry.scapeandrunparasites.util.PathNavigateClimberStatus;
import com.dhanantry.scapeandrunparasites.util.SRPAttributes;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfig;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigMobs;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigSystems;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.init.Blocks;
import net.minecraft.init.MobEffects;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.util.DamageSource;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.datafix.DataFixer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.World;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class EntityOrch extends EntityPPure implements EntityCutomAttack, EntityCanShoot {
   private float attackTimer;
   private boolean up;
   private static final DataParameter<Byte> CLIMBING;

   public EntityOrch(World worldIn) {
      super(worldIn);
      this.func_70105_a(1.901F, 4.1F);
      this.field_70138_W = 1.0F;
      this.field_70158_ak = true;
   }

   public int getParasiteIDRegister() {
      return 84;
   }

   protected void func_184651_r() {
      this.field_70714_bg.func_75776_a(0, new EntityAISkill(this, 40, 100, 10, true, 14));
      this.setskillLeapValues(0.5F, (double)3.5F, 4);
      this.field_70715_bh.func_75776_a(1, new EntityAIHurtByTarget(this, false, new Class[0]));
      this.field_70714_bg.func_75776_a(0, new EntityAISwimmingDiving(this, 0.12));
      this.field_70714_bg.func_75776_a(6, new EntityAIAttackProjectile(this, 40, 15, 4));
      this.field_70714_bg.func_75776_a(2, new EntityAIWaterLeapAtTargetStatus(this, 0.7F, (double)1.5F, 3, 20, 7));
      this.field_70714_bg.func_75776_a(3, new EntityAIAttackMeleeStatusAOE(this, 1.3, false, (double)8.0F, (double)2.0F));
      this.field_70714_bg.func_75776_a(2, new EntityAIEvadeDash(this, 17, 2, 5, (double)3.5F, 15));
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(SRPAttributes.ORCH_HEALTH);
      this.func_110148_a(SharedMonsterAttributes.field_188791_g).func_111128_a(SRPAttributes.ORCH_ARMOR);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.2775);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(SRPAttributes.ORCH_ATTACK_DAMAGE);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a(SRPAttributes.ORCH_KD_RESISTANCE);
      this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(SRPConfig.pureFollow);
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (this.up) {
         this.attackTimer = (float)((double)this.attackTimer + 0.2);
         if (this.attackTimer > 1.0F) {
            this.up = false;
         }
      } else {
         this.attackTimer = (float)((double)this.attackTimer - 0.1);
      }

      if (!this.field_70170_p.field_72995_K) {
         this.setBesideClimbableBlock(this.field_70123_F);
      }

   }

   protected boolean spawnT(EntityLivingBase in, int range2, int mini2, int check, int type) {
      if (this.func_70685_l(in)) {
         return false;
      } else {
         return this.field_70146_Z.nextInt(4) == 0 ? super.spawnT(in, range2, mini2, check, type) : super.spawnT(in, range2, mini2, check, 2);
      }
   }

   public void func_70110_aj() {
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(CLIMBING, (byte)0);
   }

   public boolean isBesideClimbableBlock() {
      return ((Byte)this.field_70180_af.func_187225_a(CLIMBING) & 1) != 0;
   }

   public void setBesideClimbableBlock(boolean climbing) {
      byte b0 = (Byte)this.field_70180_af.func_187225_a(CLIMBING);
      if (climbing) {
         b0 = (byte)(b0 | 1);
      } else {
         b0 = (byte)(b0 & -2);
      }

      this.field_70180_af.func_187227_b(CLIMBING, b0);
   }

   public boolean func_70617_f_() {
      return this.isBesideClimbableBlock();
   }

   public void func_70624_b(EntityLivingBase entitylivingbaseIn) {
      super.func_70624_b(entitylivingbaseIn);
   }

   protected PathNavigate func_175447_b(World worldIn) {
      return new PathNavigateClimberStatus(this, worldIn);
   }

   public boolean func_70652_k(Entity entityIn) {
      boolean flag = super.func_70652_k(entityIn);
      if (flag) {
         entityIn.field_70181_x += 0.5000000059604645;
      }

      return flag;
   }

   public void func_180430_e(float distance, float damageMultiplier) {
   }

   public float func_70047_e() {
      return 3.5F;
   }

   public static void registerFixesLodo(DataFixer fixer) {
      EntityLiving.func_189752_a(fixer, EntityOrch.class);
   }

   protected SoundEvent func_184639_G() {
      return this.getParasiteStatus() != 0 ? SRPSounds.MOBSILENCE : SRPSounds.ORCH_GROWL;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return this.field_70146_Z.nextBoolean() && this.getHitStatus() > 0 ? SRPSounds.MOBSILENCE : SRPSounds.ORCH_HURT;
   }

   protected SoundEvent func_184615_bR() {
      return SRPSounds.ORCH_DEATH;
   }

   public boolean scaryOrbEffect(EntityLivingBase in, int mobs) {
      boolean flag = super.scaryOrbEffect(in, mobs);
      if (flag) {
         ParasiteEventEntity.orbApplyEffects(in, this, SRPConfigMobs.orchOrbEffects, mobs);
      }

      return flag;
   }

   protected void func_180429_a(BlockPos pos, Block blockIn) {
      this.func_184185_a(SRPSounds.MOBSILENCE, 0.15F, 1.0F);
   }

   public boolean attackEntityAsMobAOE(Entity entityIn) {
      if (this.borderOrb != 0) {
         return false;
      } else {
         this.up = true;
         this.attackTimer = 0.0F;
         this.field_70170_p.func_72960_a(this, (byte)12);
         boolean flag = false;
         AxisAlignedBB axisalignedbb = (new AxisAlignedBB(entityIn.field_70165_t, entityIn.field_70163_u, entityIn.field_70161_v, entityIn.field_70165_t + (double)1.0F, entityIn.field_70163_u + (double)1.0F, entityIn.field_70161_v + (double)1.0F)).func_186662_g((double)2.0F);

         for(EntityLivingBase mob : this.field_70170_p.func_72872_a(EntityLivingBase.class, axisalignedbb)) {
            if (mob instanceof EntityParasiteBase) {
               if (this.func_70638_az() == mob) {
                  this.func_70624_b((EntityLivingBase)null);
                  return false;
               }
            } else if (mob != this && this.func_70685_l(mob) && this.func_70652_k(mob)) {
               flag = true;
            }
         }

         return flag;
      }
   }

   public IEntityLivingData func_180482_a(DifficultyInstance difficulty, IEntityLivingData livingdata) {
      IEntityLivingData floo = super.func_180482_a(difficulty, livingdata);
      if (this.field_70146_Z.nextDouble() < SRPConfig.variantChance || this.phaseCreated >= SRPConfigSystems.evolutionParasiteAlwaysVariant) {
         switch (this.field_70146_Z.nextInt(2)) {
            case 0:
               this.setSkin(1);
               this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(SRPAttributes.ORCH_HEALTH * (double)0.5F);
               this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(SRPAttributes.ORCH_ATTACK_DAMAGE * (double)1.5F);
               this.func_70606_j((float)this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111125_b());
               break;
            case 1:
               this.setSkin(7);
         }
      }

      return floo;
   }

   @SideOnly(Side.CLIENT)
   public float getAttackTimer() {
      return this.attackTimer;
   }

   protected void skillLeap() {
      if (this.leapMotionY != 0.0F) {
         if (this.func_70638_az() != null && this.shouldWorkTask() && !this.func_70644_a(MobEffects.field_76421_d) && this.getParasiteStatus() <= 2) {
            EntityLivingBase entitylivingbase = this.func_70638_az();
            if (this.attacking == 0) {
               ++this.attacking;
               this.targetX = entitylivingbase.field_70165_t;
               this.targetZ = entitylivingbase.field_70161_v;
            }
         }

         if (this.attacking >= 1) {
            ++this.attacking;
            this.skillBreakBlocks();
            if (this.attacking % 5 == 0 && this.attacking < 40 && SRPConfigMobs.lodoEnabled) {
               EntityLodo b = new EntityLodo(this.field_70170_p);
               b.func_82149_j(this);
               this.field_70170_p.func_72838_d(b);
            }

            if (this.attacking == 2 && this.field_70122_E) {
               this.setParasiteStatus(10);
               this.func_70661_as().func_75499_g();
               double d0 = this.targetX - this.field_70165_t;
               double d1 = this.targetZ - this.field_70161_v;
               double f = (double)MathHelper.func_76133_a(d0 * d0 + d1 * d1);
               this.field_70181_x = (double)this.leapMotionY;
               this.field_70159_w += d0 / f * this.jumpSpeed * 0.9 + this.field_70159_w * 0.3;
               this.field_70179_y += d1 / f * this.jumpSpeed * 0.9 + this.field_70179_y * 0.3;
            }

            if (this.attacking > 2 && this.field_70122_E) {
               if (this.jumpR != 0) {
                  float damage = (float)this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111125_b();
                  AxisAlignedBB axisalignedbb = (new AxisAlignedBB(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70165_t + (double)1.0F, this.field_70163_u + (double)1.0F, this.field_70161_v + (double)1.0F)).func_72314_b((double)this.jumpR, (double)2.0F, (double)this.jumpR);

                  for(EntityLivingBase mob : this.field_70170_p.func_72872_a(EntityLivingBase.class, axisalignedbb)) {
                     if (mob != this && !(mob instanceof EntityParasiteBase)) {
                        mob.func_70653_a(mob, 2.5F, this.field_70165_t - mob.field_70165_t, this.field_70161_v - mob.field_70161_v);
                        this.func_70652_k(mob);
                     }
                  }
               }

               this.setParasiteStatus(0);
               this.attacking = 0;
               if (this.type >= 31 && this.field_70131_O > 2.0F) {
                  this.func_184185_a(SRPSounds.HITGROUND, 15.0F, 1.0F);
               }

               this.SkillLeapFlag = true;
            }
         }

      }
   }

   public void skillBreakBlocks() {
      if (this.getBlockH() != 0.0F) {
         int blocksbroke = 0;
         int i1 = MathHelper.func_76128_c(this.field_70163_u + 0.1);
         double l1 = this.field_70165_t;
         double i2 = this.field_70161_v;
         boolean flag = false;
         int Brangeatm = this.BGrange;
         int offsetT = 0;
         if (this.func_70638_az() != null) {
            EntityLivingBase target = this.func_70638_az();
            if (target.func_70092_e(this.field_70165_t, target.field_70163_u, this.field_70161_v) < (double)9.0F) {
               if (target.field_70163_u - this.field_70163_u < (double)-1.0F) {
                  offsetT -= 2;
               } else if (target.field_70163_u - this.field_70163_u > (double)2.0F) {
                  ++offsetT;
                  this.BGrange = 0;
               }
            }
         }

         for(int k2 = -1 * this.BGrange; k2 <= 1 * this.BGrange; ++k2) {
            for(int l2 = -1 * this.BGrange; l2 <= 1 * this.BGrange; ++l2) {
               for(int j = 1 + offsetT; j <= this.BGheight + offsetT; ++j) {
                  double i3 = l1 + (double)k2;
                  double k = (double)(i1 + j);
                  double l = i2 + (double)l2;
                  BlockPos blockpos = new BlockPos(i3, k, l);
                  IBlockState iblockstate = this.field_70170_p.func_180495_p(blockpos);
                  Block block = iblockstate.func_177230_c();
                  float bHard = iblockstate.func_185887_b(this.field_70170_p, blockpos);
                  if (bHard <= this.getBlockH() && bHard > 0.0F && (!(block instanceof IMetaName) || block == SRPBlocks.ParasiteCanister) && block != SRPBlocks.BiomeHeart && block != SRPBlocks.ColonyHeart && block != SRPBlocks.ParasiteRubbleDense && block != SRPBlocks.ParasiteCanisterActive) {
                     String name = block.getRegistryName().toString();
                     if (!this.blockException(name) && block != Blocks.field_150350_a && block.canEntityDestroy(iblockstate, this.field_70170_p, blockpos, this) && ForgeEventFactory.onEntityDestroyBlock(this, blockpos, iblockstate)) {
                        if (!SRPConfig.cystActive) {
                           this.destroyBlockPos(blockpos, SRPConfig.doTileDrops);
                        } else {
                           int meta = block.func_176201_c(iblockstate);
                           flag = this.destroyBlockPos(blockpos, false) || flag;
                           if (SRPConfig.doTileDrops) {
                              this.addToBlockInv(name + ";" + meta);
                           }
                        }

                        ++blocksbroke;
                     }
                  }
               }
            }
         }

         this.BGrange = Brangeatm;
         this.SkillBGflag = true;
      }
   }

   public EntityFireball getProj(double accelX, double accelY, double accelZ) {
      this.func_184185_a(SRPSounds.DORPA_RANGE, 2.0F, 1.0F);
      EntityLivingBase entitylivingbase = this.func_70638_az();
      accelY = entitylivingbase.func_174813_aQ().field_72338_b + (double)(entitylivingbase.field_70131_O / 3.0F) - ((double)1.0F + this.field_70163_u + (double)(this.field_70131_O / 2.0F));
      return new EntityProjectileWebball(this.field_70170_p, this, accelX, accelY, accelZ, (byte)2);
   }

   public void playProjSound() {
   }

   static {
      CLIMBING = EntityDataManager.func_187226_a(EntityOrch.class, DataSerializers.field_187191_a);
   }
}
