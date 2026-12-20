package com.dhanantry.scapeandrunparasites.network;

import com.dhanantry.scapeandrunparasites.client.weather.SRPBlizzardDirectionClient;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class MsgSyncBlizzardReverse implements IMessage {
   private boolean reversed;

   public MsgSyncBlizzardReverse() {
   }

   public MsgSyncBlizzardReverse(boolean reversed) {
      this.reversed = reversed;
   }

   public void fromBytes(ByteBuf buf) {
      this.reversed = buf.readBoolean();
   }

   public void toBytes(ByteBuf buf) {
      buf.writeBoolean(this.reversed);
   }

   public static class Handler implements IMessageHandler<MsgSyncBlizzardReverse, IMessage> {
      public IMessage onMessage(final MsgSyncBlizzardReverse message, MessageContext ctx) {
         Minecraft.func_71410_x().func_152344_a(new Runnable() {
            public void run() {
               SRPBlizzardDirectionClient.setReverseRequested(message.reversed);
            }
         });
         return null;
      }
   }
}
