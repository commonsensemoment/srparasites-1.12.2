package com.dhanantry.scapeandrunparasites.block;

import com.dhanantry.scapeandrunparasites.init.SRPSoundTypes;
import java.util.Collections;
import java.util.List;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.MobEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.IShearable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class BlockSickAlveoli extends BlockBase implements IShearable {
   public BlockSickAlveoli() {
      super(Material.field_151571_B, "sick_alveoli", 1.0F, true, true);
      this.func_149713_g(0);
      this.func_149672_a(SRPSoundTypes.FLESH);
   }

   public boolean func_149662_c(IBlockState s) {
      return false;
   }

   public boolean func_149686_d(IBlockState s) {
      return false;
   }

   public boolean doesSideBlockRendering(IBlockState s, IBlockAccess w, BlockPos p, EnumFacing f) {
      return false;
   }

   @SideOnly(Side.CLIENT)
   public BlockRenderLayer func_180664_k() {
      return BlockRenderLayer.TRANSLUCENT;
   }

   public void func_176199_a(World world, BlockPos pos, Entity entity) {
      if (entity instanceof EntityLivingBase) {
         ((EntityLivingBase)entity).func_70690_d(new PotionEffect(MobEffects.field_76436_u, 40, 0));
      }

   }

   public boolean isShearable(ItemStack item, IBlockAccess world, BlockPos pos) {
      return true;
   }

   public List<ItemStack> onSheared(ItemStack item, IBlockAccess world, BlockPos pos, int fortune) {
      return Collections.singletonList(new ItemStack(this));
   }
}
