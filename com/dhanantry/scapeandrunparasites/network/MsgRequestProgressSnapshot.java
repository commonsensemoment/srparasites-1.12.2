package com.dhanantry.scapeandrunparasites.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class MsgRequestProgressSnapshot implements IMessage {
   public void fromBytes(ByteBuf buf) {
   }

   public void toBytes(ByteBuf buf) {
   }

   public static class Handler implements IMessageHandler<MsgRequestProgressSnapshot, IMessage> {
      public IMessage onMessage(MsgRequestProgressSnapshot message, MessageContext ctx) {
         final EntityPlayerMP player = ctx.getServerHandler().field_147369_b;
         player.func_71121_q().func_152344_a(new Runnable() {
            public void run() {
               SRPProgressSnapshot snapshot = SRPProgressSnapshot.collect(player.field_70170_p, player);
               SRPNetwork.CHANNEL.sendTo(new MsgSyncProgressSnapshot(snapshot), player);
            }
         });
         return null;
      }
   }
}
