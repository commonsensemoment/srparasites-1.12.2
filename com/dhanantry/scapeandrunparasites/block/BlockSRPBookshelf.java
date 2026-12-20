package com.dhanantry.scapeandrunparasites.block;

import com.dhanantry.scapeandrunparasites.SRPMain;
import com.dhanantry.scapeandrunparasites.client.IModelSRP;
import com.dhanantry.scapeandrunparasites.init.SRPBlocks;
import com.dhanantry.scapeandrunparasites.init.SRPItems;
import java.util.Objects;
import net.minecraft.block.BlockBookshelf;
import net.minecraft.block.SoundType;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class BlockSRPBookshelf extends BlockBookshelf implements IModelSRP {
   public BlockSRPBookshelf(String name) {
      this.setRegistryName(name);
      this.func_149663_c("srparasites." + name);
      this.func_149647_a(SRPMain.SRP_CREATIVETAB);
      this.func_149711_c(1.5F);
      this.func_149752_b(7.5F);
      this.func_149672_a(SoundType.field_185848_a);
      SRPBlocks.SRP_BLOCKS.add(this);
      SRPItems.SRP_ITEMS.add((new ItemBlock(this)).setRegistryName((ResourceLocation)Objects.requireNonNull(this.getRegistryName())));
   }

   public void registerModels() {
      SRPMain.proxy.modelReg(Item.func_150898_a(this), 0, "inventory");
   }

   public float getEnchantPowerBonus(World world, BlockPos pos) {
      return 1.0F;
   }
}
