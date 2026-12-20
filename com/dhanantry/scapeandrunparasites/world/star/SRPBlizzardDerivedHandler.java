package com.dhanantry.scapeandrunparasites.world.star;

import com.dhanantry.scapeandrunparasites.entity.monster.derived.EntityHeblu;
import com.dhanantry.scapeandrunparasites.entity.monster.derived.EntityKirin;
import com.dhanantry.scapeandrunparasites.network.MsgSyncBlizzardReverse;
import com.dhanantry.scapeandrunparasites.network.SRPNetwork;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent.Phase;

@EventBusSubscriber(
   modid = "srparasites"
)
public final class SRPBlizzardDerivedHandler {
   private static final double RANGE = (double)100.0F;
   private static final double RANGE_SQ = (double)10000.0F;
   private static final Map<UUID, Boolean> LAST_STATE = new HashMap();

   private SRPBlizzardDerivedHandler() {
   }

   @SubscribeEvent
   public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
      if (event.phase == Phase.END) {
         if (event.player instanceof EntityPlayerMP) {
            EntityPlayerMP player = (EntityPlayerMP)event.player;
            if (!player.field_70170_p.field_72995_K) {
               if (player.field_70173_aa % 10 == 0) {
                  boolean reverse = shouldReverse(player);
                  UUID id = player.func_110124_au();
                  Boolean previous = (Boolean)LAST_STATE.get(id);
                  if (previous == null || previous != reverse) {
                     LAST_STATE.put(id, reverse);
                     SRPNetwork.CHANNEL.sendTo(new MsgSyncBlizzardReverse(reverse), player);
                  }

               }
            }
         }
      }
   }

   private static boolean shouldReverse(EntityPlayerMP player) {
      World world = player.field_70170_p;
      if (world.field_73011_w != null && world.field_73011_w.getDimension() == 0) {
         if (SRPStarWorldData.get(world).getStarType() != 1) {
            return false;
         } else {
            AxisAlignedBB area = player.func_174813_aQ().func_186662_g((double)100.0F);

            for(EntityHeblu entity : world.func_72872_a(EntityHeblu.class, area)) {
               if (!entity.field_70128_L && player.func_70068_e(entity) <= (double)10000.0F) {
                  return true;
               }
            }

            for(EntityKirin entity : world.func_72872_a(EntityKirin.class, area)) {
               if (!entity.field_70128_L && player.func_70068_e(entity) <= (double)10000.0F) {
                  return true;
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   @SubscribeEvent
   public static void onLogout(PlayerEvent.PlayerLoggedOutEvent event) {
      LAST_STATE.remove(event.player.func_110124_au());
   }
}
