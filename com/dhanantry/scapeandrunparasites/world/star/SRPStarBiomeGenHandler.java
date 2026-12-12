package com.dhanantry.scapeandrunparasites.world.star;

import net.minecraft.world.gen.layer.GenLayer;
import net.minecraftforge.event.terraingen.WorldTypeEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class SRPStarBiomeGenHandler {
   @SubscribeEvent
   public void onInitBiomeGens(WorldTypeEvent.InitBiomeGens event) {
      GenLayer[] original = event.getOriginalBiomeGens();
      GenLayer[] replaced = new GenLayer[original.length];

      for(int i = 0; i < original.length; ++i) {
         if (original[i] != null) {
            replaced[i] = new GenLayerSRPDynamicStar(7231L + (long)i, original[i]);
            replaced[i].func_75905_a(event.getSeed());
         }
      }

      event.setNewBiomeGens(replaced);
   }
}
