package com.dhanantry.scapeandrunparasites.entity.ai.misc;

import com.dhanantry.scapeandrunparasites.block.IMetaName;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAINearestAttackableTargetStatus;
import com.dhanantry.scapeandrunparasites.init.SRPBlocks;
import com.dhanantry.scapeandrunparasites.util.ParasiteEventEntity;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfig;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigSystems;
import com.dhanantry.scapeandrunparasites.world.SRPSaveData;
import com.google.common.base.Predicate;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.passive.EntityWaterMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public abstract class EntityPStationary extends EntityPMalleable {
   protected double buried;
   protected double buriedT;
   protected boolean up = false;
   protected boolean onlyPeek;
   protected int peeking;
   protected boolean relocate;
   protected int delayBuried;

   public EntityPStationary(World worldIn) {
      super(worldIn);
      this.field_70714_bg.func_85156_a(this.aiWander);
      this.field_70714_bg.func_85156_a(this.folow);
      this.field_70714_bg.func_85156_a(this.jumpT);
      if (SRPConfig.mobattacking) {
         this.field_70715_bh.func_75776_a(4, new EntityAINearestAttackableTargetStatus(this, EntityPlayer.class, 0, true, true, (Predicate)null, (double)1.0F, 1.0F));
         this.field_70715_bh.func_75776_a(4, new EntityAINearestAttackableTargetStatus(this, EntityLiving.class, 0, true, true, new Predicate<EntityLiving>() {
            public boolean apply(@Nullable EntityLiving entity) {
               return !(entity instanceof EntityWaterMob) && !(entity instanceof EntityAnimal) && !(entity instanceof EntityVillager) && !ParasiteEventEntity.checkEntity(entity, SRPConfig.mobattackingBlackList, SRPConfig.mobattackingBlackListWhite);
            }
         }, (double)1.0F, 1.0F));
      } else {
         this.field_70715_bh.func_75776_a(4, new EntityAINearestAttackableTargetStatus(this, EntityPlayer.class, 0, true, true, (Predicate)null, (double)1.0F, 1.0F));
      }

      this.onlyPeek = false;
      this.relocate = false;
      this.valueEvDeath = SRPConfig.turretLoosingEPValue;
      this.delayBuried = 0;
   }

   public void func_70636_d() {
      if (!this.func_175446_cd()) {
         if (!this.field_70170_p.field_72995_K) {
            this.field_70165_t = this.field_70169_q;
            this.field_70161_v = this.field_70166_s;
            if (!this.field_70122_E) {
               this.field_70181_x -= (double)0.5F;
            }

            if (SRPConfigSystems.useEvolution && this.srpTicks == 20 && SRPConfigSystems.damageStationaryRS && this.getRSChance(SRPSaveData.get(this.field_70170_p).getEvolutionPhase(this.field_70170_p.field_73011_w.getDimension())) == (double)0.0F) {
               this.func_70097_a(DamageSource.field_76380_i, 1.0F);
            }
         }

         this.buried();
         this.liquidLeap = -100;
         super.func_70636_d();
         if (this.onlyPeek && this.field_70173_aa > 100) {
            if (this.func_70638_az() != null) {
               if (!this.func_70638_az().func_70089_S()) {
                  this.func_70624_b((EntityLivingBase)null);
               } else {
                  this.peeking = 0;
               }
            } else {
               ++this.peeking;
               if (this.peeking > 100) {
                  this.field_70170_p.func_72960_a(this, (byte)51);
                  this.up = true;
               }
            }
         }

         this.retreat(true);
      }
   }

   public void setPeek(boolean in) {
      this.onlyPeek = in;
   }

   public void func_70624_b(EntityLivingBase entitylivingbaseIn) {
      if (!(this.buried > (double)0.0F) && this.peeking <= 50) {
         super.func_70624_b(entitylivingbaseIn);
      }
   }

   public boolean buried() {
      if (!(this.buried > (double)0.0F)) {
         if (this.getParasiteStatus() == 3) {
            this.setParasiteStatus(0);
         } else if (!this.up) {
            this.buried = -0.1;
         }

         return false;
      } else {
         IBlockState state = this.field_70170_p.func_180495_p(this.func_180425_c().func_177977_b());
         if (state.func_177230_c() != Blocks.field_150350_a) {
            int id = Block.func_176210_f(state);

            for(int i = 0; i < 10; ++i) {
               this.field_70170_p.func_175688_a(EnumParticleTypes.BLOCK_CRACK, this.field_70165_t + (double)(this.field_70146_Z.nextFloat() * this.field_70130_N * 2.0F) - (double)this.field_70130_N, this.field_70163_u, this.field_70161_v + (double)(this.field_70146_Z.nextFloat() * this.field_70130_N * 2.0F) - (double)this.field_70130_N, this.field_70146_Z.nextGaussian() * 0.02, this.field_70146_Z.nextGaussian() * 0.02, this.field_70146_Z.nextGaussian() * 0.02, new int[]{id});
            }
         }

         --this.delayBuried;
         if (this.delayBuried > 0) {
            return true;
         } else {
            if (!this.up) {
               this.buried -= this.getBuriedSpeed();
            }

            return true;
         }
      }
   }

   public void setBuried() {
      this.setParasiteStatus(3);
      this.buried = this.buriedT;
   }

   protected void retreat(boolean dead) {
      if (this.up) {
         this.buried += this.getBuriedSpeed();
         this.setParasiteStatus(3);
         if (this.buried > this.buriedT && !this.field_70170_p.field_72995_K) {
            if (dead) {
               this.func_70106_y();
            } else if (this.func_70638_az() != null && ParasiteEventEntity.teleportDigging(this, 10.0F, this.func_70638_az().func_180425_c(), 5, 2)) {
               this.field_70170_p.func_72960_a(this, (byte)52);
               this.up = false;
            }
         }
      }

   }

   public double getBuriedSpeed() {
      return 0.08;
   }

   public boolean func_70097_a(DamageSource source, float amount) {
      boolean flag = super.func_70097_a(source, amount);
      if (flag && source == DamageSource.field_76368_d && this.getBlockH() != 0.0F) {
         this.skillBreakBlocks();
      }

      return flag;
   }

   @SideOnly(Side.CLIENT)
   public double getFloorTimer() {
      return this.func_175446_cd() ? -0.1 : this.buried;
   }

   public double getRSChance(byte in) {
      switch (in) {
         case 1:
            return SRPConfigSystems.reinforcementSystemChanceOne;
         case 2:
            return SRPConfigSystems.reinforcementSystemChanceTwo;
         case 3:
            return SRPConfigSystems.reinforcementSystemChanceThree;
         case 4:
            return SRPConfigSystems.reinforcementSystemChanceFour;
         case 5:
            return SRPConfigSystems.reinforcementSystemChanceFive;
         case 6:
            return SRPConfigSystems.reinforcementSystemChanceSix;
         case 7:
            return SRPConfigSystems.reinforcementSystemChanceSeven;
         case 8:
            return SRPConfigSystems.reinforcementSystemChanceEight;
         case 9:
            return SRPConfigSystems.reinforcementSystemChanceNine;
         case 10:
            return SRPConfigSystems.reinforcementSystemChanceTen;
         default:
            return (double)0.0F;
      }
   }

   public void func_70108_f(Entity entityIn) {
   }

   protected void func_82167_n(Entity entityIn) {
   }

   public void func_70653_a(Entity entityIn, float strength, double xRatio, double zRatio) {
   }

   public boolean func_96092_aw() {
      return false;
   }

   public void func_70014_b(NBTTagCompound compound) {
      super.func_70014_b(compound);
      compound.func_74757_a("parasitedepeek", this.onlyPeek);
      compound.func_74757_a("parasiteuppp", this.up);
   }

   public void func_70037_a(NBTTagCompound compound) {
      super.func_70037_a(compound);
      if (compound.func_150297_b("parasitedepeek", 99)) {
         this.setPeek(compound.func_74767_n("parasitedepeek"));
      }

      if (compound.func_150297_b("parasiteuppp", 99)) {
         this.up = compound.func_74767_n("parasiteuppp");
      }

   }

   @SideOnly(Side.CLIENT)
   public void func_70103_a(byte id) {
      if (id == 50) {
         this.buried = this.buriedT;
      } else if (id == 51) {
         this.up = true;
      } else if (id == 52) {
         this.onlyPeek = true;
      } else {
         super.func_70103_a(id);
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
         int offsetT = -1;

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
                  if (bHard <= this.getBlockH() && bHard > 0.0F && (!(block instanceof IMetaName) || block == SRPBlocks.ParasiteCanister) && block != SRPBlocks.BiomeHeart && block != SRPBlocks.ColonyHeart && block != SRPBlocks.ParasiteRubbleDense && block != SRPBlocks.ParasiteCanisterActive && block != SRPBlocks.dodN) {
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

   public boolean func_70067_L() {
      return true;
   }
}
