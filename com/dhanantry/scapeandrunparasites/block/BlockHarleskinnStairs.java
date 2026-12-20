package com.dhanantry.scapeandrunparasites.block;

import com.dhanantry.scapeandrunparasites.SRPMain;
import com.dhanantry.scapeandrunparasites.init.SRPBlocks;
import com.dhanantry.scapeandrunparasites.init.SRPSoundTypes;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.state.IBlockState;

public class BlockHarleskinnStairs extends BlockStairs {
   public BlockHarleskinnStairs(IBlockState modelState, String registryName) {
      super(modelState);
      this.setRegistryName(registryName);
      this.func_149663_c("srparasites." + registryName);
      this.func_149711_c(1.5F);
      this.func_149752_b(10.0F);
      this.func_149672_a(SRPSoundTypes.FLESH);
      this.field_149783_u = true;
      this.func_149647_a(SRPMain.SRP_CREATIVETAB);
      SRPBlocks.SRP_BLOCKS.add(this);
   }
}
