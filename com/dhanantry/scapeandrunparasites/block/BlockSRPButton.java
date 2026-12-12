package com.dhanantry.scapeandrunparasites.block;

import com.dhanantry.scapeandrunparasites.SRPMain;
import com.dhanantry.scapeandrunparasites.client.IModelSRP;
import com.dhanantry.scapeandrunparasites.init.SRPBlocks;
import com.dhanantry.scapeandrunparasites.init.SRPItems;
import java.util.Objects;
import net.minecraft.block.BlockButton;
import net.minecraft.block.SoundType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class BlockSRPButton extends BlockButton implements IModelSRP {
   public BlockSRPButton(String name) {
      super(true);
      this.setRegistryName(name);
      this.func_149663_c("srparasites." + name);
      this.func_149647_a(SRPMain.SRP_CREATIVETAB);
      this.func_149711_c(0.5F);
      this.func_149672_a(SoundType.field_185848_a);
      SRPBlocks.SRP_BLOCKS.add(this);
      SRPItems.SRP_ITEMS.add((new ItemBlock(this)).setRegistryName((ResourceLocation)Objects.requireNonNull(this.getRegistryName())));
   }

   protected void func_185615_a(EntityPlayer player, World worldIn, BlockPos pos) {
      worldIn.func_184133_a(player, pos, SoundEvents.field_187885_gS, SoundCategory.BLOCKS, 0.3F, 0.6F);
   }

   protected void func_185617_b(World worldIn, BlockPos pos) {
      worldIn.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187883_gR, SoundCategory.BLOCKS, 0.3F, 0.5F);
   }

   public void registerModels() {
      SRPMain.proxy.modelReg(Item.func_150898_a(this), 0, "inventory");
   }
}
