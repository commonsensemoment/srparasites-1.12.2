package com.dhanantry.scapeandrunparasites.network;

import com.dhanantry.scapeandrunparasites.client.world.SRPClientStarWorldState;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class MsgSyncStarType implements IMessage {
   private int starType;

   public MsgSyncStarType() {
   }

   public MsgSyncStarType(int starType) {
      this.starType = starType;
   }

   public void fromBytes(ByteBuf buf) {
      this.starType = buf.readInt();
   }

   public void toBytes(ByteBuf buf) {
      buf.writeInt(this.starType);
   }

   public static class Handler implements IMessageHandler<MsgSyncStarType, IMessage> {
      public IMessage onMessage(final MsgSyncStarType message, MessageContext ctx) {
         Minecraft.func_71410_x().func_152344_a(new Runnable() {
            public void run() {
               SRPClientStarWorldState.setStarType(message.starType);
            }
         });
         return null;
      }
   }
}
