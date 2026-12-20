package com.dhanantry.scapeandrunparasites.block;

import com.dhanantry.scapeandrunparasites.SRPMain;
import com.dhanantry.scapeandrunparasites.client.IModelSRP;
import com.dhanantry.scapeandrunparasites.init.SRPBlocks;
import com.dhanantry.scapeandrunparasites.init.SRPItems;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.IShearable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class BlockDeadheadGrassShort extends BlockBush implements IModelSRP, IShearable {
   public static final PropertyInteger TEXTURE = PropertyInteger.func_177719_a("texture", 0, 4);

   public BlockDeadheadGrassShort(String name) {
      super(Material.field_151582_l);
      this.setRegistryName(name);
      this.func_149663_c("srparasites." + name);
      this.func_149647_a(SRPMain.SRP_CREATIVETAB);
      this.func_149711_c(0.0F);
      this.func_149672_a(SoundType.field_185850_c);
      this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a(TEXTURE, 0));
      SRPBlocks.SRP_BLOCKS.add(this);
      SRPItems.SRP_ITEMS.add((new ItemBlock(this)).setRegistryName((ResourceLocation)Objects.requireNonNull(this.getRegistryName())));
   }

   public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess source, BlockPos pos) {
      return field_185505_j;
   }

   public boolean func_176196_c(World worldIn, BlockPos pos) {
      return this.isValidDeadheadSupport(worldIn, pos.func_177984_a());
   }

   public boolean func_180671_f(World worldIn, BlockPos pos, IBlockState state) {
      return this.isValidDeadheadSupport(worldIn, pos.func_177984_a());
   }

   private boolean isValidDeadheadSupport(IBlockAccess world, BlockPos supportPos) {
      IBlockState supportState = world.func_180495_p(supportPos);
      Block supportBlock = supportState.func_177230_c();
      if (supportBlock == SRPBlocks.ParasiteTrunk) {
         return supportState.func_177229_b(BlockParasiteTrunk.VARIANT) == BlockParasiteTrunk.EnumType.DEADHEAD;
      } else if (supportBlock instanceof BlockDeadheadLeaves) {
         return true;
      } else {
         ResourceLocation id = supportBlock.getRegistryName();
         if (id != null && supportState.func_185917_h()) {
            String path = id.func_110623_a().toLowerCase(Locale.ROOT);
            return path.contains("deadhead") || path.contains("dead_head");
         } else {
            return false;
         }
      }
   }

   public IBlockState func_176221_a(IBlockState state, IBlockAccess world, BlockPos pos) {
      long hash = (long)pos.func_177958_n() * 3129871L ^ (long)pos.func_177952_p() * 116129781L ^ (long)pos.func_177956_o();
      hash = hash * hash * 42317861L + hash * 11L;
      int texture = (int)((hash >>> 16) % 5L);
      return state.func_177226_a(TEXTURE, texture);
   }

   public IBlockState func_176203_a(int meta) {
      return this.func_176223_P();
   }

   public int func_176201_c(IBlockState state) {
      return 0;
   }

   protected BlockStateContainer func_180661_e() {
      return new BlockStateContainer(this, new IProperty[]{TEXTURE});
   }

   public Item func_180660_a(IBlockState state, Random rand, int fortune) {
      return null;
   }

   public int func_149745_a(Random random) {
      return 0;
   }

   public boolean func_149700_E() {
      return true;
   }

   protected ItemStack func_180643_i(IBlockState state) {
      return new ItemStack(Item.func_150898_a(this), 1, 0);
   }

   public boolean isShearable(ItemStack item, IBlockAccess world, BlockPos pos) {
      return true;
   }

   public List<ItemStack> onSheared(ItemStack item, IBlockAccess world, BlockPos pos, int fortune) {
      return Collections.singletonList(new ItemStack(Item.func_150898_a(this), 1, 0));
   }

   public void registerModels() {
      SRPMain.proxy.modelReg(Item.func_150898_a(this), 0, "inventory");
   }

   public boolean func_149662_c(IBlockState state) {
      return false;
   }

   public boolean func_149686_d(IBlockState state) {
      return false;
   }

   @SideOnly(Side.CLIENT)
   public BlockRenderLayer func_180664_k() {
      return BlockRenderLayer.CUTOUT;
   }
}
