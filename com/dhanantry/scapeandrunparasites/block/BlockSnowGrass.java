package com.dhanantry.scapeandrunparasites.block;

import com.dhanantry.scapeandrunparasites.SRPMain;
import com.dhanantry.scapeandrunparasites.init.SRPBlocks;
import com.dhanantry.scapeandrunparasites.init.SRPItems;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.NonNullList;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.common.IShearable;

public class BlockSnowGrass extends Block implements IShearable {
   private static final AxisAlignedBB SHORT_GRASS_AABB = new AxisAlignedBB(0.1, (double)0.0F, 0.1, 0.9, (double)1.0F, 0.9);
   private static final AxisAlignedBB TALL_GRASS_AABB = new AxisAlignedBB(0.1, (double)0.0F, 0.1, 0.9, (double)2.0F, 0.9);
   private final boolean tallGrass;

   public BlockSnowGrass(String name, boolean tallGrass) {
      super(Material.field_151597_y);
      this.tallGrass = tallGrass;
      this.setRegistryName("srparasites", name);
      this.func_149663_c("srparasites." + name);
      this.func_149647_a(SRPMain.SRP_CREATIVETAB);
      this.func_149711_c(0.1F);
      this.func_149672_a(SoundType.field_185850_c);
      SRPBlocks.SRP_BLOCKS.add(this);
      SRPItems.SRP_ITEMS.add((new ItemBlockSnowGrass(this)).setRegistryName(this.getRegistryName()));
   }

   public void func_176213_c(World world, BlockPos pos, IBlockState state) {
      super.func_176213_c(world, pos, state);
      if (!world.field_72995_K) {
         BlockPos below = pos.func_177977_b();
         IBlockState belowState = world.func_180495_p(below);
         if (belowState.func_177230_c() == Blocks.field_150349_c) {
            world.func_180501_a(below, SRPBlocks.SnowCoveredGrass.func_176223_P(), 3);
         }

      }
   }

   public void func_180663_b(World world, BlockPos pos, IBlockState state) {
      if (!world.field_72995_K) {
         world.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187807_fF, SoundCategory.BLOCKS, 0.65F, 1.0F);
         BlockPos below = pos.func_177977_b();
         if (world.func_180495_p(below).func_177230_c() == SRPBlocks.SnowCoveredGrass) {
            world.func_180501_a(below, Blocks.field_150349_c.func_176223_P(), 3);
         }
      }

      super.func_180663_b(world, pos, state);
   }

   public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess world, BlockPos pos) {
      return this.tallGrass ? TALL_GRASS_AABB : SHORT_GRASS_AABB;
   }

   public AxisAlignedBB func_180646_a(IBlockState state, IBlockAccess world, BlockPos pos) {
      return field_185506_k;
   }

   public boolean func_176205_b(IBlockAccess world, BlockPos pos) {
      return true;
   }

   public boolean func_149662_c(IBlockState state) {
      return false;
   }

   public boolean func_149686_d(IBlockState state) {
      return false;
   }

   public BlockRenderLayer func_180664_k() {
      return BlockRenderLayer.CUTOUT;
   }

   public boolean func_176196_c(World world, BlockPos pos) {
      BlockPos below = pos.func_177977_b();
      IBlockState belowState = world.func_180495_p(below);
      return belowState.isSideSolid(world, below, EnumFacing.UP);
   }

   public void func_189540_a(IBlockState state, World world, BlockPos pos, Block block, BlockPos fromPos) {
      if (!this.func_176196_c(world, pos)) {
         this.func_176226_b(world, pos, state, 0);
         world.func_175698_g(pos);
      }

   }

   public BlockFaceShape func_193383_a(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing face) {
      return BlockFaceShape.UNDEFINED;
   }

   public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune) {
      if (RANDOM.nextInt(8) == 0) {
         ItemStack seed = ForgeHooks.getGrassSeed(RANDOM, fortune);
         if (!seed.func_190926_b()) {
            drops.add(seed);
         }

      }
   }

   public boolean isShearable(@Nonnull ItemStack item, IBlockAccess world, BlockPos pos) {
      return true;
   }

   @Nonnull
   public NonNullList<ItemStack> onSheared(@Nonnull ItemStack item, IBlockAccess world, BlockPos pos, int fortune) {
      return NonNullList.func_191197_a(1, new ItemStack(Item.func_150898_a(this)));
   }

   public boolean canSilkHarvest(World world, BlockPos pos, IBlockState state, EntityPlayer player) {
      return true;
   }

   protected ItemStack func_180643_i(IBlockState state) {
      return new ItemStack(Item.func_150898_a(this));
   }

   private static class ItemBlockSnowGrass extends ItemBlock {
      public ItemBlockSnowGrass(Block block) {
         super(block);
      }

      public boolean placeBlockAt(ItemStack stack, EntityPlayer player, World world, BlockPos pos, EnumFacing side, float hitX, float hitY, float hitZ, IBlockState newState) {
         boolean placed = super.placeBlockAt(stack, player, world, pos, side, hitX, hitY, hitZ, newState);
         if (placed && !world.field_72995_K) {
            world.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187813_fI, SoundCategory.BLOCKS, 0.65F, 1.0F);
         }

         return placed;
      }
   }
}
