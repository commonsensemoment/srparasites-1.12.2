package com.dhanantry.scapeandrunparasites.block;

import com.dhanantry.scapeandrunparasites.init.SRPBlocks;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockGrass;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockSnowCoveredGrass extends BlockGrass {
   public BlockSnowCoveredGrass(String name) {
      this.setRegistryName("srparasites", name);
      this.func_149663_c("srparasites." + name);
      this.func_149711_c(0.6F);
      SRPBlocks.SRP_BLOCKS.add(this);
   }

   public IBlockState func_176221_a(IBlockState state, IBlockAccess world, BlockPos pos) {
      return state.func_177226_a(field_176498_a, true);
   }

   public ItemStack getPickBlock(IBlockState state, RayTraceResult target, World world, BlockPos pos, EntityPlayer player) {
      return new ItemStack(Blocks.field_150349_c);
   }

   public Item func_180660_a(IBlockState state, Random rand, int fortune) {
      return Item.func_150898_a(Blocks.field_150346_d);
   }

   public int func_180651_a(IBlockState state) {
      return 0;
   }

   public boolean canSilkHarvest(World world, BlockPos pos, IBlockState state, EntityPlayer player) {
      return true;
   }

   protected ItemStack func_180643_i(IBlockState state) {
      return new ItemStack(Blocks.field_150349_c);
   }

   public void func_189540_a(IBlockState state, World world, BlockPos pos, Block block, BlockPos fromPos) {
      if (!world.field_72995_K && !this.hasSnowGrassAbove(world, pos)) {
         world.func_180501_a(pos, Blocks.field_150349_c.func_176223_P(), 3);
      }

   }

   public void func_180650_b(World world, BlockPos pos, IBlockState state, Random random) {
      if (!this.hasSnowGrassAbove(world, pos)) {
         world.func_180501_a(pos, Blocks.field_150349_c.func_176223_P(), 3);
      } else {
         super.func_180650_b(world, pos, state, random);
      }
   }

   private boolean hasSnowGrassAbove(IBlockAccess world, BlockPos pos) {
      Block above = world.func_180495_p(pos.func_177984_a()).func_177230_c();
      return above == SRPBlocks.SnowTallGrass || above == SRPBlocks.SnowShortGrass;
   }

   public BlockFaceShape func_193383_a(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing face) {
      return BlockFaceShape.SOLID;
   }
}
