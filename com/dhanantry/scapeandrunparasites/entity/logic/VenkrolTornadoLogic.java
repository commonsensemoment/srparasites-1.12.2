package com.dhanantry.scapeandrunparasites.entity.logic;

import com.dhanantry.scapeandrunparasites.init.SRPItems;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigWorld;
import java.util.List;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.World;

public class VenkrolTornadoLogic {
   public static void tickTornadoEffects(EntityLivingBase venkrol) {
      if (SRPConfigWorld.venkrolTornadoEnabled) {
         if (venkrol != null) {
            World world = venkrol.field_70170_p;
            if (world != null && !world.field_72995_K) {
               if (world.func_72896_J() && world.func_72911_I()) {
                  double x = venkrol.field_70165_t;
                  double y = venkrol.field_70163_u;
                  double z = venkrol.field_70161_v;
                  double maxRadius = (double)120.0F;
                  double height = (double)50.0F;
                  AxisAlignedBB box = new AxisAlignedBB(x - maxRadius, y, z - maxRadius, x + maxRadius, y + height, z + maxRadius);
                  List<EntityLivingBase> targets = world.func_72872_a(EntityLivingBase.class, box);
                  if (!targets.isEmpty()) {
                     for(EntityLivingBase e : targets) {
                        if (e != venkrol && e.func_70089_S() && !isSRPParasite(e) && !(e.field_70163_u < venkrol.field_70163_u)) {
                           applyTornadoForces(venkrol, e, maxRadius);
                        }
                     }

                  }
               }
            }
         }
      }
   }

   private static boolean isSRPParasite(EntityLivingBase e) {
      ResourceLocation rl = EntityList.func_191301_a(e);
      if (rl == null) {
         return false;
      } else {
         String modid = rl.func_110624_b();
         return "srparasites".equals(modid);
      }
   }

   private static void applyTornadoForces(EntityLivingBase venkrol, EntityLivingBase target, double maxRadius) {
      if (target instanceof EntityPlayer) {
         EntityPlayer player = (EntityPlayer)target;
         ItemStack boots = (ItemStack)player.field_71071_by.field_70460_b.get(0);
         if (!boots.func_190926_b() && boots.func_77973_b() == SRPItems.VENKROL_BOOTS) {
            return;
         }

         if (player.func_175149_v()) {
            return;
         }

         if (player.field_71075_bZ.field_75098_d && player.field_71075_bZ.field_75100_b) {
            return;
         }
      }

      World world = venkrol.field_70170_p;
      if (world != null) {
         if (!target.func_184218_aH() && !target.field_70128_L) {
            double dx = venkrol.field_70165_t - target.field_70165_t;
            double dz = venkrol.field_70161_v - target.field_70161_v;
            double distSq = dx * dx + dz * dz;
            if (distSq < 1.0E-4) {
               distSq = 1.0E-4;
            }

            double horizDist = Math.sqrt(distSq);
            if (!(horizDist > maxRadius)) {
               double normX = dx / horizDist;
               double normZ = dz / horizDist;
               double pullTierFactor;
               if (horizDist >= (double)50.0F) {
                  pullTierFactor = 0.05;
               } else if (horizDist >= (double)25.0F) {
                  pullTierFactor = 0.1;
               } else if (horizDist >= (double)15.0F) {
                  pullTierFactor = 0.2;
               } else if (horizDist >= (double)10.0F) {
                  pullTierFactor = 0.35;
               } else if (horizDist >= (double)5.0F) {
                  pullTierFactor = 0.55;
               } else {
                  pullTierFactor = (double)1.0F;
               }

               double basePullStrength = 0.08;
               double baseSwirlStrength = 0.07;
               double pullStrength = basePullStrength * pullTierFactor;
               double swirlStrength = baseSwirlStrength * pullTierFactor;
               double swirlX = -normZ;
               double innerLiftRadius = (double)15.0F;
               double liftAccel = (double)0.0F;
               if (horizDist <= innerLiftRadius) {
                  double liftFactor = (double)1.0F - horizDist / innerLiftRadius;
                  if (liftFactor < (double)0.0F) {
                     liftFactor = (double)0.0F;
                  }

                  if (liftFactor > (double)1.0F) {
                     liftFactor = (double)1.0F;
                  }

                  double baseLiftAccel = (double)0.25F;
                  liftAccel = baseLiftAccel * liftFactor;
               }

               double heightAboveVenkrol = target.field_70163_u - venkrol.field_70163_u;
               boolean inFlingZone = heightAboveVenkrol > (double)16.0F && horizDist < (double)12.0F;
               if (!(heightAboveVenkrol > (double)18.0F) || !(horizDist > (double)18.0F)) {
                  double radialDirX = normX;
                  double radialDirZ = normZ;
                  if (inFlingZone) {
                     radialDirX = -normX;
                     radialDirZ = -normZ;
                     double flingFactor = (double)1.0F - Math.min(horizDist / (double)12.0F, (double)1.0F);
                     double baseFlingMult = 1.4;
                     double maxFlingMult = (double)6.0F;
                     double flingMult = baseFlingMult + (maxFlingMult - baseFlingMult) * flingFactor;
                     pullStrength *= flingMult;
                     double baseSwirlMult = (double)1.0F;
                     double maxSwirlMult = 2.3;
                     double swirlMult = baseSwirlMult + (maxSwirlMult - baseSwirlMult) * flingFactor;
                     swirlStrength *= swirlMult;
                     double outwardBurst = 1.1 * flingFactor;
                     target.field_70159_w += radialDirX * outwardBurst;
                     target.field_70179_y += radialDirZ * outwardBurst;
                     double downwardBoost = -0.16 * flingFactor;
                     target.field_70181_x += downwardBoost;
                     if (target.field_70181_x < -1.6) {
                        target.field_70181_x = -1.6;
                     }
                  } else if (liftAccel > (double)0.0F && heightAboveVenkrol < (double)25.0F) {
                     target.field_70181_x += liftAccel;
                     if (target.field_70181_x > 1.2) {
                        target.field_70181_x = 1.2;
                     }

                     target.field_70143_R = 0.0F;
                  }

                  double awayX = -normX;
                  double awayZ = -normZ;
                  double dotAway = target.field_70159_w * awayX + target.field_70179_y * awayZ;
                  double forceScale;
                  if (dotAway > (double)0.0F) {
                     forceScale = (double)1.0F;
                  } else {
                     forceScale = (double)0.25F;
                  }

                  pullStrength *= forceScale;
                  target.field_70159_w += radialDirX * pullStrength + swirlX * swirlStrength;
                  target.field_70179_y += radialDirZ * pullStrength + normX * swirlStrength;
                  target.field_70133_I = true;
               }
            }
         }
      }
   }
}
