package com.dhanantry.scapeandrunparasites.entity.ai;

import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityParasiteBase;
import com.dhanantry.scapeandrunparasites.init.SRPPotions;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigSystems;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.pathfinding.Path;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class EntityAIAttackMeleeStatus extends EntityAIBase {
   World world;
   protected EntityParasiteBase attacker;
   protected int attackTick;
   double speedTowardsTarget;
   boolean longMemory;
   Path path;
   private int delayCounter;
   private double targetX;
   private double targetY;
   private double targetZ;
   private double blockDistance;
   private int failedPathFindingPenalty;
   private boolean canPenalize;
   private int attackCooldown;

   public EntityAIAttackMeleeStatus(EntityParasiteBase creature, double speedIn, boolean useLongMemory, double runningD) {
      this.failedPathFindingPenalty = 0;
      this.canPenalize = false;
      this.attacker = creature;
      this.world = creature.field_70170_p;
      this.speedTowardsTarget = speedIn;
      this.longMemory = useLongMemory;
      this.blockDistance = runningD * runningD;
      this.func_75248_a(3);
      this.attackCooldown = 20;
   }

   public EntityAIAttackMeleeStatus(EntityParasiteBase creature, double speedIn, boolean useLongMemory, double runningD, int attCool) {
      this(creature, speedIn, useLongMemory, runningD);
      this.attackCooldown = attCool;
   }

   public boolean func_75250_a() {
      EntityLivingBase entitylivingbase = this.attacker.func_70638_az();
      if (entitylivingbase == null) {
         return false;
      } else if (entitylivingbase.func_70089_S() && this.attacker.shouldWorkTask()) {
         if (this.canPenalize) {
            if (--this.delayCounter <= 0) {
               this.path = this.attacker.func_70661_as().func_75494_a(entitylivingbase);
               this.delayCounter = 4 + this.attacker.func_70681_au().nextInt(7);
               return this.path != null;
            } else {
               return true;
            }
         } else {
            this.path = this.attacker.func_70661_as().func_75494_a(entitylivingbase);
            if (this.path != null) {
               return true;
            } else {
               return this.getAttackReachSqr(entitylivingbase) >= this.attacker.func_70092_e(entitylivingbase.field_70165_t, entitylivingbase.func_174813_aQ().field_72338_b, entitylivingbase.field_70161_v);
            }
         }
      } else {
         return false;
      }
   }

   public boolean func_75253_b() {
      EntityLivingBase entitylivingbase = this.attacker.func_70638_az();
      if (entitylivingbase == null) {
         return false;
      } else if (entitylivingbase.func_70089_S() && this.attacker.shouldWorkTask()) {
         if (!this.longMemory) {
            return !this.attacker.func_70661_as().func_75500_f();
         } else if (!this.attacker.func_180485_d(new BlockPos(entitylivingbase))) {
            return false;
         } else {
            return !(entitylivingbase instanceof EntityPlayer) || !((EntityPlayer)entitylivingbase).func_175149_v() && !((EntityPlayer)entitylivingbase).func_184812_l_();
         }
      } else {
         return false;
      }
   }

   public void func_75249_e() {
      EntityLivingBase entitylivingbase = this.attacker.func_70638_az();
      if (this.attacker.getParasiteStatus() <= 2 && this.attacker.getLLeap() < 1) {
         if (!(this.attacker.func_70068_e(entitylivingbase) > this.blockDistance) && this.attacker.getAttackCooldownAni() != 0) {
            this.attacker.func_70661_as().func_75484_a(this.path, (double)1.0F);
            this.attacker.setParasiteStatus(1);
         } else {
            this.attacker.func_70661_as().func_75484_a(this.path, this.speedTowardsTarget);
            this.attacker.setParasiteStatus(2);
            this.attacker.setAttackCooldownAni(0);
         }
      }

      this.delayCounter = 0;
   }

   public void func_75251_c() {
      EntityLivingBase entitylivingbase = this.attacker.func_70638_az();
      if (entitylivingbase instanceof EntityPlayer && (((EntityPlayer)entitylivingbase).func_175149_v() || ((EntityPlayer)entitylivingbase).func_184812_l_())) {
         this.attacker.func_70624_b((EntityLivingBase)null);
      }

      this.attacker.func_70661_as().func_75499_g();
   }

   public void func_75246_d() {
      EntityLivingBase entitylivingbase = this.attacker.func_70638_az();
      if (entitylivingbase != null) {
         this.attacker.func_70671_ap().func_75651_a(entitylivingbase, 30.0F, 30.0F);
         double d0 = this.attacker.func_70092_e(entitylivingbase.field_70165_t, entitylivingbase.func_174813_aQ().field_72338_b, entitylivingbase.field_70161_v);
         --this.delayCounter;
         if ((this.longMemory || this.attacker.func_70635_at().func_75522_a(entitylivingbase)) && this.delayCounter <= 0 && (this.targetX == (double)0.0F && this.targetY == (double)0.0F && this.targetZ == (double)0.0F || entitylivingbase.func_70092_e(this.targetX, this.targetY, this.targetZ) >= (double)1.0F || this.attacker.func_70681_au().nextFloat() < 0.05F)) {
            this.targetX = entitylivingbase.field_70165_t;
            this.targetY = entitylivingbase.func_174813_aQ().field_72338_b;
            this.targetZ = entitylivingbase.field_70161_v;
            this.delayCounter = 4 + this.attacker.func_70681_au().nextInt(7);
            if (this.canPenalize) {
               this.delayCounter += this.failedPathFindingPenalty;
               if (this.attacker.func_70661_as().func_75505_d() != null) {
                  PathPoint finalPathPoint = this.attacker.func_70661_as().func_75505_d().func_75870_c();
                  if (finalPathPoint != null && entitylivingbase.func_70092_e((double)finalPathPoint.field_75839_a, (double)finalPathPoint.field_75837_b, (double)finalPathPoint.field_75838_c) < (double)1.0F) {
                     this.failedPathFindingPenalty = 0;
                  } else {
                     this.failedPathFindingPenalty += 10;
                  }
               } else {
                  this.failedPathFindingPenalty += 10;
               }
            }

            if (d0 > (double)1024.0F) {
               this.delayCounter += 10;
            } else if (d0 > (double)256.0F) {
               this.delayCounter += 5;
            }

            if (this.attacker.getParasiteStatus() <= 2 && this.attacker.getLLeap() < 1) {
               if (!(this.attacker.func_70068_e(entitylivingbase) > this.blockDistance) && this.attacker.getAttackCooldownAni() != 0) {
                  if (!this.attacker.func_70661_as().func_75497_a(entitylivingbase, (double)1.0F)) {
                     this.delayCounter += 15;
                  }

                  this.attacker.setParasiteStatus(1);
               } else {
                  if (!this.attacker.func_70661_as().func_75497_a(entitylivingbase, this.speedTowardsTarget)) {
                     this.delayCounter += 15;
                  }

                  this.attacker.setParasiteStatus(2);
                  this.attacker.setAttackCooldownAni(0);
               }
            }
         }

         --this.attackTick;
         if (this.attackTick > 0 && this.attacker.func_70644_a(SRPPotions.PIVOT_E)) {
            this.attackTick -= this.attacker.func_70660_b(SRPPotions.PIVOT_E).func_76458_c() * 2;
         }

         this.checkAndPerformAttack(entitylivingbase, d0);
      }
   }

   protected void checkAndPerformAttack(EntityLivingBase target, double distance) {
      double d0 = this.getAttackReachSqr(target);
      if (!this.isTargetParasite(target)) {
         if (distance <= d0 && this.attackTick <= 0 && this.attacker.func_70685_l(target)) {
            this.attackTick = this.attackCooldown;
            this.attacker.func_70652_k(target);
         }

      }
   }

   protected double getAttackReachSqr(EntityLivingBase attackTarget) {
      return (double)(this.attacker.field_70130_N * 2.0F * this.attacker.field_70130_N * 2.0F + attackTarget.field_70130_N);
   }

   protected boolean isTargetParasite(EntityLivingBase target) {
      if (SRPConfigSystems.useOneMind && target instanceof EntityParasiteBase) {
         if (((EntityParasiteBase)target).func_70638_az() instanceof EntityParasiteBase) {
            this.attacker.func_70624_b((EntityLivingBase)null);
            return true;
         } else {
            if (SRPPotions.applySense(this.attacker, 200, this.attacker.func_70068_e(target), SRPConfigSystems.oneMinRangeCap)) {
               this.attacker.func_70624_b(((EntityParasiteBase)target).func_70638_az());
            } else {
               this.attacker.func_70624_b((EntityLivingBase)null);
            }

            return true;
         }
      } else {
         return false;
      }
   }
}
