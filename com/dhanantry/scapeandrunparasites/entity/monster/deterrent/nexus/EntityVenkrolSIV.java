package com.dhanantry.scapeandrunparasites.entity.monster.deterrent.nexus;

import com.dhanantry.scapeandrunparasites.entity.EntityBody;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAIVenkrolSummon;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityBodyParts;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityPInfected;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityPPrimitive;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityPStationaryArchitect;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityParasiteBase;
import com.dhanantry.scapeandrunparasites.entity.monster.EntityTendril;
import com.dhanantry.scapeandrunparasites.entity.monster.primitive.EntityBano;
import com.dhanantry.scapeandrunparasites.entity.monster.primitive.EntityCanra;
import com.dhanantry.scapeandrunparasites.entity.monster.primitive.EntityEmana;
import com.dhanantry.scapeandrunparasites.entity.monster.primitive.EntityHull;
import com.dhanantry.scapeandrunparasites.entity.monster.primitive.EntityNogla;
import com.dhanantry.scapeandrunparasites.entity.monster.primitive.EntityRanrac;
import com.dhanantry.scapeandrunparasites.entity.monster.primitive.EntityShyco;
import com.dhanantry.scapeandrunparasites.init.SRPPotions;
import com.dhanantry.scapeandrunparasites.util.ParasiteEventEntity;
import com.dhanantry.scapeandrunparasites.util.ParasiteEventWorld;
import com.dhanantry.scapeandrunparasites.util.SRPAttributes;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfig;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigMobs;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigWorld;
import java.util.List;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BossInfoServer;
import net.minecraft.world.World;
import net.minecraft.world.BossInfo.Color;
import net.minecraft.world.BossInfo.Overlay;

public class EntityVenkrolSIV extends EntityPStationaryArchitect implements EntityBodyParts {
   public EntityAIVenkrolSummon summonV;
   private int count;
   private int tCount;
   private int ticksss;
   private EntityBody head;
   private final BossInfoServer bossInfo;

   public EntityVenkrolSIV(World worldIn) {
      super(worldIn);
      this.summonV = new EntityAIVenkrolSummon(this, SRPConfigMobs.venkrolsivlimit, 20 * SRPConfigMobs.venkrolsivCooldown, 4, SRPConfigMobs.venkrolsivCAMinimumV, (double)SRPConfigMobs.venkrolsivCAExtraM);
      this.bossInfo = (BossInfoServer)(new BossInfoServer(this.func_145748_c_(), Color.RED, Overlay.PROGRESS)).func_186741_a(false);
      this.func_70105_a(0.8F, 6.9F);
      this.field_70158_ak = true;
      this.head = new EntityBody(this, 1.9F, 1.9F, 1.0F, 0.0F, 7.0F, -1, 1, false, 0.2F);
      this.totalP = SRPConfigMobs.venkrolsivTotalActiveMobs;
      this.mobID = new int[this.totalP + SRPConfigMobs.venkrolsivlimit];
      this.mobPT = new int[this.totalP + SRPConfigMobs.venkrolsivlimit];
      this.stage = 4;
      this.field_70728_aV = SRPAttributes.XP_ADAPTED * 4;

      for(int i = 0; i < this.mobID.length; ++i) {
         this.mobID[i] = -777;
      }

      this.setBODY(1.0F);
      this.field_70714_bg.func_75776_a(2, this.summonV);
      this.damageCap = SRPConfig.nexussivCap;
      this.count = 200;
      this.tCount = 300;
      this.ticksss = 0;
      this.pointCap = SRPConfig.nexussivPointCap;
      this.pointReduction = SRPConfig.nexussivPointRed;
      this.chanceLearn = SRPConfig.nexussivChanceLe;
      this.chanceLearnFire = SRPConfig.nexussivChanceLeFire;
      this.DamageTypeCap = SRPConfig.nexussivPointDamCap;
      this.valueEvDeath = SRPConfig.nexussivLoosingEPValue;
   }

   public void setSkillBreakBlocksValues(float hardness, int heightIn, int rangeIn) {
      this.blockH = hardness;
      this.BGheight = heightIn + 2;
      this.BGrange = rangeIn;
   }

   public int getParasiteIDRegister() {
      return 41;
   }

   protected void func_184651_r() {
      this.field_70715_bh.func_75776_a(1, new EntityAIHurtByTarget(this, true, new Class[0]));
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(SRPAttributes.VENKROLSIV_HEALTH);
      this.func_110148_a(SharedMonsterAttributes.field_188791_g).func_111128_a(SRPAttributes.VENKROLSIV_ARMOR);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(SRPAttributes.VENKROLSIV_ATTACK_DAMAGE);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(SRPConfig.nexussivFollow);
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.head.func_70071_h_();
      --this.count;
      --this.tCount;
      if (this.getParasiteStatus() == 0) {
         this.setBODY(0.04F);
      } else {
         this.setBODY(-0.04F);
      }

      this.spawnThunder();
      this.placeBiome();
   }

   private void spawnThunder() {
      if (!this.field_70170_p.field_72995_K && this.field_70146_Z.nextDouble() < 0.015) {
         if (this.tCount > 0) {
            return;
         }

         if (this.count < 0 && this.upgradeParasites()) {
            this.tCount = 300;
            this.count = 300;
            return;
         }

         int range = 64;
         double randomx = (double)this.field_70146_Z.nextInt(range);
         double randomz = (double)this.field_70146_Z.nextInt(range);
         double negative = (double)this.field_70146_Z.nextInt(2);
         if (negative == (double)0.0F) {
            randomx *= (double)-1.0F;
         }

         negative = (double)this.field_70146_Z.nextInt(2);
         if (negative == (double)0.0F) {
            randomz *= (double)-1.0F;
         }

         BlockPos ray = ParasiteEventEntity.getFloor(this.field_70170_p, new BlockPos(randomx + this.field_70165_t, this.field_70163_u, randomz + this.field_70161_v), 5);
         if (ray != null) {
            if (SRPConfig.thunderEnable) {
               this.field_70170_p.func_72942_c(new EntityLightningBolt(this.field_70170_p, (double)ray.func_177958_n(), (double)ray.func_177956_o(), (double)ray.func_177952_p(), true));
            }

            this.tCount = 200;
         }
      }

   }

   private boolean upgradeParasites() {
      int count = 3;
      int current = 0;
      AxisAlignedBB axisalignedbb = (new AxisAlignedBB(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70165_t + (double)1.0F, this.field_70163_u + (double)1.0F, this.field_70161_v + (double)1.0F)).func_72314_b((double)48.0F, (double)34.0F, (double)48.0F);
      List<EntityParasiteBase> moblist = this.field_70170_p.func_72872_a(EntityPInfected.class, axisalignedbb);

      for(EntityParasiteBase mob : moblist) {
         if (mob instanceof EntityPStationaryArchitect && (mob.getParasiteIDRegister() == 16 || mob.getParasiteIDRegister() == 18 || mob.getParasiteIDRegister() == 19)) {
            ((EntityPStationaryArchitect)mob).setActualT(0);
         }
      }

      if (moblist.size() > SRPConfig.nexussivCapUpgrade) {
         return true;
      } else {
         for(EntityParasiteBase mob : moblist) {
            if (mob.getParasiteIDRegister() != 64) {
               ++current;
               this.thunderParasite(mob, 1);
               if (current >= count) {
                  return true;
               }
            }
         }

         if (current >= count) {
            return true;
         } else {
            for(EntityParasiteBase mob : this.field_70170_p.func_72872_a(EntityPPrimitive.class, axisalignedbb)) {
               ++current;
               this.thunderParasite(mob, 2);
               if (current >= count) {
                  return true;
               }
            }

            return false;
         }
      }
   }

   private void thunderParasite(EntityParasiteBase in, int type) {
      if (ParasiteEventEntity.canSpawnNext) {
         switch (type) {
            case 1:
               EntityParasiteBase out = new EntityTendril(this.field_70170_p);
               switch (this.field_70146_Z.nextInt(7)) {
                  case 0:
                     if (SRPConfigMobs.emanaEnabled) {
                        out = new EntityEmana(in.field_70170_p);
                     }
                     break;
                  case 1:
                     if (SRPConfigMobs.canraEnabled) {
                        out = new EntityCanra(in.field_70170_p);
                     }
                     break;
                  case 2:
                     if (SRPConfigMobs.zetmoEnabled) {
                        out = new EntityBano(in.field_70170_p);
                     }
                     break;
                  case 3:
                     if (SRPConfigMobs.shycoEnabled) {
                        out = new EntityShyco(in.field_70170_p);
                     }
                     break;
                  case 4:
                     if (SRPConfigMobs.arachnidaEnabled) {
                        out = new EntityRanrac(in.field_70170_p);
                     }
                     break;
                  case 5:
                     if (SRPConfigMobs.noglaEnabled) {
                        out = new EntityNogla(in.field_70170_p);
                     }
                     break;
                  case 6:
                     if (SRPConfigMobs.hullEnabled) {
                        out = new EntityHull(in.field_70170_p);
                     }
               }

               if (SRPConfig.thunderEnable) {
                  in.field_70170_p.func_72942_c(new EntityLightningBolt(in.field_70170_p, in.field_70165_t, in.field_70163_u, in.field_70161_v, true));
               }

               ParasiteEventEntity.spawnNext(in, out, true, true);
               break;
            case 2:
               if (SRPConfig.thunderEnable) {
                  in.field_70170_p.func_72942_c(new EntityLightningBolt(in.field_70170_p, in.field_70165_t, in.field_70163_u, in.field_70161_v, true));
               }

               in.setKillC(in.getKillC() + (double)1000.0F);
         }

      }
   }

   protected void func_70619_bc() {
      super.func_70619_bc();
      this.bossInfo.func_186735_a(this.func_110143_aJ() / this.func_110138_aP());
   }

   public void func_96094_a(String name) {
      super.func_96094_a(name);
      this.bossInfo.func_186739_a(this.func_145748_c_());
   }

   public void func_184178_b(EntityPlayerMP player) {
   }

   public void func_184203_c(EntityPlayerMP player) {
      super.func_184203_c(player);
      this.bossInfo.func_186761_b(player);
   }

   public boolean func_70097_a(DamageSource source, float amount) {
      boolean flag = super.func_70097_a(source, amount);
      if (flag && source.func_76346_g() != null && source.func_76346_g() instanceof EntityPlayerMP) {
         this.bossInfo.func_186760_a((EntityPlayerMP)source.func_76346_g());
      }

      return flag;
   }

   public boolean attackEntityBodyFrom(DamageSource source, float amount, int id, boolean notify) {
      if (this.field_70146_Z.nextBoolean()) {
         SRPPotions.applyStackPotion(SRPPotions.BLEED_E, this, 80, 0);
      }

      return this.func_70097_a(source, amount * 3.0F);
   }

   public void func_70106_y() {
      if (this.head != null) {
         this.field_70170_p.func_72973_f(this.head);
      }

      super.func_70106_y();
   }

   public float func_70047_e() {
      return 8.1F;
   }

   public void setBODY(float in) {
      in += this.getBODY();
      if (in > 0.5F) {
         in = 0.5F;
      }

      if (in < 0.0F) {
         in = 0.0F;
      }

      this.body = in;
   }

   private void placeBiome() {
      if (this.field_70173_aa >= 1200) {
         if (!this.field_70170_p.field_72995_K) {
            ++this.ticksss;
            if (this.ticksss >= 20) {
               this.ticksss = 0;
               if (ParasiteEventWorld.canBiomeStillExist(this.field_70170_p, this.func_180425_c(), true) >= 1) {
                  this.ticksss = -1000;
               } else {
                  int range = 7;
                  int attemp = 3;
                  int mini = 5;

                  while(attemp > 0) {
                     --attemp;
                     double randomx = (double)this.field_70146_Z.nextInt(range);
                     double randomz = (double)this.field_70146_Z.nextInt(range);
                     double negative = (double)this.field_70146_Z.nextInt(2);
                     if (negative == (double)0.0F) {
                        randomx = randomx * (double)-1.0F - (double)mini;
                     } else {
                        randomx += (double)mini;
                     }

                     negative = (double)this.field_70146_Z.nextInt(2);
                     if (negative == (double)0.0F) {
                        randomz = randomz * (double)-1.0F - (double)mini;
                     } else {
                        randomz += (double)mini;
                     }

                     BlockPos pos = new BlockPos(this.field_70165_t + randomx, this.field_70163_u, this.field_70161_v + randomz);
                     pos = ParasiteEventEntity.getFloor(this.field_70170_p, pos, 5);
                     if (pos != null && ParasiteEventWorld.placeHeartInWorld(this.field_70170_p, pos) == 1) {
                        this.ticksss = -1000;
                        return;
                     }
                  }

                  this.ticksss = -100;
               }
            }
         }
      }
   }

   public boolean func_70692_ba() {
      return SRPConfig.rsDespawn;
   }

   public void setBodyPartDead(int id) {
   }

   public float getBombDamage() {
      return (float)SRPAttributes.VENKROLSIV_ATTACK_DAMAGE;
   }

   public void func_70645_a(DamageSource cause) {
      if (!this.field_70170_p.field_72995_K) {
         if (!SRPConfigWorld.coloniesActivated && !this.canChangeVariant) {
            super.func_70645_a(cause);
         } else if (ParasiteEventWorld.numberofColonies(this.field_70170_p) < 1 && !this.canChangeVariant) {
            super.func_70645_a(cause);
         } else {
            ParasiteEventEntity.checkColony(this.field_70170_p, cause, this);
            ParasiteEventEntity.spawnNext(this, new EntityVenkrolSIII(this.field_70170_p), true, false);
         }
      }

   }
}
