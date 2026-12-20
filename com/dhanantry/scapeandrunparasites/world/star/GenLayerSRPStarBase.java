package com.dhanantry.scapeandrunparasites.world.star;

import net.minecraft.world.gen.layer.GenLayer;

public abstract class GenLayerSRPStarBase extends GenLayer {
   public GenLayerSRPStarBase(long seed, GenLayer parent) {
      super(seed);
      this.field_75909_a = parent;
   }
}
