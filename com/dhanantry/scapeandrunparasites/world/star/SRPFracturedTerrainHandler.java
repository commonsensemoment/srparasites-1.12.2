package com.dhanantry.scapeandrunparasites.world.star;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.event.terraingen.PopulateChunkEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class SRPFracturedTerrainHandler {
   private static final int PLATE_SIZE = 96;
   private static final int PLATE_JITTER = 28;
   private static final double CRACK_WIDTH = (double)2.25F;
   private static final double COLLISION_WIDTH = (double)4.75F;
   private static final int MIN_RAVINE_DEPTH = 20;
   private static final int MAX_RAVINE_DEPTH = 52;
   private static final int MIN_COLLISION_RISE = 7;
   private static final int MAX_COLLISION_RISE = 19;
   private static final int MIN_PLATE_OFFSET = -12;
   private static final int MAX_PLATE_OFFSET = 16;

   @SubscribeEvent(
      priority = EventPriority.HIGHEST
   )
   public void onPopulatePre(PopulateChunkEvent.Pre event) {
      World world = event.getWorld();
      if (world != null && !world.field_72995_K && world.field_73011_w != null && world.field_73011_w.getDimension() == 0) {
         SRPStarWorldData data = SRPStarWorldData.get(world);
         if (data != null && data.getStarType() == 1 && data.isFracturedTerrainEnabled()) {
            this.fractureChunk(world, event.getChunkX(), event.getChunkZ());
         }
      }
   }

   private void fractureChunk(World world, int chunkX, int chunkZ) {
      Chunk chunk = world.func_72964_e(chunkX, chunkZ);
      long seed = world.func_72905_C();

      for(int localX = 0; localX < 16; ++localX) {
         for(int localZ = 0; localZ < 16; ++localZ) {
            int worldX = (chunkX << 4) + localX;
            int worldZ = (chunkZ << 4) + localZ;
            PlateSample sample = this.samplePlate(seed, worldX, worldZ);
            int topY = this.findSurfaceY(chunk, localX, localZ);
            if (topY > 4) {
               IBlockState originalSurface = chunk.func_186032_a(localX, topY, localZ);
               int plateOffset = this.getPlateOffset(sample.primaryHash);
               int roughness = this.getSurfaceRoughness(seed, worldX, worldZ);
               int targetY = this.clamp(topY + plateOffset + roughness, 4, 238);
               boolean onBoundary = sample.boundaryGap <= (double)4.75F;
               if (!onBoundary) {
                  this.reshapePlateSurface(chunk, worldX, worldZ, topY, targetY, originalSurface);
               } else {
                  long boundaryHash = this.mix64(sample.primaryHash ^ Long.rotateLeft(sample.secondaryHash, 21) ^ 9172280023384029625L);
                  boolean collisionRidge = this.value(boundaryHash, 100) < 36;
                  if (collisionRidge) {
                     int rise = 7 + this.value(boundaryHash >>> 11, 13);
                     double closeness = (double)1.0F - Math.min((double)1.0F, sample.boundaryGap / (double)4.75F);
                     int collisionY = this.clamp(targetY + (int)Math.round((double)rise * closeness), 4, 244);
                     this.reshapePlateSurface(chunk, worldX, worldZ, topY, collisionY, originalSurface);
                     this.addCollisionTeeth(chunk, seed, worldX, worldZ, localX, localZ, collisionY, boundaryHash);
                  } else {
                     this.reshapePlateSurface(chunk, worldX, worldZ, topY, targetY, originalSurface);
                     this.carvePlateCrack(chunk, seed, worldX, worldZ, localX, localZ, targetY, sample, boundaryHash);
                  }
               }
            }
         }
      }

      chunk.func_76603_b();
      chunk.func_177427_f(true);
   }

   private PlateSample samplePlate(long seed, int worldX, int worldZ) {
      int cellX = Math.floorDiv(worldX, 96);
      int cellZ = Math.floorDiv(worldZ, 96);
      double nearest = Double.MAX_VALUE;
      double second = Double.MAX_VALUE;
      long primaryHash = 0L;
      long secondaryHash = 0L;

      for(int gx = cellX - 1; gx <= cellX + 1; ++gx) {
         for(int gz = cellZ - 1; gz <= cellZ + 1; ++gz) {
            long plateHash = this.hashCell(seed, gx, gz);
            int jitterX = this.value(plateHash, 57) - 28;
            int jitterZ = this.value(plateHash >>> 17, 57) - 28;
            double centerX = (double)gx * (double)96.0F + (double)48.0F + (double)jitterX;
            double centerZ = (double)gz * (double)96.0F + (double)48.0F + (double)jitterZ;
            double dx = (double)worldX - centerX;
            double dz = (double)worldZ - centerZ;
            double distance = dx * dx + dz * dz;
            if (distance < nearest) {
               second = nearest;
               secondaryHash = primaryHash;
               nearest = distance;
               primaryHash = plateHash;
            } else if (distance < second) {
               second = distance;
               secondaryHash = plateHash;
            }
         }
      }

      double nearestDistance = Math.sqrt(nearest);
      double secondDistance = Math.sqrt(second);
      return new PlateSample(primaryHash, secondaryHash, Math.max((double)0.0F, secondDistance - nearestDistance));
   }

   private int getPlateOffset(long plateHash) {
      int offset = -12 + this.value(plateHash >>> 7, 29);
      if (this.value(plateHash >>> 31, 100) < 16) {
         int extra = 6 + this.value(plateHash >>> 39, 9);
         offset += (plateHash & 1L) == 0L ? extra : -extra;
      }

      return this.clamp(offset, -20, 24);
   }

   private int getSurfaceRoughness(long seed, int worldX, int worldZ) {
      double broad = this.coherentNoise(seed, worldX, worldZ, 32, -3335678366873096957L);
      double detail = this.coherentNoise(seed, worldX, worldZ, 14, -7723592293110705685L);
      return (int)Math.round(broad * (double)1.25F + detail * 0.45);
   }

   private void reshapePlateSurface(Chunk chunk, int worldX, int worldZ, int originalTopY, int targetY, IBlockState originalSurface) {
      if (this.isTerrainSurface(originalSurface)) {
         if (targetY != originalTopY) {
            SurfaceProfile profile = this.getProfile(originalSurface);
            if (targetY > originalTopY) {
               for(int y = originalTopY + 1; y <= targetY; ++y) {
                  IBlockState state;
                  if (y == targetY) {
                     state = profile.surface;
                  } else if (y >= targetY - 3) {
                     state = profile.filler;
                  } else {
                     state = profile.core;
                  }

                  this.setBlock(chunk, worldX, y, worldZ, state);
               }
            } else {
               for(int y = originalTopY; y > targetY; --y) {
                  IBlockState existing = this.getBlock(chunk, worldX, y, worldZ);
                  if (!this.canCarveTerrain(existing)) {
                     break;
                  }

                  this.setBlock(chunk, worldX, y, worldZ, Blocks.field_150350_a.func_176223_P());
               }

               IBlockState target = this.getBlock(chunk, worldX, targetY, worldZ);
               if (this.canReplaceTerrainTop(target)) {
                  this.setBlock(chunk, worldX, targetY, worldZ, profile.surface);

                  for(int depth = 1; depth <= 3 && targetY - depth > 1; ++depth) {
                     IBlockState below = this.getBlock(chunk, worldX, targetY - depth, worldZ);
                     if (!this.canReplaceTerrainTop(below)) {
                        break;
                     }

                     this.setBlock(chunk, worldX, targetY - depth, worldZ, profile.filler);
                  }
               }
            }

         }
      }
   }

   private void carvePlateCrack(Chunk chunk, long seed, int worldX, int worldZ, int localX, int localZ, int surfaceY, PlateSample sample, long boundaryHash) {
      double width = (double)2.25F + (double)this.value(boundaryHash >>> 8, 100) / (double)100.0F * (double)1.75F;
      if (!(sample.boundaryGap > width)) {
         double edgeWarp = this.coherentNoise(seed, worldX, worldZ, 13, -7723592293110705685L) * 1.15;
         if (!(sample.boundaryGap + edgeWarp > width)) {
            int depth = 20 + this.value(boundaryHash >>> 19, 33);
            int bottomY = Math.max(4, surfaceY - depth);

            for(int y = surfaceY; y >= bottomY; --y) {
               IBlockState state = chunk.func_186032_a(localX, y, localZ);
               if (!this.canCarveTerrain(state)) {
                  if (state.func_185904_a().func_76224_d()) {
                     break;
                  }
               } else {
                  this.setBlock(chunk, worldX, y, worldZ, Blocks.field_150350_a.func_176223_P());
               }
            }

            if (this.value(boundaryHash >>> 43, 100) < 38) {
               this.addCrackShelf(chunk, worldX, worldZ, surfaceY, bottomY, boundaryHash);
            }

         }
      }
   }

   private void addCrackShelf(Chunk chunk, int worldX, int worldZ, int surfaceY, int bottomY, long hash) {
      int shelfY = bottomY + Math.max(3, (surfaceY - bottomY) / 2);
      if (shelfY < surfaceY - 2) {
         IBlockState state = this.getBlock(chunk, worldX, shelfY, worldZ);
         if (state.func_177230_c() == Blocks.field_150350_a) {
            this.setBlock(chunk, worldX, shelfY, worldZ, this.value(hash >>> 51, 2) == 0 ? Blocks.field_150348_b.func_176223_P() : Blocks.field_150351_n.func_176223_P());
         }

      }
   }

   private void addCollisionTeeth(Chunk chunk, long seed, int worldX, int worldZ, int localX, int localZ, int surfaceY, long boundaryHash) {
      double ridgeNoise = this.coherentNoise(seed, worldX, worldZ, 11, boundaryHash ^ -2643881736870682267L);
      if (!(ridgeNoise < 0.28)) {
         int extra = 2 + (int)Math.round(Math.min((double)1.0F, (ridgeNoise - 0.28) / 0.72) * (double)6.0F);

         for(int i = 1; i <= extra && surfaceY + i < 250; ++i) {
            this.setBlock(chunk, worldX, surfaceY + i, worldZ, Blocks.field_150348_b.func_176223_P());
         }

      }
   }

   private int findSurfaceY(Chunk chunk, int localX, int localZ) {
      int height = Math.min(255, Math.max(1, chunk.func_76611_b(localX, localZ) - 1));

      for(int y = height; y > 1; --y) {
         IBlockState state = chunk.func_186032_a(localX, y, localZ);
         if (state.func_177230_c() != Blocks.field_150350_a && state.func_177230_c() != Blocks.field_150431_aC) {
            return y;
         }
      }

      return 1;
   }

   private SurfaceProfile getProfile(IBlockState surface) {
      Block block = surface.func_177230_c();
      if (block == Blocks.field_150349_c) {
         return new SurfaceProfile(Blocks.field_150349_c.func_176223_P(), Blocks.field_150346_d.func_176223_P(), Blocks.field_150348_b.func_176223_P());
      } else if (block == Blocks.field_150346_d) {
         return new SurfaceProfile(surface, Blocks.field_150346_d.func_176223_P(), Blocks.field_150348_b.func_176223_P());
      } else if (block == Blocks.field_150354_m) {
         return new SurfaceProfile(surface, surface, Blocks.field_150322_A.func_176223_P());
      } else if (block == Blocks.field_150351_n) {
         return new SurfaceProfile(surface, surface, Blocks.field_150348_b.func_176223_P());
      } else if (block != Blocks.field_150432_aD && block != Blocks.field_150403_cj) {
         return block == Blocks.field_150433_aE ? new SurfaceProfile(surface, Blocks.field_150433_aE.func_176223_P(), Blocks.field_150348_b.func_176223_P()) : new SurfaceProfile(surface, Blocks.field_150348_b.func_176223_P(), Blocks.field_150348_b.func_176223_P());
      } else {
         return new SurfaceProfile(surface, Blocks.field_150403_cj.func_176223_P(), Blocks.field_150348_b.func_176223_P());
      }
   }

   private boolean isTerrainSurface(IBlockState state) {
      Block block = state.func_177230_c();
      if (block != Blocks.field_150357_h && !state.func_185904_a().func_76224_d()) {
         Material material = state.func_185904_a();
         return material == Material.field_151576_e || material == Material.field_151578_c || material == Material.field_151577_b || material == Material.field_151595_p || material == Material.field_151597_y || material == Material.field_151596_z || material == Material.field_151588_w || material == Material.field_151598_x;
      } else {
         return false;
      }
   }

   private boolean canCarveTerrain(IBlockState state) {
      Block block = state.func_177230_c();
      if (block != Blocks.field_150357_h && !state.func_185904_a().func_76224_d() && !block.hasTileEntity(state)) {
         Material material = state.func_185904_a();
         return material == Material.field_151576_e || material == Material.field_151578_c || material == Material.field_151577_b || material == Material.field_151595_p || material == Material.field_151597_y || material == Material.field_151596_z || material == Material.field_151588_w || material == Material.field_151598_x;
      } else {
         return false;
      }
   }

   private boolean canReplaceTerrainTop(IBlockState state) {
      if (state.func_177230_c().hasTileEntity(state)) {
         return false;
      } else {
         return this.canCarveTerrain(state) || state.func_177230_c() == Blocks.field_150350_a;
      }
   }

   private IBlockState getBlock(Chunk chunk, int worldX, int y, int worldZ) {
      return chunk.func_186032_a(worldX & 15, y, worldZ & 15);
   }

   private void setBlock(Chunk chunk, int worldX, int y, int worldZ, IBlockState state) {
      chunk.func_177436_a(new BlockPos(worldX, y, worldZ), state);
   }

   private double coherentNoise(long seed, int worldX, int worldZ, int scale, long salt) {
      int cellX = Math.floorDiv(worldX, scale);
      int cellZ = Math.floorDiv(worldZ, scale);
      int localX = Math.floorMod(worldX, scale);
      int localZ = Math.floorMod(worldZ, scale);
      double tx = (double)localX / (double)scale;
      double tz = (double)localZ / (double)scale;
      tx = this.smoothStep(tx);
      tz = this.smoothStep(tz);
      double v00 = this.latticeNoise(seed, cellX, cellZ, salt);
      double v10 = this.latticeNoise(seed, cellX + 1, cellZ, salt);
      double v01 = this.latticeNoise(seed, cellX, cellZ + 1, salt);
      double v11 = this.latticeNoise(seed, cellX + 1, cellZ + 1, salt);
      double top = this.lerp(v00, v10, tx);
      double bottom = this.lerp(v01, v11, tx);
      return this.lerp(top, bottom, tz);
   }

   private double latticeNoise(long seed, int cellX, int cellZ, long salt) {
      long hash = this.mix64(seed ^ salt ^ (long)cellX * 341873128712L ^ (long)cellZ * 132897987541L);
      long positive = hash & Long.MAX_VALUE;
      double unit = (double)(positive % 1000000L) / (double)999999.0F;
      return unit * (double)2.0F - (double)1.0F;
   }

   private double smoothStep(double value) {
      return value * value * ((double)3.0F - (double)2.0F * value);
   }

   private double lerp(double a, double b, double t) {
      return a + (b - a) * t;
   }

   private long hashCell(long seed, int cellX, int cellZ) {
      return this.mix64(seed ^ (long)cellX * 341873128712L ^ (long)cellZ * 132897987541L ^ -7046029254386353131L);
   }

   private long hashPosition(long seed, int x, int z, long salt) {
      return this.mix64(seed ^ salt ^ (long)x * 341873128712L ^ (long)z * 132897987541L);
   }

   private long mix64(long value) {
      value ^= value >>> 30;
      value *= -4658895280553007687L;
      value ^= value >>> 27;
      value *= -7723592293110705685L;
      value ^= value >>> 31;
      return value;
   }

   private int value(long hash, int bound) {
      if (bound <= 1) {
         return 0;
      } else {
         int mixed = (int)(hash ^ hash >>> 32);
         return Math.floorMod(mixed, bound);
      }
   }

   private int clamp(int value, int min, int max) {
      return Math.max(min, Math.min(max, value));
   }

   private static class PlateSample {
      private final long primaryHash;
      private final long secondaryHash;
      private final double boundaryGap;

      private PlateSample(long primaryHash, long secondaryHash, double boundaryGap) {
         this.primaryHash = primaryHash;
         this.secondaryHash = secondaryHash;
         this.boundaryGap = boundaryGap;
      }
   }

   private static class SurfaceProfile {
      private final IBlockState surface;
      private final IBlockState filler;
      private final IBlockState core;

      private SurfaceProfile(IBlockState surface, IBlockState filler, IBlockState core) {
         this.surface = surface;
         this.filler = filler;
         this.core = core;
      }
   }
}
