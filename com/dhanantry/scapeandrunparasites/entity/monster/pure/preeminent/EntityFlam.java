package com.dhanantry.scapeandrunparasites.entity.monster.pure.preeminent;

import com.dhanantry.scapeandrunparasites.block.IMetaName;
import com.dhanantry.scapeandrunparasites.entity.EntityScaryOrb;
import com.dhanantry.scapeandrunparasites.entity.EntityToxicCloud;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAIFlightLimits;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityPPreeminent;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityParasiteBase;
import com.dhanantry.scapeandrunparasites.entity.projectile.EntityGore;
import com.dhanantry.scapeandrunparasites.init.SRPBlocks;
import com.dhanantry.scapeandrunparasites.init.SRPPotions;
import com.dhanantry.scapeandrunparasites.init.SRPSounds;
import com.dhanantry.scapeandrunparasites.util.SRPAttributes;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfig;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigMobs;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.MoverType;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityMoveHelper;
import net.minecraft.entity.ai.EntityMoveHelper.Action;
import net.minecraft.init.Blocks;
import net.minecraft.init.MobEffects;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.datafix.DataFixer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class EntityFlam extends EntityPPreeminent {
   private EntityPPreeminent father;
   private BlockPos targetP;
   private int activationF;
   private boolean moveM;
   private byte typeDead;
   private byte steadyD;
   protected static final DataParameter<Byte> VEX_FLAGS;

   public EntityFlam(World worldIn) {
      super(worldIn);
      this.field_70765_h = new AIMoveControl(this);
      this.func_70105_a(1.2F, 1.2F);
      this.func_189654_d(true);
      this.field_70714_bg.func_85156_a(this.folow);
      this.borderOrb = -1;
      this.canModRender = 1;
      this.field_70728_aV = SRPAttributes.XP_LiTTLE;
      if (SRPConfigMobs.emanaMaxY != 256) {
         this.field_70714_bg.func_75776_a(3, new EntityAIFlightLimits(this, SRPConfigMobs.emanaMaxY, true));
      }

   }

   public int getParasiteIDRegister() {
      return 89;
   }

   protected void func_184651_r() {
      super.func_184651_r();
      this.field_70714_bg.func_75776_a(6, new AIMoveRandom());
      this.field_70714_bg.func_75776_a(4, new AIChargeAttack());
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(SRPAttributes.FLAM_HEALTH);
      this.func_110148_a(SharedMonsterAttributes.field_188791_g).func_111128_a(SRPAttributes.FLAM_ARMOR);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a(SRPAttributes.FLAM_KD_RESISTANCE);
      this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(SRPConfig.preeminentFollow);
   }

   public void setDamageATT(EntityParasiteBase in) {
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(in.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e() * (double)2.0F);
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (!this.func_175446_cd()) {
         if (!this.field_70170_p.field_72995_K) {
            if (this.moveM) {
               ++this.activationF;
            }

            if (this.field_70165_t == this.field_70169_q && this.field_70161_v == this.field_70166_s) {
               ++this.steadyD;
            }

            if (this.steadyD > 20) {
               this.DeadDead();
               return;
            }

            if (this.targetP == null || this.father == null) {
               this.activationF += 5000;
               this.DeadDead();
               return;
            }

            if (this.field_70173_aa % 20 == 0 && this.getBlockH() != 0.0F) {
               this.skillBreakBlocks();
            }

            if (this.func_174818_b(this.targetP) < (double)4.0F || this.moveM) {
               this.DeadDead();
               return;
            }

            if (this.field_70173_aa > 400) {
               this.activationF += 5000;
               this.DeadDead();
               return;
            }
         }

      }
   }

   protected void selfExplode() {
      if (this.field_70170_p.field_72995_K) {
         this.spawnEffectsGore();
      }

      if (!this.field_70170_p.field_72995_K) {
         this.spawnGore();
         this.func_184185_a(SRPSounds.MOBEXPLOTION, 1.0F, 1.0F);
         this.field_70729_aU = true;
         this.func_70106_y();
         AxisAlignedBB axisalignedbb = (new AxisAlignedBB(this.field_70165_t, this.field_70163_u - (double)2.0F, this.field_70161_v, this.field_70165_t + (double)1.0F, this.field_70163_u + (double)1.0F, this.field_70161_v + (double)1.0F)).func_186662_g((double)4.0F);

         for(EntityLivingBase mob : this.field_70170_p.func_72872_a(EntityLivingBase.class, axisalignedbb)) {
            if (!(mob instanceof EntityParasiteBase)) {
               this.func_70652_k(mob);
            }
         }

         EntityToxicCloud entityareaeffectcloud = new EntityToxicCloud(this.field_70170_p, this.field_70165_t, this.field_70163_u - (double)2.0F, this.field_70161_v);
         entityareaeffectcloud.setRadius(this.field_70130_N * 3.0F, this.field_70131_O * 2.0F);
         entityareaeffectcloud.setWaitTime(10);
         entityareaeffectcloud.setDuration(entityareaeffectcloud.getDuration() / 2);
         entityareaeffectcloud.setRadiusPerTick(-entityareaeffectcloud.getRadius() / (float)entityareaeffectcloud.getDuration());
         entityareaeffectcloud.addEffect(new PotionEffect(MobEffects.field_76436_u, 300, 2));
         entityareaeffectcloud.addEffect(new PotionEffect(MobEffects.field_82731_v, 300, 2));
         entityareaeffectcloud.addEffect(new PotionEffect(SRPPotions.COTH_E, 3600, 2, false, false));
         this.field_70170_p.func_72838_d(entityareaeffectcloud);
      }

   }

   public void DeadDead() {
      ++this.activationF;
      this.field_70765_h.func_75642_a(this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)0.0F);
      this.moveM = true;
      if (this.activationF >= 20) {
         switch (this.typeDead) {
            case 1:
               this.selfExplode();
               break;
            case 2:
               Entity ttt = new EntityScaryOrb(this.field_70170_p, this.father, this.fuseOrb, this.orbStartTimer, false);
               ttt.func_82149_j(this);
               ttt.field_70163_u -= (double)3.0F;
               this.field_70170_p.func_72838_d(ttt);
               this.func_184185_a(SRPSounds.ORB_S, 1.0F, 1.0F);
               break;
            case 3:
               if (this.targetP != null) {
                  if (this.func_174818_b(this.targetP) < (double)16.0F) {
                     this.father.func_82149_j(this);
                     this.father.setTeleFlam(false);
                  } else {
                     switch (this.field_70146_Z.nextInt(2)) {
                        case 0:
                           this.selfExplode();
                           break;
                        case 1:
                           Entity ttt1 = new EntityScaryOrb(this.field_70170_p, this.father, this.fuseOrb, this.orbStartTimer, false);
                           ttt1.func_82149_j(this);
                           ttt1.field_70163_u -= (double)3.0F;
                           this.field_70170_p.func_72838_d(ttt1);
                           this.func_184185_a(SRPSounds.ORB_S, 1.0F, 1.0F);
                     }
                  }
               } else {
                  switch (this.field_70146_Z.nextInt(2)) {
                     case 0:
                        this.selfExplode();
                        break;
                     case 1:
                        Entity ttt1 = new EntityScaryOrb(this.field_70170_p, this.father, this.fuseOrb, this.orbStartTimer, false);
                        ttt1.func_82149_j(this);
                        ttt1.field_70163_u -= (double)2.0F;
                        this.field_70170_p.func_72838_d(ttt1);
                        this.func_184185_a(SRPSounds.ORB_S, 1.0F, 1.0F);
                  }
               }
         }

         this.spawnCyst();
         this.func_70106_y();
      }
   }

   public void setFatherTo(EntityPPreeminent in, int typeIn) {
      this.father = in;
      this.typeDead = (byte)typeIn;
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      this.func_189654_d(true);
   }

   public void func_70624_b(EntityLivingBase entitylivingbaseIn) {
      super.func_70624_b(entitylivingbaseIn);
      if (entitylivingbaseIn != null) {
         this.targetP = entitylivingbaseIn.func_180425_c();
      }

   }

   protected boolean summonFlam(EntityLivingBase in) {
      return false;
   }

   public void func_180430_e(float distance, float damageMultiplier) {
   }

   public float func_70047_e() {
      return 0.5F;
   }

   public void func_70091_d(MoverType type, double x, double y, double z) {
      if (!this.moveM) {
         super.func_70091_d(type, x, y, z);
      }

      this.func_145775_I();
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(VEX_FLAGS, (byte)0);
   }

   public static void registerFixesEmana(DataFixer fixer) {
      EntityLiving.func_189752_a(fixer, EntityFlam.class);
   }

   protected void spawnGore() {
      double i1 = (double)MathHelper.func_76128_c(this.field_70163_u + 0.1);
      double l1 = this.field_70165_t;
      double i2 = this.field_70161_v;

      for(int i = 0; i < 10 && SRPConfig.paraGore; ++i) {
         double d0 = (double)((float)this.field_70165_t + this.field_70170_p.field_73012_v.nextFloat());
         double d1 = (double)((float)this.field_70163_u + this.field_70170_p.field_73012_v.nextFloat());
         double d2 = (double)((float)this.field_70161_v + this.field_70170_p.field_73012_v.nextFloat());
         double d3 = d0 - this.field_70165_t;
         double d4 = d1 - this.field_70163_u;
         double d5 = d2 - this.field_70161_v;
         double d6 = (double)MathHelper.func_76133_a(d3 * d3 + d4 * d4 + d5 * d5);
         d3 /= d6;
         d4 /= d6;
         d5 /= d6;
         double d7 = (double)0.5F / (d6 / (double)4.0F + 0.1);
         d7 *= (double)(this.field_70170_p.field_73012_v.nextFloat() * this.field_70170_p.field_73012_v.nextFloat() + 0.3F);
         d3 *= d7;
         d4 = d4 * d7 * (double)2.0F;
         d5 *= d7;
         EntityGore bomb = new EntityGore(this.field_70170_p);
         bomb.setType((byte)12);
         bomb.func_82149_j(this);
         bomb.setMotion(d3, d4, d5, (double)0.25F, 0.65);
         this.field_70170_p.func_72838_d(bomb);
      }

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

   public boolean isCharging() {
      return this.getVexFlag(1);
   }

   public void setCharging(boolean charging) {
      this.setVexFlag(1, charging);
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

   public void skillBreakBlocks() {
      if (!this.field_70128_L) {
         if (this.getBlockH() != 0.0F) {
            int blocksbroke = 0;
            int i1 = MathHelper.func_76128_c(this.field_70163_u + 0.1);
            double l1 = this.field_70165_t;
            double i2 = this.field_70161_v;
            boolean flag = false;
            int Brangeatm = this.BGrange;
            int offsetT = 0;

            for(int k2 = -1 * this.BGrange; k2 <= 1 * this.BGrange; ++k2) {
               for(int l2 = -1 * this.BGrange; l2 <= 1 * this.BGrange; ++l2) {
                  for(int j = -1; j <= this.BGheight + 1; ++j) {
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
   }

   static {
      VEX_FLAGS = EntityDataManager.func_187226_a(EntityFlam.class, DataSerializers.field_187191_a);
   }

   class AIMoveControl extends EntityMoveHelper {
      public AIMoveControl(EntityFlam vex) {
         super(vex);
      }

      public void func_75641_c() {
         if (this.field_188491_h == Action.MOVE_TO && !EntityFlam.this.moveM) {
            double d0 = this.field_75646_b - EntityFlam.this.field_70165_t;
            double d1 = this.field_75647_c - EntityFlam.this.field_70163_u;
            double d2 = this.field_75644_d - EntityFlam.this.field_70161_v;
            double d3 = d0 * d0 + d1 * d1 + d2 * d2;
            d3 = (double)MathHelper.func_76133_a(d3);
            if (d3 < EntityFlam.this.func_174813_aQ().func_72320_b()) {
               this.field_188491_h = Action.WAIT;
               EntityFlam var10000 = EntityFlam.this;
               var10000.field_70159_w *= (double)0.5F;
               var10000 = EntityFlam.this;
               var10000.field_70181_x *= (double)0.5F;
               var10000 = EntityFlam.this;
               var10000.field_70179_y *= (double)0.5F;
            } else {
               EntityFlam var16 = EntityFlam.this;
               var16.field_70159_w += d0 / d3 * 0.05 * this.field_75645_e;
               var16 = EntityFlam.this;
               var16.field_70181_x += d1 / d3 * 0.05 * this.field_75645_e;
               var16 = EntityFlam.this;
               var16.field_70179_y += d2 / d3 * 0.05 * this.field_75645_e;
               if (EntityFlam.this.func_70638_az() == null) {
                  EntityFlam.this.field_70177_z = -((float)MathHelper.func_181159_b(EntityFlam.this.field_70159_w, EntityFlam.this.field_70179_y)) * (180F / (float)Math.PI);
                  EntityFlam.this.field_70761_aq = EntityFlam.this.field_70177_z;
               } else {
                  double d4 = EntityFlam.this.func_70638_az().field_70165_t - EntityFlam.this.field_70165_t;
                  double d5 = EntityFlam.this.func_70638_az().field_70161_v - EntityFlam.this.field_70161_v;
                  EntityFlam.this.field_70177_z = -((float)MathHelper.func_181159_b(d4, d5)) * (180F / (float)Math.PI);
                  EntityFlam.this.field_70761_aq = EntityFlam.this.field_70177_z;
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
         return !EntityFlam.this.func_70605_aq().func_75640_a() && EntityFlam.this.field_70146_Z.nextInt(7) == 0 && !EntityFlam.this.moveM;
      }

      public boolean func_75253_b() {
         return false;
      }

      public void func_75246_d() {
         BlockPos blockpos = new BlockPos(EntityFlam.this);
         byte flag = 1;
         double speed = (double)1.0F;
         if (EntityFlam.this.func_70638_az() != null && EntityFlam.this.func_70638_az().func_70089_S()) {
            EntityFlam.this.targetP = EntityFlam.this.func_70638_az().func_180425_c();
         }

         if (EntityFlam.this.targetP != null) {
            blockpos = EntityFlam.this.targetP;
            flag = 2;
         }

         for(int i = 0; i < 3; ++i) {
            BlockPos blockpos1 = blockpos.func_177982_a(EntityFlam.this.field_70146_Z.nextInt(15) - 7, EntityFlam.this.field_70146_Z.nextInt(11) - 5, EntityFlam.this.field_70146_Z.nextInt(15) - 7);
            if (flag == 2) {
               blockpos1 = blockpos.func_177982_a(EntityFlam.this.field_70146_Z.nextInt(6) - 2, EntityFlam.this.field_70146_Z.nextInt(7) - 2, EntityFlam.this.field_70146_Z.nextInt(6) - 2);
            } else if (flag == 3) {
               blockpos1 = blockpos.func_177982_a(EntityFlam.this.field_70146_Z.nextInt(4) + 3, EntityFlam.this.field_70146_Z.nextInt(5) + 4, EntityFlam.this.field_70146_Z.nextInt(4) + 3);
            }

            if (EntityFlam.this.field_70170_p.func_175623_d(blockpos1)) {
               EntityFlam.this.field_70765_h.func_75642_a((double)blockpos1.func_177958_n() + (double)0.5F, (double)blockpos1.func_177956_o() + (double)0.5F, (double)blockpos1.func_177952_p() + (double)0.5F, speed);
               if (EntityFlam.this.func_70638_az() == null) {
                  EntityFlam.this.func_70671_ap().func_75650_a((double)blockpos1.func_177958_n() + (double)0.5F, (double)blockpos1.func_177956_o() + (double)0.5F, (double)blockpos1.func_177952_p() + (double)0.5F, 180.0F, 20.0F);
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
         if (EntityFlam.this.targetP != null && !EntityFlam.this.func_70605_aq().func_75640_a() && EntityFlam.this.field_70146_Z.nextInt(7) == 0 && !EntityFlam.this.moveM) {
            return EntityFlam.this.func_174818_b(EntityFlam.this.targetP) > (double)4.0F;
         } else {
            return false;
         }
      }

      public boolean func_75253_b() {
         return EntityFlam.this.isCharging() && EntityFlam.this.targetP != null && !EntityFlam.this.moveM;
      }

      public void func_75249_e() {
         if (EntityFlam.this.func_70638_az() != null && EntityFlam.this.func_70638_az().func_70089_S()) {
            EntityFlam.this.targetP = EntityFlam.this.func_70638_az().func_180425_c();
         }

         EntityFlam.this.field_70765_h.func_75642_a((double)EntityFlam.this.targetP.func_177958_n() + (double)0.5F, (double)(EntityFlam.this.targetP.func_177956_o() + 2), (double)EntityFlam.this.targetP.func_177952_p() + (double)0.5F, 0.8);
         EntityFlam.this.setCharging(true);
      }

      public void func_75251_c() {
         EntityFlam.this.setCharging(false);
      }

      public void func_75246_d() {
         if (EntityFlam.this.func_70638_az() != null && EntityFlam.this.func_70638_az().func_70089_S()) {
            EntityFlam.this.targetP = EntityFlam.this.func_70638_az().func_180425_c();
         }

         if (EntityFlam.this.targetP != null) {
            double d0 = EntityFlam.this.func_174818_b(EntityFlam.this.targetP);
            if (d0 < (double)9.0F) {
               EntityFlam.this.field_70765_h.func_75642_a((double)EntityFlam.this.targetP.func_177958_n() + (double)0.5F, (double)(EntityFlam.this.targetP.func_177956_o() + 2), (double)EntityFlam.this.targetP.func_177952_p() + (double)0.5F, 0.8);
            }
         }

      }
   }
}
