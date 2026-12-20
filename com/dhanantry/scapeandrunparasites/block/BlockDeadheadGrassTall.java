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
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.IStringSerializable;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.IShearable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class BlockDeadheadGrassTall extends BlockBush implements IModelSRP, IShearable {
   public static final PropertyEnum<EnumPart> PART = PropertyEnum.func_177709_a("part", EnumPart.class);
   private static final AxisAlignedBB TALL_TOP_AABB = new AxisAlignedBB((double)0.0F, (double)-1.0F, (double)0.0F, (double)1.0F, (double)1.0F, (double)1.0F);
   private static final AxisAlignedBB TALL_BOTTOM_AABB = new AxisAlignedBB((double)0.0F, (double)0.0F, (double)0.0F, (double)1.0F, (double)2.0F, (double)1.0F);

   public BlockDeadheadGrassTall(String name) {
      super(Material.field_151582_l);
      this.setRegistryName(name);
      this.func_149663_c("srparasites." + name);
      this.func_149647_a(SRPMain.SRP_CREATIVETAB);
      this.func_149711_c(0.0F);
      this.func_149672_a(SoundType.field_185850_c);
      this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a(PART, BlockDeadheadGrassTall.EnumPart.TOP));
      SRPBlocks.SRP_BLOCKS.add(this);
      SRPItems.SRP_ITEMS.add((new ItemBlock(this)).setRegistryName((ResourceLocation)Objects.requireNonNull(this.getRegistryName())));
   }

   public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess source, BlockPos pos) {
      return state.func_177229_b(PART) == BlockDeadheadGrassTall.EnumPart.TOP ? TALL_TOP_AABB : TALL_BOTTOM_AABB;
   }

   public boolean func_176196_c(World worldIn, BlockPos pos) {
      return this.isValidDeadheadSupport(worldIn, pos.func_177984_a()) && worldIn.func_175623_d(pos.func_177977_b());
   }

   public boolean func_180671_f(World worldIn, BlockPos pos, IBlockState state) {
      EnumPart part = (EnumPart)state.func_177229_b(PART);
      if (part == BlockDeadheadGrassTall.EnumPart.TOP) {
         IBlockState below = worldIn.func_180495_p(pos.func_177977_b());
         return this.isValidDeadheadSupport(worldIn, pos.func_177984_a()) && below.func_177230_c() == this && below.func_177229_b(PART) == BlockDeadheadGrassTall.EnumPart.BOTTOM;
      } else {
         IBlockState above = worldIn.func_180495_p(pos.func_177984_a());
         return above.func_177230_c() == this && above.func_177229_b(PART) == BlockDeadheadGrassTall.EnumPart.TOP;
      }
   }

   public IBlockState func_180642_a(World worldIn, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer) {
      return this.func_176223_P().func_177226_a(PART, BlockDeadheadGrassTall.EnumPart.TOP);
   }

   public void func_180633_a(World worldIn, BlockPos pos, IBlockState state, EntityLivingBase placer, ItemStack stack) {
      if (!worldIn.field_72995_K && worldIn.func_175623_d(pos.func_177977_b())) {
         worldIn.func_180501_a(pos.func_177977_b(), this.func_176223_P().func_177226_a(PART, BlockDeadheadGrassTall.EnumPart.BOTTOM), 3);
      }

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

   public IBlockState func_176203_a(int meta) {
      return this.func_176223_P().func_177226_a(PART, (meta & 1) == 1 ? BlockDeadheadGrassTall.EnumPart.BOTTOM : BlockDeadheadGrassTall.EnumPart.TOP);
   }

   public int func_176201_c(IBlockState state) {
      return state.func_177229_b(PART) == BlockDeadheadGrassTall.EnumPart.BOTTOM ? 1 : 0;
   }

   protected BlockStateContainer func_180661_e() {
      return new BlockStateContainer(this, new IProperty[]{PART});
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

   public static enum EnumPart implements IStringSerializable {
      TOP,
      BOTTOM;

      public String func_176610_l() {
         return this.name().toLowerCase(Locale.ROOT);
      }

      public String toString() {
         return this.func_176610_l();
      }
   }
}
