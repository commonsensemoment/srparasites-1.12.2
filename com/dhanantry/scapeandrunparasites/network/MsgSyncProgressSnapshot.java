package com.dhanantry.scapeandrunparasites.network;

import com.dhanantry.scapeandrunparasites.bestiary.client.gui.CurrentProgressClientCache;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class MsgSyncProgressSnapshot implements IMessage {
   private NBTTagCompound tag;

   public MsgSyncProgressSnapshot() {
      this.tag = new NBTTagCompound();
   }

   public MsgSyncProgressSnapshot(SRPProgressSnapshot snapshot) {
      this.tag = snapshot == null ? new NBTTagCompound() : snapshot.toNBT();
   }

   public void fromBytes(ByteBuf buf) {
      NBTTagCompound read = ByteBufUtils.readTag(buf);
      this.tag = read == null ? new NBTTagCompound() : read;
   }

   public void toBytes(ByteBuf buf) {
      ByteBufUtils.writeTag(buf, this.tag == null ? new NBTTagCompound() : this.tag);
   }

   public static class Handler implements IMessageHandler<MsgSyncProgressSnapshot, IMessage> {
      public IMessage onMessage(final MsgSyncProgressSnapshot message, MessageContext ctx) {
         Minecraft.func_71410_x().func_152344_a(new Runnable() {
            public void run() {
               CurrentProgressClientCache.read(message.tag);
            }
         });
         return null;
      }
   }
}
