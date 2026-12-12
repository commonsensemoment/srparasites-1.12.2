package com.dhanantry.scapeandrunparasites.events;

import com.dhanantry.scapeandrunparasites.entity.ai.SoundEaterSoundHelper;
import net.minecraft.world.World;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@EventBusSubscriber(
   modid = "srparasites"
)
public class SoundEaterBlockSoundHandler {
   @SubscribeEvent
   public static void onBlockBreak(BlockEvent.BreakEvent event) {
      World world = event.getWorld();
      if (!world.field_72995_K) {
         SoundEaterSoundHelper.broadcastSound(world, event.getPos(), (double)16.0F, 100);
      }
   }

   @SubscribeEvent
   public static void onBlockPlace(BlockEvent.PlaceEvent event) {
      World world = event.getWorld();
      if (!world.field_72995_K) {
         SoundEaterSoundHelper.broadcastSound(world, event.getPos(), (double)12.0F, 80);
      }
   }
}
