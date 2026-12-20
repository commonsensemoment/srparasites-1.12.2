package com.dhanantry.scapeandrunparasites.world.star;

import com.dhanantry.scapeandrunparasites.init.SRPBlocks;
import com.dhanantry.scapeandrunparasites.world.gen.feature.WorldGenDeadheadTreeStructure;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.BlockTallGrass;
import net.minecraft.block.BlockDoublePlant.EnumBlockHalf;
import net.minecraft.block.BlockTallGrass.EnumType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.event.terraingen.DecorateBiomeEvent;
import net.minecraftforge.event.terraingen.DecorateBiomeEvent.Decorate.EventType;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.eventhandler.Event.Result;

public class SRPColdStarTreeHandler {
   private static final float NORMAL_TREE_DENSITY = 0.5F;
   private static final int TREE_SNOW_RADIUS = 7;
   private static final int TREE_SNOW_VERTICAL_SEARCH = 8;
   private final WorldGenDeadheadTreeStructure normalTree = new WorldGenDeadheadTreeStructure(true, false, true);
   private final WorldGenDeadheadTreeStructure mushroomTree = new WorldGenDeadheadTreeStructure(true, true, false);

   @SubscribeEvent(
      priority = EventPriority.LOWEST
   )
   public void onDecorateTree(DecorateBiomeEvent.Decorate event) {
      if (event.getType() == EventType.TREE) {
         World world = event.getWorld();
         if (world != null && !world.field_72995_K && world.field_73011_w != null && world.field_73011_w.getDimension() == 0) {
            SRPStarWorldData data = SRPStarWorldData.get(world);
            if (data != null && data.getStarType() == 1) {
               event.setResult(Result.DENY);
               Random rand = event.getRand();
               ChunkPos chunk = event.getChunkPos();
               BlockPos chunkOrigin = new BlockPos(chunk.field_77276_a * 16, 0, chunk.field_77275_b * 16);
               Biome biome = world.func_180494_b(chunkOrigin.func_177982_a(8, 0, 8));
               int treeCount = biome.field_76760_I.field_76832_z;
               if (rand.nextFloat() < biome.field_76760_I.field_189870_A) {
                  ++treeCount;
               }

               boolean mushroomTrees = data.isMushroomTreesEnabled();
               if (!mushroomTrees) {
                  treeCount = this.reduceNormalTreeDensity(treeCount, rand);
               }

               for(int i = 0; i < treeCount; ++i) {
                  int x = rand.nextInt(16) + 8;
                  int z = rand.nextInt(16) + 8;
                  BlockPos column = chunkOrigin.func_177982_a(x, 0, z);
                  if (mushroomTrees) {
                     BlockPos treePos = world.func_175645_m(column);
                     BlockPos generationPos = treePos.func_177977_b();
                     if (this.mushroomTree.func_180709_b(world, rand, generationPos)) {
                        this.addSnowUnderTree(world, generationPos);
                     }
                  } else {
                     BlockPos treePos = this.findNormalTreePosition(world, column);
                     if (treePos != null) {
                        int sinkDepth = 1 + rand.nextInt(3);
                        BlockPos generationPos = treePos.func_177979_c(sinkDepth);
                        if (this.normalTree.func_180709_b(world, rand, generationPos)) {
                           this.addSnowUnderTree(world, treePos);
                        }
                     }
                  }
               }

            }
         }
      }
   }

   private int reduceNormalTreeDensity(int originalCount, Random rand) {
      if (originalCount <= 0) {
         return 0;
      } else {
         float scaled = (float)originalCount * 0.5F;
         int whole = (int)scaled;
         float remainder = scaled - (float)whole;
         if (rand.nextFloat() < remainder) {
            ++whole;
         }

         return whole;
      }
   }

   private void addSnowUnderTree(World world, BlockPos treeSurfacePos) {
      int centerX = treeSurfacePos.func_177958_n();
      int centerZ = treeSurfacePos.func_177952_p();
      int expectedGroundY = treeSurfacePos.func_177956_o() - 1;

      for(int dx = -7; dx <= 7; ++dx) {
         for(int dz = -7; dz <= 7; ++dz) {
            if (dx * dx + dz * dz <= 49) {
               BlockPos ground = this.findGroundForSnow(world, centerX + dx, centerZ + dz, expectedGroundY);
               if (ground != null) {
                  BlockPos snowPos = ground.func_177984_a();
                  if (!this.replaceVegetationWithSnowGrass(world, snowPos)) {
                     IBlockState at = world.func_180495_p(snowPos);
                     if (at.func_177230_c() == Blocks.field_150431_aC) {
                        this.repairOrphanedDoublePlant(world, snowPos);
                     } else if ((world.func_175623_d(snowPos) || at.func_177230_c().func_176200_f(world, snowPos)) && Blocks.field_150431_aC.func_176196_c(world, snowPos)) {
                        world.func_180501_a(snowPos, Blocks.field_150431_aC.func_176223_P(), 2);
                     }
                  }
               }
            }
         }
      }

   }

   private boolean replaceVegetationWithSnowGrass(World world, BlockPos pos) {
      IBlockState state = world.func_180495_p(pos);
      Block block = state.func_177230_c();
      if (block == Blocks.field_150398_cm) {
         BlockPos lowerPos;
         BlockPos upperPos;
         if (state.func_177229_b(BlockDoublePlant.field_176492_b) == EnumBlockHalf.UPPER) {
            upperPos = pos;
            lowerPos = pos.func_177977_b();
         } else {
            lowerPos = pos;
            upperPos = pos.func_177984_a();
         }

         IBlockState lowerState = world.func_180495_p(lowerPos);
         IBlockState upperState = world.func_180495_p(upperPos);
         if (lowerState.func_177230_c() == Blocks.field_150398_cm || upperState.func_177230_c() == Blocks.field_150398_cm) {
            world.func_180501_a(upperPos, Blocks.field_150350_a.func_176223_P(), 2);
            world.func_180501_a(lowerPos, SRPBlocks.SnowTallGrass.func_176223_P(), 2);
            this.ensureSnowCoveredGround(world, lowerPos.func_177977_b());
            return true;
         }
      }

      if (block == Blocks.field_150329_H) {
         BlockTallGrass.EnumType type = (BlockTallGrass.EnumType)state.func_177229_b(BlockTallGrass.field_176497_a);
         if (type == EnumType.GRASS || type == EnumType.FERN) {
            world.func_180501_a(pos, SRPBlocks.SnowShortGrass.func_176223_P(), 2);
            this.ensureSnowCoveredGround(world, pos.func_177977_b());
            return true;
         }
      }

      if (block != Blocks.field_150327_N && block != Blocks.field_150328_O) {
         return false;
      } else {
         world.func_180501_a(pos, SRPBlocks.SnowShortGrass.func_176223_P(), 2);
         this.ensureSnowCoveredGround(world, pos.func_177977_b());
         return true;
      }
   }

   private void repairOrphanedDoublePlant(World world, BlockPos snowPos) {
      BlockPos upperPos = snowPos.func_177984_a();
      IBlockState upperState = world.func_180495_p(upperPos);
      if (upperState.func_177230_c() == Blocks.field_150398_cm) {
         if (upperState.func_177229_b(BlockDoublePlant.field_176492_b) == EnumBlockHalf.UPPER) {
            world.func_180501_a(upperPos, Blocks.field_150350_a.func_176223_P(), 2);
            world.func_180501_a(snowPos, SRPBlocks.SnowTallGrass.func_176223_P(), 2);
            this.ensureSnowCoveredGround(world, snowPos.func_177977_b());
         }
      }
   }

   private void ensureSnowCoveredGround(World world, BlockPos groundPos) {
      IBlockState ground = world.func_180495_p(groundPos);
      if (ground.func_177230_c() == Blocks.field_150349_c) {
         world.func_180501_a(groundPos, SRPBlocks.SnowCoveredGrass.func_176223_P(), 2);
      }

   }

   private BlockPos findGroundForSnow(World world, int x, int z, int expectedGroundY) {
      int maxY = Math.min(world.func_72940_L() - 2, expectedGroundY + 8);
      int minY = Math.max(1, expectedGroundY - 8);

      for(int y = maxY; y >= minY; --y) {
         BlockPos pos = new BlockPos(x, y, z);
         IBlockState state = world.func_180495_p(pos);
         if (!world.func_175623_d(pos) && !state.func_177230_c().func_176200_f(world, pos) && !this.isTreeOrLeaves(state, world, pos)) {
            if (this.isForbiddenSurface(state)) {
               return null;
            }

            if (state.func_185904_a().func_76220_a()) {
               return pos;
            }

            return null;
         }
      }

      return null;
   }

   private BlockPos findNormalTreePosition(World world, BlockPos column) {
      BlockPos top = world.func_175645_m(column);
      if (top.func_177956_o() <= 1) {
         return null;
      } else {
         BlockPos cursor = top.func_177977_b();
         IBlockState state = world.func_180495_p(cursor);
         if (this.isTreeOrLeaves(state, world, cursor)) {
            return null;
         } else if (this.isForbiddenSurface(state)) {
            return null;
         } else {
            for(int guard = 0; guard < 8 && cursor.func_177956_o() > 1 && this.isSurfaceDecoration(world, cursor, state); ++guard) {
               cursor = cursor.func_177977_b();
               state = world.func_180495_p(cursor);
            }

            if (this.isTreeOrLeaves(state, world, cursor)) {
               return null;
            } else if (!this.isValidNormalGround(state)) {
               return null;
            } else {
               BlockPos treePos = cursor.func_177984_a();
               IBlockState atTreePos = world.func_180495_p(treePos);
               return !world.func_175623_d(treePos) && !atTreePos.func_177230_c().func_176200_f(world, treePos) ? null : treePos;
            }
         }
      }
   }

   private boolean isSurfaceDecoration(World world, BlockPos pos, IBlockState state) {
      Block block = state.func_177230_c();
      if (block == Blocks.field_150431_aC) {
         return true;
      } else {
         return state.func_185904_a().func_76224_d() ? false : block.func_176200_f(world, pos);
      }
   }

   private boolean isTreeOrLeaves(IBlockState state, World world, BlockPos pos) {
      Block block = state.func_177230_c();
      return block == Blocks.field_150364_r || block == Blocks.field_150363_s || block == SRPBlocks.ParasiteTrunk || block.isLeaves(state, world, pos);
   }

   private boolean isForbiddenSurface(IBlockState state) {
      Block block = state.func_177230_c();
      return block == Blocks.field_150432_aD || block == Blocks.field_150403_cj || block == Blocks.field_185778_de || state.func_185904_a().func_76224_d();
   }

   private boolean isValidNormalGround(IBlockState state) {
      Block block = state.func_177230_c();
      return block == Blocks.field_150349_c || block == Blocks.field_150346_d || block == Blocks.field_150458_ak || block == SRPBlocks.SnowCoveredGrass;
   }
}
