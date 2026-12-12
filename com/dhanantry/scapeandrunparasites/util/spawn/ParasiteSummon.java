package com.dhanantry.scapeandrunparasites.util.spawn;

import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityCanSummon;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityPBeckon;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityPStationaryArchitect;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityParasiteBase;
import com.dhanantry.scapeandrunparasites.entity.monster.deterrent.nexus.EntityVenkrol;
import com.dhanantry.scapeandrunparasites.entity.monster.deterrent.nexus.EntityVenkrolSII;
import com.dhanantry.scapeandrunparasites.entity.monster.deterrent.nexus.EntityVenkrolSIII;
import com.dhanantry.scapeandrunparasites.entity.projectile.EntityDropPod;
import com.dhanantry.scapeandrunparasites.entity.projectile.EntityMeteor;
import com.dhanantry.scapeandrunparasites.init.SRPBlocks;
import com.dhanantry.scapeandrunparasites.network.MsgQlipShake;
import com.dhanantry.scapeandrunparasites.network.SRPNetwork;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfig;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigSystems;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigWorld;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class ParasiteSummon {
   public static void spawnM(EntityParasiteBase entityin, String[] out, int particle, boolean cannotDespawn, String name) {
      if (!entityin.field_70170_p.field_72995_K) {
         Random rand = new Random();
         double x = entityin.field_70165_t;
         double y = entityin.field_70163_u;
         double z = entityin.field_70161_v;

         for(String s : out) {
            if (s != null) {
               String[] entityC = s.split(";");
               int max = Integer.parseInt(entityC[1]);
               int min = Integer.parseInt(entityC[2]);
               int count = 0;
               int total;
               if (min == max) {
                  total = min;
               } else {
                  total = rand.nextInt(max - min + 1) + min;
               }

               for(ResourceLocation entityR = new ResourceLocation(entityC[0]); count < total; ++count) {
                  EntityLiving entityout = (EntityLiving)EntityList.func_188429_b(entityR, entityin.field_70170_p);
                  if (entityout == null) {
                     return;
                  }

                  entityout.func_70012_b(x, y + (double)(entityin.field_70131_O / 2.0F) + (double)0.5F, z, entityin.field_70177_z, entityin.field_70125_A);
                  entityout.func_180482_a(entityin.field_70170_p.func_175649_E(new BlockPos(entityout)), (IEntityLivingData)null);
                  if (entityout instanceof EntityParasiteBase && cannotDespawn) {
                     EntityParasiteBase parasite = (EntityParasiteBase)entityout;
                     parasite.cannotDespawn(SRPConfig.convertedDespawn);
                     entityin.field_70170_p.func_72838_d(parasite);
                  } else {
                     entityin.field_70170_p.func_72838_d(entityout);
                  }
               }
            }
         }
      }

   }

   public static boolean SummonM(EntityLivingBase entityin, String[] out, int minRange, int maxRange, @Nullable EntityLivingBase target) {
      if (!entityin.field_70170_p.field_72995_K) {
         Random rand = new Random();
         double x = entityin.field_70165_t;
         double y = entityin.field_70163_u;
         double z = entityin.field_70161_v;
         double var10000 = (double)(rand.nextInt(maxRange - minRange + 1) + minRange);
         var10000 = (double)(rand.nextInt(maxRange - minRange + 1) + minRange);
         int index = rand.nextInt(out.length);
         int limit = 0;
         boolean flag = true;

         while(true) {
            EntityLiving entityout;
            while(true) {
               if (!flag) {
                  return false;
               }

               if (index >= out.length) {
                  index = 0;
                  ++limit;
               }

               if (limit == 2) {
                  return false;
               }

               if (out[index] != null) {
                  String[] entityC = out[index].split(";");
                  double chance = Double.parseDouble(entityC[1]);
                  if (rand.nextDouble() <= chance) {
                     double randomx = (double)(rand.nextInt(maxRange - minRange + 1) + minRange);
                     double randomz = (double)(rand.nextInt(maxRange - minRange + 1) + minRange);
                     if (rand.nextBoolean()) {
                        randomx *= (double)-1.0F;
                     }

                     if (rand.nextBoolean()) {
                        randomz *= (double)-1.0F;
                     }

                     if (entityin.field_70170_p.func_180495_p(new BlockPos(x + randomx, y, z + randomz)).func_177230_c() == Blocks.field_150350_a && entityin.field_70170_p.func_180495_p(new BlockPos(x + randomx, y - (double)1.0F, z + randomz)).func_177230_c() != Blocks.field_150350_a) {
                        entityout = (EntityLiving)EntityList.func_188429_b(new ResourceLocation(entityC[0]), entityin.field_70170_p);
                        if (entityout == null) {
                           return false;
                        }

                        entityout.func_70012_b(x + randomx, y, z + randomz, entityin.field_70177_z, entityin.field_70125_A);
                        if (entityin.field_70170_p.func_184144_a(entityout, entityout.func_174813_aQ()).isEmpty()) {
                           if (entityin.field_70170_p.func_175674_a(entityout, entityout.func_174813_aQ().func_186662_g((double)0.25F), EntitySelectors.field_94557_a).isEmpty()) {
                              entityout.func_180482_a(entityin.field_70170_p.func_175649_E(new BlockPos(entityout)), (IEntityLivingData)null);
                              if (!(entityin instanceof EntityCanSummon)) {
                                 break;
                              }

                              EntityCanSummon father = (EntityCanSummon)entityin;
                              int points = Integer.parseInt(entityC[2]);
                              if (father.getTotalParasites() - father.getActualParasites() >= points) {
                                 father.setActualParasites(points);
                                 father.addID(entityout.func_145782_y(), points);
                                 break;
                              }

                              entityout.func_70106_y();
                              ++index;
                              continue;
                           }

                           entityout.func_70106_y();
                           ++index;
                           continue;
                        }

                        entityout.func_70106_y();
                        ++index;
                        continue;
                     }
                  }
               }

               ++index;
            }

            if (!(entityout instanceof EntityPStationaryArchitect)) {
               entityin.field_70170_p.func_72838_d(entityout);
               if (target != null) {
                  entityout.func_70624_b(target);
               }

               flag = false;
               return true;
            }

            if (!SRPConfigSystems.rsSky || entityout.field_70170_p.func_175678_i(new BlockPos(entityout.field_70165_t, entityout.field_70163_u + (double)entityout.func_70047_e(), entityout.field_70161_v))) {
               switch (((EntityPStationaryArchitect)entityout).getParasiteIDRegister()) {
                  case 16:
                     EntityVenkrol vOut = (EntityVenkrol)entityout;
                     entityin.field_70170_p.func_72838_d(vOut);
                     if (target != null) {
                        vOut.func_70624_b(target);
                     }

                     entityin.field_70170_p.func_72960_a(vOut, (byte)50);
                     break;
                  case 17:
                  default:
                     entityin.field_70170_p.func_72838_d(entityout);
                     if (target != null) {
                        entityout.func_70624_b(target);
                     }
                     break;
                  case 18:
                     EntityVenkrolSII vOutii = (EntityVenkrolSII)entityout;
                     entityin.field_70170_p.func_72838_d(vOutii);
                     if (target != null) {
                        vOutii.func_70624_b(target);
                     }

                     entityin.field_70170_p.func_72960_a(vOutii, (byte)50);
                     break;
                  case 19:
                     EntityVenkrolSIII vOutiii = (EntityVenkrolSIII)entityout;
                     entityin.field_70170_p.func_72838_d(vOutiii);
                     if (target != null) {
                        vOutiii.func_70624_b(target);
                     }

                     entityin.field_70170_p.func_72960_a(vOutiii, (byte)50);
               }

               return true;
            }

            entityout.func_70106_y();
            ++index;
         }
      } else {
         return false;
      }
   }

   public static boolean SummonM(EntityParasiteBase entityin, String[] out, int range, double tx, double ty, double tz, @Nullable EntityLivingBase target, boolean pod) {
      if (!entityin.field_70170_p.field_72995_K) {
         Random rand = new Random();
         double randomx = (double)rand.nextInt(range);
         double randomz = (double)rand.nextInt(range);
         if (rand.nextBoolean()) {
            randomx *= (double)-1.0F;
         }

         if (rand.nextBoolean()) {
            randomz *= (double)-1.0F;
         }

         int index = rand.nextInt(out.length);
         int limit = 0;
         boolean flag = true;

         EntityLiving entityout;
         while(true) {
            if (!flag) {
               return false;
            }

            if (index >= out.length) {
               index = 0;
               ++limit;
            }

            if (limit == 2) {
               return false;
            }

            if (out[index] != null) {
               String[] entityC = out[index].split(";");
               double chance = Double.parseDouble(entityC[1]);
               if (rand.nextDouble() <= chance) {
                  if (entityin.field_70170_p.func_180495_p(new BlockPos(tx + randomx, ty, tz + randomz)).func_177230_c() == Blocks.field_150350_a && entityin.field_70170_p.func_180495_p(new BlockPos(tx + randomx, ty - (double)1.0F, tz + randomz)).func_177230_c() != Blocks.field_150350_a || pod) {
                     if (pod) {
                        EntityDropPod entityout2 = new EntityDropPod(entityin.field_70170_p);
                        entityout2.func_70012_b(tx + randomx, ty, tz + randomz, entityin.field_70177_z, entityin.field_70125_A);
                        entityout2.setOwner(entityin.getParasiteType());
                        entityin.field_70170_p.func_72838_d(entityout2);
                        flag = false;
                        return true;
                     }

                     entityout = (EntityLiving)EntityList.func_188429_b(new ResourceLocation(entityC[0]), entityin.field_70170_p);
                     if (entityout == null) {
                        return false;
                     }

                     entityout.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a((double)16.0F);
                     entityout.func_70012_b(tx + randomx, ty, tz + randomz, entityin.field_70177_z, entityin.field_70125_A);
                     entityout.func_180482_a(entityin.field_70170_p.func_175649_E(new BlockPos(entityout)), (IEntityLivingData)null);
                     if (!(entityin instanceof EntityCanSummon)) {
                        break;
                     }

                     EntityCanSummon father = (EntityCanSummon)entityin;
                     int points = Integer.parseInt(entityC[2]);
                     if (father.getTotalParasites() - father.getActualParasites() >= points) {
                        father.setActualParasites(points);
                        father.addID(entityout.func_145782_y(), points);
                        break;
                     }

                     ++index;
                     continue;
                  }

                  randomx = (double)rand.nextInt(range);
                  randomz = (double)rand.nextInt(range);
                  if (rand.nextBoolean()) {
                     randomx *= (double)-1.0F;
                  }

                  if (rand.nextBoolean()) {
                     randomz *= (double)-1.0F;
                  }
               }
            }

            ++index;
         }

         if (entityin.getParasiteIDRegister() == 41) {
            if (entityout instanceof EntityPBeckon) {
               EntityPBeckon out2 = (EntityPBeckon)entityout;
               out2.setCanGrowTo(false);
               out2.setLifeB(300);
               out2.field_70170_p.func_72960_a(out2, (byte)50);
            }
         } else if (entityout instanceof EntityVenkrol) {
            Block looking = entityin.field_70170_p.func_180495_p(entityout.func_180425_c().func_177977_b()).func_177230_c();
            if (looking == SRPBlocks.InfestedStain) {
               return false;
            }

            entityout.field_70170_p.func_72960_a(entityout, (byte)50);
         }

         entityin.field_70170_p.func_72838_d(entityout);
         if (target != null) {
            entityout.func_70624_b(target);
         }

         flag = false;
         if (entityout instanceof EntityParasiteBase) {
            EntityParasiteBase eOut = (EntityParasiteBase)entityout;
            eOut.setParasiteToFollow(entityin);
         }

         return true;
      } else {
         return false;
      }
   }

   public static void spawnMeteor(BlockPos pos, int rad, int minRad, World world) {
      if (SRPConfigWorld.meteorActive) {
         if (world != null && !world.field_72995_K) {
            spawnMeteor(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), rad, minRad, world);
         }
      }
   }

   public static void spawnMeteor(int oX, int oY, int oZ, int rad, int minRad, World world) {
      if (rad > SRPConfigWorld.meteorRadius) {
         rad = SRPConfigWorld.meteorRadius;
      }

      if (minRad < SRPConfigWorld.meteorMinRadius) {
         minRad = SRPConfigWorld.meteorMinRadius;
      }

      if (rad < minRad) {
         rad = minRad + 1;
      }

      int origenX = world.field_73012_v.nextInt(rad - minRad + 1) + minRad;
      if (world.field_73012_v.nextBoolean()) {
         origenX *= -1;
      }

      int origenY = world.func_72940_L();
      int origenZ = world.field_73012_v.nextInt(rad - minRad + 1) + minRad;
      if (world.field_73012_v.nextBoolean()) {
         origenZ *= -1;
      }

      int targetX = world.field_73012_v.nextInt(rad - minRad + 1) + minRad;
      if (world.field_73012_v.nextBoolean()) {
         targetX *= -1;
      }

      int targetZ = world.field_73012_v.nextInt(rad - minRad + 1) + minRad;
      if (world.field_73012_v.nextBoolean()) {
         targetZ *= -1;
      }

      spawnMeteor(oX + origenX, origenY, oZ + origenZ, oX + targetX, oY, oZ + targetZ, world);
   }

   public static void spawnMeteor(int oX, int oY, int oZ, int tX, int tY, int tZ, World world) {
      double tarX = (double)tX;
      double tarY = (double)tY;
      double tarZ = (double)tZ;
      double dx = tarX - (double)oX;
      double dy = tarY - (double)oY;
      double dz = tarZ - (double)oZ;
      double len = Math.sqrt(dx * dx + dy * dy + dz * dz);
      dx /= len;
      dy /= len;
      dz /= len;
      double speed = (double)10.5F;
      double motionX = dx * speed;
      double motionY = dy * speed;
      double motionZ = dz * speed;
      EntityMeteor meteor = new EntityMeteor(world, (double)oX, (double)oY, (double)oZ, motionX, motionY, motionZ);
      world.func_72838_d(meteor);

      for(EntityPlayer mob : world.field_73010_i) {
         SRPNetwork.CHANNEL.sendTo(new MsgQlipShake(0, 0, true, false, 0.0F), (EntityPlayerMP)mob);
      }

   }
}
