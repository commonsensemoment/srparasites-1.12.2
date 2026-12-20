package com.dhanantry.scapeandrunparasites.util.handlers;

import com.dhanantry.scapeandrunparasites.init.SRPBlocks;
import net.minecraft.block.BlockDoublePlant;
import net.minecraft.block.BlockTallGrass;
import net.minecraft.block.BlockDoublePlant.EnumBlockHalf;
import net.minecraft.block.BlockDoublePlant.EnumPlantType;
import net.minecraft.block.BlockTallGrass.EnumType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.World;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent.Phase;

@EventBusSubscriber(
   modid = "srparasites"
)
public class SnowGrassHandler {
   private static final int NATURAL_CHECK_RADIUS = 32;
   private static final int NATURAL_CHECKS_PER_PLAYER = 96;

   @SubscribeEvent
   public static void onSnowPlaced(BlockEvent.PlaceEvent event) {
      World world = event.getWorld();
      if (!world.field_72995_K) {
         if (event.getPlacedBlock().func_177230_c() == Blocks.field_150431_aC) {
            BlockPos pos = event.getPos();
            IBlockState replaced = event.getBlockSnapshot().getReplacedBlock();
            if (isShortGrass(replaced)) {
               world.func_180501_a(pos, SRPBlocks.SnowShortGrass.func_176223_P(), 3);
            } else {
               if (isTallGrass(replaced)) {
                  convertTallGrass(world, pos, replaced);
               }

            }
         }
      }
   }

   @SubscribeEvent
   public static void onWorldTick(TickEvent.WorldTickEvent event) {
      if (event.phase == Phase.END) {
         World world = event.world;
         if (!world.field_72995_K) {
            if (world.func_72896_J()) {
               if (world.func_82737_E() % 10L == 0L) {
                  for(EntityPlayer player : world.field_73010_i) {
                     checkNaturalSnowAroundPlayer(world, player);
                  }

               }
            }
         }
      }
   }

   private static void checkNaturalSnowAroundPlayer(World world, EntityPlayer player) {
      int centerX = (int)Math.floor(player.field_70165_t);
      int centerZ = (int)Math.floor(player.field_70161_v);

      for(int i = 0; i < 96; ++i) {
         int x = centerX + world.field_73012_v.nextInt(65) - 32;
         int z = centerZ + world.field_73012_v.nextInt(65) - 32;
         BlockPos column = new BlockPos(x, 0, z);
         if (world.func_175667_e(column)) {
            BlockPos pos = world.func_175672_r(column);
            if (world.func_175667_e(pos)) {
               IBlockState state = world.func_180495_p(pos);
               if ((isShortGrass(state) || isTallGrass(state)) && canSnowHere(world, pos)) {
                  if (isShortGrass(state)) {
                     world.func_180501_a(pos, SRPBlocks.SnowShortGrass.func_176223_P(), 3);
                  } else {
                     convertTallGrass(world, pos, state);
                  }
               }
            }
         }
      }

   }

   private static boolean canSnowHere(World world, BlockPos pos) {
      if (!world.func_175678_i(pos.func_177984_a())) {
         return false;
      } else if (world.func_180494_b(pos).func_180626_a(pos) > 0.15F) {
         return false;
      } else {
         return world.func_175642_b(EnumSkyBlock.BLOCK, pos) >= 10 ? false : world.field_73011_w.canDoRainSnowIce(world.func_175726_f(pos));
      }
   }

   private static boolean isShortGrass(IBlockState state) {
      return state.func_177230_c() == Blocks.field_150329_H && state.func_177229_b(BlockTallGrass.field_176497_a) == EnumType.GRASS;
   }

   private static boolean isTallGrass(IBlockState state) {
      if (state.func_177230_c() != Blocks.field_150398_cm) {
         return false;
      } else if (state.func_177229_b(BlockDoublePlant.field_176492_b) == EnumBlockHalf.UPPER) {
         return true;
      } else {
         return state.func_177229_b(BlockDoublePlant.field_176493_a) == EnumPlantType.GRASS;
      }
   }

   private static void convertTallGrass(World world, BlockPos pos, IBlockState state) {
      BlockPos lowerPos = pos;
      IBlockState lowerState = state;
      if (state.func_177229_b(BlockDoublePlant.field_176492_b) == EnumBlockHalf.UPPER) {
         lowerPos = pos.func_177977_b();
         lowerState = world.func_180495_p(lowerPos);
      }

      if (lowerState.func_177230_c() == Blocks.field_150398_cm) {
         if (lowerState.func_177229_b(BlockDoublePlant.field_176492_b) == EnumBlockHalf.LOWER) {
            if (lowerState.func_177229_b(BlockDoublePlant.field_176493_a) == EnumPlantType.GRASS) {
               world.func_175698_g(lowerPos.func_177984_a());
               world.func_180501_a(lowerPos, SRPBlocks.SnowTallGrass.func_176223_P(), 3);
            }
         }
      }
   }
}
