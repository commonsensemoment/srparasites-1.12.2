package com.dhanantry.scapeandrunparasites.network;

import com.dhanantry.scapeandrunparasites.network.msg.C2SRequestEscape;
import com.dhanantry.scapeandrunparasites.network.msg.S2CSetEscapeOffer;
import com.dhanantry.scapeandrunparasites.world.celestial.PacketCelestialNightState;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.relauncher.Side;

public final class SRPNetwork {
   public static final SimpleNetworkWrapper CHANNEL;

   private SRPNetwork() {
   }

   public static void register() {
      int id = 0;
      CHANNEL.registerMessage(MsgRequestScan.Handler.class, MsgRequestScan.class, id++, Side.SERVER);
      CHANNEL.registerMessage(MsgScanCooldown.Handler.class, MsgScanCooldown.class, id++, Side.CLIENT);
      CHANNEL.registerMessage(MsgQlipShake.Handler.class, MsgQlipShake.class, id++, Side.CLIENT);
      CHANNEL.registerMessage(MsgSpawnPureParticles.Handler.class, MsgSpawnPureParticles.class, id++, Side.CLIENT);
      CHANNEL.registerMessage(MsgSyncCelestialPhase.Handler.class, MsgSyncCelestialPhase.class, id++, Side.CLIENT);
      CHANNEL.registerMessage(PacketCelestialNightState.Handler.class, PacketCelestialNightState.class, id++, Side.CLIENT);
      CHANNEL.registerMessage(MsgSyncBlizzardReverse.Handler.class, MsgSyncBlizzardReverse.class, id++, Side.CLIENT);
      CHANNEL.registerMessage(S2CSetEscapeOffer.class, S2CSetEscapeOffer.class, id++, Side.CLIENT);
      CHANNEL.registerMessage(C2SRequestEscape.class, C2SRequestEscape.class, id++, Side.SERVER);
      CHANNEL.registerMessage(MsgRequestProgressSnapshot.Handler.class, MsgRequestProgressSnapshot.class, id++, Side.SERVER);
      CHANNEL.registerMessage(MsgSyncStarType.Handler.class, MsgSyncStarType.class, id++, Side.CLIENT);
      CHANNEL.registerMessage(MsgReconfigureProgressUnlock.Handler.class, MsgReconfigureProgressUnlock.class, id++, Side.SERVER);
      CHANNEL.registerMessage(MsgSyncProgressSnapshot.Handler.class, MsgSyncProgressSnapshot.class, id++, Side.CLIENT);
      CHANNEL.registerMessage(HitboxHit.class, HitboxHit.class, id++, Side.CLIENT);
      CHANNEL.registerMessage(HitboxHit.class, HitboxHit.class, id++, Side.SERVER);
   }

   static {
      CHANNEL = NetworkRegistry.INSTANCE.newSimpleChannel("srparasites");
   }
}
