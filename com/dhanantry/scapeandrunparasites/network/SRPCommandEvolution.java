package com.dhanantry.scapeandrunparasites.network;

import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityParasiteBase;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfig;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigSystems;
import com.dhanantry.scapeandrunparasites.world.SRPSaveData;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.Entity;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;

public class SRPCommandEvolution implements ICommand {
   private final List aliases = new ArrayList();

   public SRPCommandEvolution() {
      this.aliases.add("srpevolution");
   }

   public int compareTo(ICommand arg0) {
      return 0;
   }

   public String func_71517_b() {
      return "srpevolution";
   }

   public String func_71518_a(ICommandSender sender) {
      return "srpevolution <text>";
   }

   public List<String> func_71514_a() {
      return this.aliases;
   }

   public void func_184881_a(MinecraftServer server, ICommandSender sender, String[] argString) throws CommandException {
      World world = sender.func_130014_f_();
      if (!world.field_72995_K) {
         if (!SRPConfigSystems.useEvolution) {
            sender.func_145747_a(new TextComponentString("Evolution phases is not active"));
            return;
         }

         if (argString.length == 0) {
            sender.func_145747_a(new TextComponentString("Invalid argument"));
            return;
         }

         if (argString[0].equals("toggle_evolutionloss")) {
            SRPSaveData data = SRPSaveData.get(world);
            boolean current = !data.getCanLoss(world.field_73011_w.getDimension());
            data.setLoss(current, world.field_73011_w.getDimension());
            sender.func_145747_a(new TextComponentString("Current srpevolutionloss is now " + current));
            return;
         }

         if (argString[0].equals("toggle_evolutiongaining")) {
            SRPSaveData data = SRPSaveData.get(world);
            boolean current = !data.getCanGain(world.field_73011_w.getDimension());
            data.setGaining(current, world.field_73011_w.getDimension());
            sender.func_145747_a(new TextComponentString("Current srpevolutiongaining is now " + current));
            return;
         }

         if (argString[0].equals("getphase")) {
            List<Entity> serverList = world.field_72996_f;
            int count = 0;

            for(int x = 0; x < serverList.size(); ++x) {
               if (serverList.get(x) instanceof EntityParasiteBase) {
                  ++count;
               }
            }

            SRPSaveData data = SRPSaveData.get(world);
            int players = world.field_73010_i.size();
            players *= SRPConfig.worldMobCapPlusPlayer;
            int id = world.field_73011_w.getDimension();
            sender.func_145747_a(new TextComponentString(" ======> \n -> Current Dimension: " + world.field_73011_w.getDimension() + " \n -> Current Evolution Phase: " + data.getEvolutionPhase(id) + " \n -> Total points: " + data.getTotalKills(id) + " \n -> Points required for the next phase: " + getNeededPoints((byte)(data.getEvolutionPhase(id) + 1)) + " \n -> Progress: " + (double)data.getTotalKills(id) / (double)getNeededPoints((byte)(data.getEvolutionPhase(id) + 1)) * (double)100.0F + "%  \n -> Phase cooldown: " + data.getCooldown(world, id) + " second(s) remaining \n -> srpevolutiongaining: " + data.getCanGain(id) + " (can gain points) \n -> srpevolutionloss: " + data.getCanLoss(id) + " (cannot lose points) \n -> Current Parasite Mob Cap: " + (SRPConfig.worldMobCap + players) + " \n -> Number of current parasites: " + count));
            return;
         }

         if (argString[0].equals("evolutionlock_reset")) {
            SRPSaveData data = SRPSaveData.get(world);
            data.resetLock();
            sender.func_145747_a(new TextComponentString("The list has been reset"));
            return;
         }

         if (argString[0].equals("evolutionlock_getlist")) {
            SRPSaveData data = SRPSaveData.get(world);
            ArrayList<Integer> nodesX = data.getLockedList();
            String out = "Current list: ";

            for(int i = 0; i < nodesX.size(); ++i) {
               out = out + "" + nodesX.get(i) + " ";
            }

            sender.func_145747_a(new TextComponentString(out));
            return;
         }

         if (argString[0].equals("addpoints")) {
            try {
               String nani = argString[1];
               int id = Integer.parseInt(nani);
            } catch (NumberFormatException var10) {
               sender.func_145747_a(new TextComponentString("Invalid arg"));
               return;
            }

            SRPSaveData data = SRPSaveData.get(world);
            int id = world.field_73011_w.getDimension();
            if (data.getEvolutionPhase(id) == -2) {
               sender.func_145747_a(new TextComponentString("Current phase -2, cannot add points"));
               return;
            }

            if (!data.getCanGain(id)) {
               sender.func_145747_a(new TextComponentString("Current dimension cannot gain points"));
               return;
            }

            String nani = argString[1];
            int option = Integer.parseInt(nani);
            if (data.getCanLoss(id) && option < 0) {
               sender.func_145747_a(new TextComponentString("Current dimension cannot lose points"));
               return;
            }

            if (data.getCooldown(world, id) != 0) {
               sender.func_145747_a(new TextComponentString("Current phase is in cooldown, cannot add/remove points"));
               return;
            }

            data.setTotalKills(world.field_73011_w.getDimension(), option, true, world, true);
            String po = Math.abs(option) > 1 ? " points" : " point";
            sender.func_145747_a(new TextComponentString("Added " + option + po));
            return;
         }

         if (argString[0].equals("setcooldown")) {
            try {
               String nani = argString[1];
               int count = Integer.parseInt(nani);
            } catch (NumberFormatException var11) {
               sender.func_145747_a(new TextComponentString("Invalid arg"));
               return;
            }

            String nani = argString[1];
            int option = Integer.parseInt(nani);
            if (option < 0) {
               sender.func_145747_a(new TextComponentString("Cooldown value must be positive or 0"));
               return;
            }

            SRPSaveData data = SRPSaveData.get(world);
            sender.func_145747_a(new TextComponentString("The cooldown was set to " + option + " second(s)"));
            data.setCooldown(option, world, world.field_73011_w.getDimension());
            return;
         }

         if (argString[0].equals("setphase")) {
            try {
               String nani = argString[1];
               int current = Integer.parseInt(nani);
            } catch (NumberFormatException var12) {
               sender.func_145747_a(new TextComponentString("Invalid arg"));
               return;
            }

            String nani = argString[1];
            int option = Integer.parseInt(nani);
            SRPSaveData data = SRPSaveData.get(world);
            if (option >= 11) {
               sender.func_145747_a(new TextComponentString("Invalid argument: phase too high"));
               return;
            }

            if (option <= -3) {
               sender.func_145747_a(new TextComponentString("Invalid argument: phase too low"));
               return;
            }

            if (option == -1) {
               data.setEvolutionPhase(world.field_73011_w.getDimension(), (byte)option, true, world, true);
               data.setTotalKills(world.field_73011_w.getDimension(), 100 * option, false, world, true);
            } else if (option == -2) {
               data.setTotalKills(world.field_73011_w.getDimension(), 100 * option, false, world, true);
               data.setEvolutionPhase(world.field_73011_w.getDimension(), (byte)option, true, world, true);
            } else {
               data.setEvolutionPhase(world.field_73011_w.getDimension(), (byte)option, true, world, true);
            }

            sender.func_145747_a(new TextComponentString("Changed Evolution Phase for Parasites to " + argString[1]));
            return;
         }

         sender.func_145747_a(new TextComponentString("Invalid command"));
      }

   }

   public boolean func_184882_a(MinecraftServer server, ICommandSender sender) {
      return sender.func_70003_b(2, this.func_71517_b());
   }

   public List<String> func_184883_a(MinecraftServer server, ICommandSender sender, String[] args, BlockPos targetPos) {
      for(int i = 0; i < args.length; ++i) {
      }

      List<String> atm = new ArrayList();
      atm.add("evolutionlock_reset");
      atm.add("evolutionlock_getlist");
      atm.add("toggle_evolutiongaining");
      atm.add("toggle_evolutionloss");
      atm.add("addpoints");
      atm.add("setcooldown");
      atm.add("getphase");
      atm.add("setphase");
      return atm;
   }

   public boolean func_82358_a(String[] args, int index) {
      return false;
   }

   public static int getNeededPoints(byte in) {
      switch (in) {
         case 1:
            return SRPConfigSystems.phaseKillsOne;
         case 2:
            return SRPConfigSystems.phaseKillsTwo;
         case 3:
            return SRPConfigSystems.phaseKillsThree;
         case 4:
            return SRPConfigSystems.phaseKillsFour;
         case 5:
            return SRPConfigSystems.phaseKillsFive;
         case 6:
            return SRPConfigSystems.phaseKillsSix;
         case 7:
            return SRPConfigSystems.phaseKillsSeven;
         case 8:
            return SRPConfigSystems.phaseKillsEight;
         case 9:
            return SRPConfigSystems.phaseKillsNine;
         case 10:
            return SRPConfigSystems.phaseKillsTen;
         default:
            return 0;
      }
   }
}
