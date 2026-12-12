package com.dhanantry.scapeandrunparasites.item;

import com.dhanantry.scapeandrunparasites.world.SRPWorldData;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class CompassNode extends ItemCompass {
   public static BlockPos orig;

   public CompassNode(String name) {
      super(name, 1);
   }

   public BlockPos getOrigin(Entity entityIn, World worldIn) {
      SRPWorldData aaa = SRPWorldData.get(worldIn);
      return aaa.nearestHeartAgePosition(entityIn.func_180425_c(), 0);
   }

   public BlockPos getOri() {
      return orig;
   }
}
