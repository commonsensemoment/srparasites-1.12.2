package com.dhanantry.scapeandrunparasites.world.star;

import com.dhanantry.scapeandrunparasites.network.MsgSyncStarType;
import com.dhanantry.scapeandrunparasites.network.SRPNetwork;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;

@EventBusSubscriber(
   modid = "srparasites"
)
public final class SRPStarTypeSyncHandler {
   private SRPStarTypeSyncHandler() {
   }

   @SubscribeEvent
   public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
      send(event.player);
   }

   @SubscribeEvent
   public static void onPlayerRespawn(PlayerEvent.PlayerRespawnEvent event) {
      send(event.player);
   }

   @SubscribeEvent
   public static void onDimensionChanged(PlayerEvent.PlayerChangedDimensionEvent event) {
      send(event.player);
   }

   private static void send(EntityPlayer player) {
      if (player instanceof EntityPlayerMP) {
         EntityPlayerMP serverPlayer = (EntityPlayerMP)player;
         if (serverPlayer.func_184102_h() != null) {
            WorldServer overworld = serverPlayer.func_184102_h().func_71218_a(0);
            if (overworld != null) {
               int starType = SRPStarWorldData.get(overworld).getStarType();
               SRPNetwork.CHANNEL.sendTo(new MsgSyncStarType(starType), serverPlayer);
            }
         }
      }
   }
}
