package com.dhanantry.scapeandrunparasites.block;

import com.dhanantry.scapeandrunparasites.SRPMain;
import com.dhanantry.scapeandrunparasites.client.IModelSRP;
import com.dhanantry.scapeandrunparasites.init.SRPBlocks;
import com.dhanantry.scapeandrunparasites.init.SRPItems;
import java.util.Objects;
import net.minecraft.block.BlockPressurePlate;
import net.minecraft.block.SoundType;
import net.minecraft.block.BlockPressurePlate.Sensitivity;
import net.minecraft.block.material.Material;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.ResourceLocation;

public class BlockSRPPressurePlate extends BlockPressurePlate implements IModelSRP {
   public BlockSRPPressurePlate(String name) {
      super(Material.field_151575_d, Sensitivity.EVERYTHING);
      this.setRegistryName(name);
      this.func_149663_c("srparasites." + name);
      this.func_149647_a(SRPMain.SRP_CREATIVETAB);
      this.func_149711_c(0.5F);
      this.func_149672_a(SoundType.field_185848_a);
      SRPBlocks.SRP_BLOCKS.add(this);
      SRPItems.SRP_ITEMS.add((new ItemBlock(this)).setRegistryName((ResourceLocation)Objects.requireNonNull(this.getRegistryName())));
   }

   public void registerModels() {
      SRPMain.proxy.modelReg(Item.func_150898_a(this), 0, "inventory");
   }
}
