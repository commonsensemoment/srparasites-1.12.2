package com.dhanantry.scapeandrunparasites.block;

import com.dhanantry.scapeandrunparasites.SRPMain;
import com.dhanantry.scapeandrunparasites.init.SRPBlocks;
import com.dhanantry.scapeandrunparasites.init.SRPItems;
import java.util.Objects;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class BlockPottedSRPFlower extends Block {
   private static final AxisAlignedBB AABB = new AxisAlignedBB((double)0.3125F, (double)0.0F, (double)0.3125F, (double)0.6875F, (double)0.375F, (double)0.6875F);
   private final Item flowerItem;

   public BlockPottedSRPFlower(String regName, Item flowerItem) {
      super(Material.field_151594_q);
      this.setRegistryName("srparasites", regName);
      this.func_149663_c("srparasites." + regName);
      this.func_149647_a(SRPMain.SRP_CREATIVETAB);
      this.func_149711_c(0.0F);
      this.func_149672_a(SoundType.field_185851_d);
      this.flowerItem = flowerItem;
      SRPBlocks.SRP_BLOCKS.add(this);
      Item itemBlock = new ItemBlock(this);
      SRPItems.SRP_ITEMS.add(itemBlock.setRegistryName((ResourceLocation)Objects.requireNonNull(this.getRegistryName())));
   }

   public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess source, BlockPos pos) {
      return AABB;
   }

   public boolean func_149662_c(IBlockState state) {
      return false;
   }

   public boolean func_149686_d(IBlockState state) {
      return false;
   }

   @SideOnly(Side.CLIENT)
   public BlockRenderLayer func_180664_k() {
      return BlockRenderLayer.CUTOUT_MIPPED;
   }

   public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune) {
      Item item = Item.func_150898_a(this);
      if (item != Items.field_190931_a) {
         drops.add(new ItemStack(item, 1, this.func_180651_a(state)));
      }

   }

   public void func_180657_a(World world, EntityPlayer player, BlockPos pos, IBlockState state, TileEntity te, ItemStack stack) {
      super.func_180657_a(world, player, pos, state, te, stack);
      world.func_175698_g(pos);
   }
}
