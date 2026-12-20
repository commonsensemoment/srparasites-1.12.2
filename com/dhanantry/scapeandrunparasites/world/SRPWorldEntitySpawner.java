package com.dhanantry.scapeandrunparasites.world;

import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityParasiteBase;
import com.dhanantry.scapeandrunparasites.init.SRPSpawning;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Set;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntitySpawnPlacementRegistry;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.management.PlayerChunkMapEntry;
import net.minecraft.util.WeightedRandom;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.Event.Result;

public class SRPWorldEntitySpawner {
   private static final Set<ChunkPos> eligibleChunksForSpawning = Sets.newHashSet();

   public static int findChunksForSpawning(WorldServer worldServerIn, boolean spawnHostileMobs, boolean spawnPeacefulMobs, boolean spawnOnSetTickRate) {
      if (!spawnHostileMobs && !spawnPeacefulMobs) {
         return 0;
      } else {
         eligibleChunksForSpawning.clear();
         int i = 0;

         for(EntityPlayer entityplayer : worldServerIn.field_73010_i) {
            if (!entityplayer.func_175149_v()) {
               int j = MathHelper.func_76128_c(entityplayer.field_70165_t / (double)16.0F);
               int k = MathHelper.func_76128_c(entityplayer.field_70161_v / (double)16.0F);
               int l = 8;

               for(int i1 = -8; i1 <= 8; ++i1) {
                  for(int j1 = -8; j1 <= 8; ++j1) {
                     boolean flag = i1 == -8 || i1 == 8 || j1 == -8 || j1 == 8;
                     ChunkPos chunkpos = new ChunkPos(i1 + j, j1 + k);
                     if (!eligibleChunksForSpawning.contains(chunkpos)) {
                        ++i;
                        if (!flag && worldServerIn.func_175723_af().func_177730_a(chunkpos)) {
                           PlayerChunkMapEntry playerchunkmapentry = worldServerIn.func_184164_w().func_187301_b(chunkpos.field_77276_a, chunkpos.field_77275_b);
                           if (playerchunkmapentry != null && playerchunkmapentry.func_187274_e()) {
                              eligibleChunksForSpawning.add(chunkpos);
                           }
                        }
                     }
                  }
               }
            }
         }

         int j4 = 0;
         BlockPos blockpos1 = worldServerIn.func_175694_M();
         ArrayList<ChunkPos> shuffled = Lists.newArrayList(eligibleChunksForSpawning);
         Collections.shuffle(shuffled);
         BlockPos.MutableBlockPos blockpos$mutableblockpos = new BlockPos.MutableBlockPos();

         label113:
         for(ChunkPos chunkpos1 : shuffled) {
            BlockPos blockpos = getRandomChunkPosition(worldServerIn, chunkpos1.field_77276_a, chunkpos1.field_77275_b);
            int k1 = blockpos.func_177958_n();
            int l1 = blockpos.func_177956_o();
            int i2 = blockpos.func_177952_p();
            IBlockState iblockstate = worldServerIn.func_180495_p(blockpos);
            if (!iblockstate.func_185915_l()) {
               int j2 = 0;

               for(int k2 = 0; k2 < 3; ++k2) {
                  int l2 = k1;
                  int i3 = l1;
                  int j3 = i2;
                  int k3 = 6;
                  Biome.SpawnListEntry biome$spawnlistentry = null;
                  IEntityLivingData ientitylivingdata = null;
                  int l3 = MathHelper.func_76143_f(Math.random() * (double)4.0F);

                  for(int i4 = 0; i4 < l3; ++i4) {
                     l2 += worldServerIn.field_73012_v.nextInt(6) - worldServerIn.field_73012_v.nextInt(6);
                     i3 += worldServerIn.field_73012_v.nextInt(1) - worldServerIn.field_73012_v.nextInt(1);
                     j3 += worldServerIn.field_73012_v.nextInt(6) - worldServerIn.field_73012_v.nextInt(6);
                     blockpos$mutableblockpos.func_181079_c(l2, i3, j3);
                     float f = (float)l2 + 0.5F;
                     float f1 = (float)j3 + 0.5F;
                     if (!worldServerIn.func_175636_b((double)f, (double)i3, (double)f1, (double)24.0F) && blockpos1.func_177954_c((double)f, (double)i3, (double)f1) >= (double)576.0F) {
                        if (biome$spawnlistentry == null) {
                           biome$spawnlistentry = getSpawnListEntryForTypeAt(worldServerIn, blockpos$mutableblockpos);
                           if (biome$spawnlistentry == null) {
                              break;
                           }
                        }

                        if (canCreatureTypeSpawnAtLocation(EntitySpawnPlacementRegistry.func_180109_a(biome$spawnlistentry.field_76300_b), worldServerIn, blockpos$mutableblockpos)) {
                           EntityParasiteBase entityliving;
                           try {
                              entityliving = (EntityParasiteBase)biome$spawnlistentry.newInstance(worldServerIn);
                              entityliving.canSpawnSpawn = true;
                           } catch (Exception var30) {
                              return j4;
                           }

                           entityliving.func_70012_b((double)f, (double)i3, (double)f1, worldServerIn.field_73012_v.nextFloat() * 360.0F, 0.0F);
                           Event.Result canSpawn = ForgeEventFactory.canEntitySpawn(entityliving, worldServerIn, f, (float)i3, f1, false);
                           if (canSpawn == Result.ALLOW || canSpawn == Result.DEFAULT && entityliving.func_70601_bi() && entityliving.func_70058_J()) {
                              if (!ForgeEventFactory.doSpecialSpawn(entityliving, worldServerIn, f, (float)i3, f1)) {
                                 ientitylivingdata = entityliving.func_180482_a(worldServerIn.func_175649_E(new BlockPos(entityliving)), ientitylivingdata);
                              }

                              if (entityliving.func_70058_J()) {
                                 ++j2;
                                 worldServerIn.func_72838_d(entityliving);
                              } else {
                                 entityliving.func_70106_y();
                              }

                              if (j2 >= ForgeEventFactory.getMaxSpawnPackSize(entityliving)) {
                                 continue label113;
                              }
                           }

                           j4 += j2;
                        }
                     }
                  }
               }
            }
         }

         return j4;
      }
   }

   private static BlockPos getRandomChunkPosition(World worldIn, int x, int z) {
      Chunk chunk = worldIn.func_72964_e(x, z);
      int i = x * 16 + worldIn.field_73012_v.nextInt(16);
      int j = z * 16 + worldIn.field_73012_v.nextInt(16);
      int k = MathHelper.func_154354_b(chunk.func_177433_f(new BlockPos(i, 0, j)) + 1, 16);
      int l = worldIn.field_73012_v.nextInt(Math.max(1, k > 0 ? k : chunk.func_76625_h() + 16 - 1));
      return new BlockPos(i, l, j);
   }

   @Nullable
   public static Biome.SpawnListEntry getSpawnListEntryForTypeAt(WorldServer worldServerIn, BlockPos pos) {
      List<Biome.SpawnListEntry> list = SRPSpawning.getSpawns(SRPSaveData.get(worldServerIn).getEvolutionPhase(worldServerIn.field_73011_w.getDimension()));
      return list != null && !list.isEmpty() ? (Biome.SpawnListEntry)WeightedRandom.func_76271_a(new Random(), list) : null;
   }

   public static boolean canCreatureTypeSpawnAtLocation(EntityLiving.SpawnPlacementType spawnPlacementTypeIn, World worldIn, BlockPos pos) {
      return !worldIn.func_175723_af().func_177746_a(pos) ? false : spawnPlacementTypeIn.canSpawnAt(worldIn, pos);
   }
}
