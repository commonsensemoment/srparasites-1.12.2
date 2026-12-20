package com.dhanantry.scapeandrunparasites.world.star;

import com.dhanantry.scapeandrunparasites.init.SRPBlocks;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class SRPColdVillageWallGenerator {
   private SRPColdVillageWallGenerator() {
   }

   public static void generate(World world, Random rand, BlockPos center, int buildingCount) {
      generate(world, rand, center, buildingCount, Collections.emptyList());
   }

   public static void generate(World world, Random rand, BlockPos center, int buildingCount, List<WallExclusion> exclusions) {
      if (world != null && !world.field_72995_K && center != null) {
         if (exclusions == null) {
            exclusions = Collections.emptyList();
         }

         Bounds villageBounds = computeVillageBounds(center, exclusions, buildingCount);
         int centerX = (villageBounds.minX + villageBounds.maxX) / 2;
         int centerZ = (villageBounds.minZ + villageBounds.maxZ) / 2;
         int halfX = clamp((villageBounds.maxX - villageBounds.minX) / 2 + 10 + rand.nextInt(4), 22, 54);
         int halfZ = clamp((villageBounds.maxZ - villageBounds.minZ) / 2 + 10 + rand.nextInt(4), 22, 52);
         int baseHeight = buildingCount >= 6 ? 3 : 2;
         int wallThickness = buildingCount >= 8 ? 2 : 1;
         int sampleCount = 176;
         double squareness = 2.45 + rand.nextDouble() * 0.55;
         double wobblePhaseA = rand.nextDouble() * Math.PI * (double)2.0F;
         double wobblePhaseB = rand.nextDouble() * Math.PI * (double)2.0F;
         double heightPhaseA = rand.nextDouble() * Math.PI * (double)2.0F;
         Gate[] gates = createGates(rand, pickEntranceCount(rand), sampleCount);
         BlockPos layoutCenter = new BlockPos(centerX, center.func_177956_o(), centerZ);
         BlockPos firstPlaced = null;
         BlockPos previousPlaced = null;

         for(int i = 0; i < sampleCount; ++i) {
            double t = (Math.PI * 2D) * (double)i / (double)sampleCount;
            double cos = Math.cos(t);
            double sin = Math.sin(t);
            double shapeX = copySign(Math.pow(Math.abs(cos), (double)2.0F / squareness), cos);
            double shapeZ = copySign(Math.pow(Math.abs(sin), (double)2.0F / squareness), sin);
            double radialScale = (double)1.0F + Math.sin(t * (double)2.0F + wobblePhaseA) * 0.045 + Math.sin(t * (double)5.0F + wobblePhaseB) * 0.018;
            int x = centerX + (int)Math.round(shapeX * (double)halfX * radialScale);
            int z = centerZ + (int)Math.round(shapeZ * (double)halfZ * radialScale);
            BlockPos rawPoint = new BlockPos(x, 0, z);
            if (isGate(gates, i, sampleCount)) {
               if (i % 3 == 0) {
                  placeGateShoulders(world, rand, rawPoint, layoutCenter, baseHeight, wallThickness, exclusions);
               }

               previousPlaced = null;
            } else {
               int localHeight = computeSmoothWallHeight(baseHeight, t, heightPhaseA);
               BlockPos placed = placeWallColumn(world, rawPoint, localHeight, wallThickness, exclusions);
               if (placed == null) {
                  previousPlaced = null;
               } else {
                  if (firstPlaced == null) {
                     firstPlaced = placed;
                  }

                  if (previousPlaced != null) {
                     drawWallLine(world, previousPlaced, placed, localHeight, wallThickness, exclusions);
                  }

                  previousPlaced = placed;
               }
            }
         }

         if (previousPlaced != null && firstPlaced != null) {
            drawWallLine(world, previousPlaced, firstPlaced, baseHeight, wallThickness, exclusions);
         }

      }
   }

   private static Bounds computeVillageBounds(BlockPos center, List<WallExclusion> exclusions, int buildingCount) {
      if (exclusions != null && !exclusions.isEmpty()) {
         int minX = Integer.MAX_VALUE;
         int maxX = Integer.MIN_VALUE;
         int minZ = Integer.MAX_VALUE;
         int maxZ = Integer.MIN_VALUE;

         for(WallExclusion exclusion : exclusions) {
            if (exclusion != null) {
               minX = Math.min(minX, exclusion.minX);
               maxX = Math.max(maxX, exclusion.maxX);
               minZ = Math.min(minZ, exclusion.minZ);
               maxZ = Math.max(maxZ, exclusion.maxZ);
            }
         }

         if (minX == Integer.MAX_VALUE) {
            int size = 20 + buildingCount * 3;
            return new Bounds(center.func_177958_n() - size, center.func_177958_n() + size, center.func_177952_p() - size, center.func_177952_p() + size);
         } else {
            return new Bounds(minX, maxX, minZ, maxZ);
         }
      } else {
         int size = 20 + buildingCount * 3;
         return new Bounds(center.func_177958_n() - size, center.func_177958_n() + size, center.func_177952_p() - size, center.func_177952_p() + size);
      }
   }

   private static int pickEntranceCount(Random rand) {
      int roll = rand.nextInt(10);
      if (roll == 0) {
         return 1;
      } else {
         return roll >= 8 ? 3 : 2;
      }
   }

   private static Gate[] createGates(Random rand, int entranceCount, int sampleCount) {
      Gate[] gates = new Gate[entranceCount];
      boolean[] usedQuadrants = new boolean[4];
      int quadrantSize = sampleCount / 4;

      for(int i = 0; i < entranceCount; ++i) {
         int quadrant = rand.nextInt(4);

         for(int tries = 0; tries < 8 && usedQuadrants[quadrant]; ++tries) {
            quadrant = rand.nextInt(4);
         }

         usedQuadrants[quadrant] = true;

         int centerIndex;
         for(centerIndex = quadrant * quadrantSize + quadrantSize / 2 + rand.nextInt(11) - 5; centerIndex < 0; centerIndex += sampleCount) {
         }

         while(centerIndex >= sampleCount) {
            centerIndex -= sampleCount;
         }

         gates[i] = new Gate(centerIndex, 5 + rand.nextInt(2));
      }

      return gates;
   }

   private static boolean isGate(Gate[] gates, int index, int sampleCount) {
      for(Gate gate : gates) {
         if (gate != null && gate.contains(index, sampleCount)) {
            return true;
         }
      }

      return false;
   }

   private static int computeSmoothWallHeight(int baseHeight, double t, double phaseA) {
      double wave = Math.sin(t * (double)3.0F + phaseA) * 0.35;
      return clamp((int)Math.round((double)baseHeight + wave), 2, 3);
   }

   private static void drawWallLine(World world, BlockPos a, BlockPos b, int wallHeight, int wallThickness, List<WallExclusion> exclusions) {
      int dx = b.func_177958_n() - a.func_177958_n();
      int dz = b.func_177952_p() - a.func_177952_p();
      int steps = Math.max(Math.abs(dx), Math.abs(dz));
      if (steps > 1 && steps <= 8) {
         for(int i = 1; i < steps; ++i) {
            double lerp = (double)i / (double)steps;
            int x = a.func_177958_n() + (int)Math.round((double)dx * lerp);
            int z = a.func_177952_p() + (int)Math.round((double)dz * lerp);
            placeWallColumn(world, new BlockPos(x, 0, z), wallHeight, wallThickness, exclusions);
         }

      }
   }

   private static void placeGateShoulders(World world, Random rand, BlockPos gatePos, BlockPos layoutCenter, int baseHeight, int wallThickness, List<WallExclusion> exclusions) {
      boolean eastWest = Math.abs(gatePos.func_177958_n() - layoutCenter.func_177958_n()) > Math.abs(gatePos.func_177952_p() - layoutCenter.func_177952_p());
      int shoulderHeight = Math.min(4, baseHeight + 1);
      if (eastWest) {
         placeWallColumn(world, gatePos.func_177982_a(0, 0, -3 - wallThickness), shoulderHeight, wallThickness, exclusions);
         placeWallColumn(world, gatePos.func_177982_a(0, 0, 3 + wallThickness), shoulderHeight, wallThickness, exclusions);
      } else {
         placeWallColumn(world, gatePos.func_177982_a(-3 - wallThickness, 0, 0), shoulderHeight, wallThickness, exclusions);
         placeWallColumn(world, gatePos.func_177982_a(3 + wallThickness, 0, 0), shoulderHeight, wallThickness, exclusions);
      }

   }

   private static BlockPos placeWallColumn(World world, BlockPos columnPos, int wallHeight, int wallThickness, List<WallExclusion> exclusions) {
      BlockPos surface = findTerrainSurface(world, columnPos);
      if (surface != null && surface.func_177956_o() > 1) {
         if (!isExcluded(surface.func_177958_n(), surface.func_177952_p(), exclusions) && !isBadWallArea(world, surface)) {
            int localThickness = clamp(wallThickness, 1, 2);
            boolean placedAny = false;

            for(int ox = -localThickness / 2; ox <= localThickness / 2; ++ox) {
               for(int oz = -localThickness / 2; oz <= localThickness / 2; ++oz) {
                  BlockPos base = findTerrainSurface(world, surface.func_177982_a(ox, 0, oz));
                  if (base != null && !isExcluded(base.func_177958_n(), base.func_177952_p(), exclusions) && !isBadWallArea(world, base)) {
                     placeFoundation(world, base.func_177977_b(), 3 + wallHeight);

                     for(int y = 0; y < wallHeight; ++y) {
                        BlockPos p = base.func_177981_b(y);
                        if (canReplaceWallBlock(world, p)) {
                           IBlockState state = y == wallHeight - 1 ? SRPBlocks.ParasiteRubble.func_176203_a(9) : SRPBlocks.ParasiteRubble.func_176203_a(13);
                           world.func_180501_a(p, state, 2);
                           placedAny = true;
                        }
                     }
                  }
               }
            }

            return placedAny ? surface : null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static boolean isExcluded(int x, int z, List<WallExclusion> exclusions) {
      for(WallExclusion exclusion : exclusions) {
         if (exclusion != null && exclusion.contains(x, z)) {
            return true;
         }
      }

      return false;
   }

   private static BlockPos findTerrainSurface(World world, BlockPos pos) {
      BlockPos p = world.func_175645_m(new BlockPos(pos.func_177958_n(), 0, pos.func_177952_p())).func_177977_b();

      while(p.func_177956_o() > 1) {
         IBlockState state = world.func_180495_p(p);
         if (!isSurfaceJunk(state)) {
            if (state.func_177230_c().isAir(state, world, p)) {
               p = p.func_177977_b();
               continue;
            }

            if (state.isSideSolid(world, p, EnumFacing.UP)) {
               return p.func_177984_a();
            }
         }

         p = p.func_177977_b();
      }

      return null;
   }

   private static boolean isBadWallArea(World world, BlockPos surface) {
      if (surface != null && !isBadWallSurface(world, surface.func_177977_b())) {
         int baseY = surface.func_177956_o();
         int bad = 0;
         int checked = 0;

         for(int ox = -2; ox <= 2; ox += 2) {
            for(int oz = -2; oz <= 2; oz += 2) {
               BlockPos nearby = findTerrainSurface(world, surface.func_177982_a(ox, 0, oz));
               ++checked;
               if (nearby == null || Math.abs(nearby.func_177956_o() - baseY) > 3 || isBadWallSurface(world, nearby.func_177977_b())) {
                  ++bad;
               }
            }
         }

         return checked > 0 && bad > 0;
      } else {
         return true;
      }
   }

   private static boolean isSurfaceJunk(IBlockState state) {
      Block block = state.func_177230_c();
      Material material = state.func_185904_a();
      return block == Blocks.field_150350_a || block == Blocks.field_150431_aC || block == Blocks.field_150362_t || block == Blocks.field_150361_u || block == Blocks.field_150364_r || block == Blocks.field_150363_s || block == Blocks.field_150329_H || block == Blocks.field_150330_I || block == SRPBlocks.ParasiteRubble || material == Material.field_151585_k || material == Material.field_151582_l || material == Material.field_151584_j || material == Material.field_151597_y;
   }

   private static void placeFoundation(World world, BlockPos start, int maxDepth) {
      IBlockState support = SRPBlocks.ParasiteRubble.func_176203_a(9);
      BlockPos p = start;

      for(int depth = 0; p.func_177956_o() > 1 && depth < maxDepth && shouldFillSupport(world, p); ++depth) {
         world.func_180501_a(p, support, 2);
         p = p.func_177977_b();
      }

   }

   private static boolean isBadWallSurface(World world, BlockPos pos) {
      IBlockState state = world.func_180495_p(pos);
      Block block = state.func_177230_c();
      Material material = state.func_185904_a();
      return block == Blocks.field_150432_aD || block == Blocks.field_150403_cj || block == Blocks.field_185778_de || block == Blocks.field_150355_j || block == Blocks.field_150358_i || material == Material.field_151586_h;
   }

   private static boolean canReplaceWallBlock(World world, BlockPos pos) {
      IBlockState state = world.func_180495_p(pos);
      Block block = state.func_177230_c();
      Material material = state.func_185904_a();
      return block == Blocks.field_150350_a || block == Blocks.field_150431_aC || block == Blocks.field_150329_H || block == Blocks.field_150330_I || block == Blocks.field_150362_t || block == Blocks.field_150361_u || block == Blocks.field_150364_r || block == Blocks.field_150363_s || material == Material.field_151585_k || material == Material.field_151582_l || material == Material.field_151584_j || material == Material.field_151597_y || state.func_177230_c().func_176200_f(world, pos);
   }

   private static boolean shouldFillSupport(World world, BlockPos pos) {
      IBlockState state = world.func_180495_p(pos);
      Block block = state.func_177230_c();
      Material material = state.func_185904_a();
      return block == Blocks.field_150350_a || block == Blocks.field_150431_aC || block == Blocks.field_150362_t || block == Blocks.field_150361_u || block == Blocks.field_150364_r || block == Blocks.field_150363_s || material == Material.field_151585_k || material == Material.field_151582_l || material == Material.field_151584_j || material == Material.field_151597_y;
   }

   private static double copySign(double value, double sign) {
      return sign >= (double)0.0F ? value : -value;
   }

   private static int clamp(int value, int min, int max) {
      return Math.max(min, Math.min(max, value));
   }

   public static final class WallExclusion {
      public final int minX;
      public final int maxX;
      public final int minZ;
      public final int maxZ;

      public WallExclusion(int minX, int maxX, int minZ, int maxZ, int padding) {
         this.minX = Math.min(minX, maxX) - padding;
         this.maxX = Math.max(minX, maxX) + padding;
         this.minZ = Math.min(minZ, maxZ) - padding;
         this.maxZ = Math.max(minZ, maxZ) + padding;
      }

      public boolean contains(int x, int z) {
         return x >= this.minX && x <= this.maxX && z >= this.minZ && z <= this.maxZ;
      }
   }

   private static final class Gate {
      final int centerIndex;
      final int halfWidth;

      Gate(int centerIndex, int halfWidth) {
         this.centerIndex = centerIndex;
         this.halfWidth = halfWidth;
      }

      boolean contains(int index, int sampleCount) {
         int diff = Math.abs(index - this.centerIndex);
         diff = Math.min(diff, sampleCount - diff);
         return diff <= this.halfWidth;
      }
   }

   private static final class Bounds {
      int minX;
      int maxX;
      int minZ;
      int maxZ;

      Bounds(int minX, int maxX, int minZ, int maxZ) {
         this.minX = minX;
         this.maxX = maxX;
         this.minZ = minZ;
         this.maxZ = maxZ;
      }
   }
}
