package com.dhanantry.scapeandrunparasites.network;

import com.dhanantry.scapeandrunparasites.bestiary.cap.BestiaryCapability;
import com.dhanantry.scapeandrunparasites.bestiary.cap.IBestiaryProgress;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class MsgReconfigureProgressUnlock implements IMessage {
   private boolean unlockPhase;
   private boolean unlockUD;

   public MsgReconfigureProgressUnlock() {
   }

   public MsgReconfigureProgressUnlock(boolean unlockPhase, boolean unlockUD) {
      this.unlockPhase = unlockPhase;
      this.unlockUD = unlockUD;
   }

   public void fromBytes(ByteBuf buf) {
      this.unlockPhase = buf.readBoolean();
      this.unlockUD = buf.readBoolean();
   }

   public void toBytes(ByteBuf buf) {
      buf.writeBoolean(this.unlockPhase);
      buf.writeBoolean(this.unlockUD);
   }

   public static class Handler implements IMessageHandler<MsgReconfigureProgressUnlock, IMessage> {
      public IMessage onMessage(final MsgReconfigureProgressUnlock message, MessageContext ctx) {
         final EntityPlayerMP player = ctx.getServerHandler().field_147369_b;
         player.func_71121_q().func_152344_a(new Runnable() {
            public void run() {
               IBestiaryProgress prog = (IBestiaryProgress)player.getCapability(BestiaryCapability.CAP, (EnumFacing)null);
               if (prog != null) {
                  boolean changed = false;
                  if (message.unlockPhase && !prog.hasUnlockedProgressPhase() && MsgReconfigureProgressUnlock.Handler.consumeOne(player, "srparasites:evclock")) {
                     prog.setUnlockedProgressPhase(true);
                     changed = true;
                  }

                  if (message.unlockUD && !prog.hasUnlockedProgressUD() && MsgReconfigureProgressUnlock.Handler.consumeOne(player, "srparasites:levelclock")) {
                     prog.setUnlockedProgressUD(true);
                     changed = true;
                  }

                  SRPProgressSnapshot snapshot = SRPProgressSnapshot.collect(player.field_70170_p, player);
                  SRPNetwork.CHANNEL.sendTo(new MsgSyncProgressSnapshot(snapshot), player);
               }
            }
         });
         return null;
      }

      private static boolean consumeOne(EntityPlayerMP player, String itemId) {
         Item wanted = Item.func_111206_d(itemId);
         if (wanted == null) {
            return false;
         } else {
            for(int i = 0; i < player.field_71071_by.field_70462_a.size(); ++i) {
               ItemStack stack = (ItemStack)player.field_71071_by.field_70462_a.get(i);
               if (!stack.func_190926_b() && stack.func_77973_b() == wanted) {
                  stack.func_190918_g(1);
                  if (stack.func_190916_E() <= 0) {
                     player.field_71071_by.field_70462_a.set(i, ItemStack.field_190927_a);
                  }

                  player.field_71071_by.func_70296_d();
                  player.field_71069_bz.func_75142_b();
                  return true;
               }
            }

            return false;
         }
      }
   }
}
