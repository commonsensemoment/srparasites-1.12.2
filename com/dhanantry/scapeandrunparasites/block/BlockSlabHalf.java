package com.dhanantry.scapeandrunparasites.block;

import com.dhanantry.scapeandrunparasites.init.SRPBlocks;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.material.Material;

public class BlockSlabHalf extends BlockSlabBase {
   public BlockSlabHalf(Material materialIn, String name, float hardness, boolean creative, boolean tickRandom, BlockSlab half, BlockSlab doubleSlab) {
      super(materialIn, name, hardness, creative, tickRandom, half);
      SRPBlocks.SRP_BLOCKS.add(this);
   }

   public boolean func_176552_j() {
      return false;
   }
}
