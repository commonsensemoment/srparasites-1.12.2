package com.dhanantry.scapeandrunparasites.world.star;

import com.dhanantry.scapeandrunparasites.init.SRPBlocks;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.BlockTallGrass;
import net.minecraft.block.BlockDoublePlant.EnumBlockHalf;
import net.minecraft.block.BlockTallGrass.EnumType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.event.terraingen.DecorateBiomeEvent;
import net.minecraftforge.event.terraingen.PopulateChunkEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class SRPStarWorldTweaks {
   private static final int VANILLA_SEA_LEVEL = 63;
   private static final int WARM_STAR_SEA_LEVEL = 48;

   @SubscribeEvent
   public void onPopulatePost(PopulateChunkEvent.Post event) {
      World world = event.getWorld();
      if (world != null && world.field_73011_w != null && world.field_73011_w.getDimension() == 0) {
         int starType = SRPStarWorldData.get(world).getStarType();
         if (starType == 2) {
            this.dryWarmStarChunk(world, event.getChunkX(), event.getChunkZ());
         }

      }
   }

   @SubscribeEvent
   public void onDecoratePost(DecorateBiomeEvent.Post event) {
      World world = event.getWorld();
      if (world != null && world.field_73011_w != null && world.field_73011_w.getDimension() == 0) {
         int starType = SRPStarWorldData.get(world).getStarType();
         if (starType == 1) {
            int chunkX = event.getChunkPos().field_77276_a;
            int chunkZ = event.getChunkPos().field_77275_b;
            this.snowColdStarGrass(world, chunkX, chunkZ);
         }
      }
   }

   private void dryWarmStarChunk(World world, int chunkX, int chunkZ) {
      int startX = chunkX << 4;
      int startZ = chunkZ << 4;
      BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();

      for(int x = 0; x < 16; ++x) {
         for(int z = 0; z < 16; ++z) {
            for(int y = 63; y > 48; --y) {
               pos.func_181079_c(startX + x, y, startZ + z);
               IBlockState state = world.func_180495_p(pos);
               if (state.func_185904_a() == Material.field_151586_h || state.func_177230_c() == Blocks.field_150432_aD) {
                  world.func_180501_a(pos, Blocks.field_150350_a.func_176223_P(), 2);
               }
            }
         }
      }

   }

   private void snowColdStarGrass(World world, int chunkX, int chunkZ) {
      int startX = (chunkX << 4) + 8;
      int startZ = (chunkZ << 4) + 8;

      for(int x = 0; x < 16; ++x) {
         for(int z = 0; z < 16; ++z) {
            int worldX = startX + x;
            int worldZ = startZ + z;
            this.findAndConvertExposedGrass(world, worldX, worldZ);
         }
      }

   }

   private void findAndConvertExposedGrass(World world, int x, int z) {
      for(int y = world.func_72940_L() - 1; y > 0; --y) {
         BlockPos pos = new BlockPos(x, y, z);
         IBlockState state = world.func_180495_p(pos);
         if (state.func_177230_c() != Blocks.field_150350_a) {
            if (this.isShortVegetation(state)) {
               this.convertShortGrass(world, pos);
               return;
            }

            if (this.isTallGrassUpper(state)) {
               this.convertTallGrassFromUpper(world, pos);
               return;
            }

            if (this.isTallGrassLower(state)) {
               this.convertTallGrassFromLower(world, pos);
               return;
            }

            return;
         }
      }

   }

   private void convertShortGrass(World world, BlockPos pos) {
      if (this.canBecomeSnowyGrass(world, pos, false)) {
         IBlockState below = world.func_180495_p(pos.func_177977_b());
         if (below.func_177230_c() == Blocks.field_150349_c || below.func_177230_c() == Blocks.field_150346_d || below.func_177230_c() == SRPBlocks.SnowCoveredGrass) {
            world.func_180501_a(pos, SRPBlocks.SnowShortGrass.func_176223_P(), 2);
            this.ensureSnowCoveredGround(world, pos.func_177977_b());
         }
      }
   }

   private void convertTallGrassFromUpper(World world, BlockPos upperPos) {
      BlockPos lowerPos = upperPos.func_177977_b();
      IBlockState lowerState = world.func_180495_p(lowerPos);
      if (this.isTallGrassLower(lowerState)) {
         this.convertTallGrass(world, lowerPos, upperPos);
      }
   }

   private void convertTallGrassFromLower(World world, BlockPos lowerPos) {
      BlockPos upperPos = lowerPos.func_177984_a();
      IBlockState upperState = world.func_180495_p(upperPos);
      if (upperState.func_177230_c() == Blocks.field_150398_cm) {
         if (upperState.func_177229_b(BlockDoublePlant.field_176492_b) == EnumBlockHalf.UPPER) {
            this.convertTallGrass(world, lowerPos, upperPos);
         }
      }
   }

   private void convertTallGrass(World world, BlockPos lowerPos, BlockPos upperPos) {
      if (this.canBecomeSnowyGrass(world, lowerPos, true)) {
         IBlockState ground = world.func_180495_p(lowerPos.func_177977_b());
         if (ground.func_177230_c() == Blocks.field_150349_c || ground.func_177230_c() == Blocks.field_150346_d || ground.func_177230_c() == SRPBlocks.SnowCoveredGrass) {
            world.func_180501_a(upperPos, Blocks.field_150350_a.func_176223_P(), 2);
            world.func_180501_a(lowerPos, SRPBlocks.SnowTallGrass.func_176223_P(), 2);
            this.ensureSnowCoveredGround(world, lowerPos.func_177977_b());
         }
      }
   }

   private void ensureSnowCoveredGround(World world, BlockPos groundPos) {
      IBlockState ground = world.func_180495_p(groundPos);
      if (ground.func_177230_c() == Blocks.field_150349_c) {
         world.func_180501_a(groundPos, SRPBlocks.SnowCoveredGrass.func_176223_P(), 2);
      }

   }

   private boolean canBecomeSnowyGrass(World world, BlockPos pos, boolean tall) {
      BlockPos skyPos = tall ? pos.func_177981_b(2) : pos.func_177984_a();
      if (!world.func_175678_i(skyPos)) {
         return false;
      } else {
         return world.func_180494_b(pos).func_180626_a(pos) <= 0.15F;
      }
   }

   private boolean isShortVegetation(IBlockState state) {
      if (state.func_177230_c() != Blocks.field_150327_N && state.func_177230_c() != Blocks.field_150328_O) {
         if (state.func_177230_c() != Blocks.field_150329_H) {
            return false;
         } else {
            BlockTallGrass.EnumType type = (BlockTallGrass.EnumType)state.func_177229_b(BlockTallGrass.field_176497_a);
            return type == EnumType.GRASS || type == EnumType.FERN;
         }
      } else {
         return true;
      }
   }

   private boolean isTallGrassUpper(IBlockState state) {
      return state.func_177230_c() == Blocks.field_150398_cm && state.func_177229_b(BlockDoublePlant.field_176492_b) == EnumBlockHalf.UPPER;
   }

   private boolean isTallGrassLower(IBlockState state) {
      if (state.func_177230_c() != Blocks.field_150398_cm) {
         return false;
      } else {
         return state.func_177229_b(BlockDoublePlant.field_176492_b) == EnumBlockHalf.LOWER;
      }
   }
}
