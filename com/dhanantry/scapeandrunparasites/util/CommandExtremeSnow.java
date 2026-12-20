package com.dhanantry.scapeandrunparasites.util;

import com.dhanantry.scapeandrunparasites.network.ExtremeSnowNetwork;
import com.dhanantry.scapeandrunparasites.world.ExtremeSnowData;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;

public class CommandExtremeSnow extends CommandBase {
   public String func_71517_b() {
      return "srp_extremesnow";
   }

   public String func_71518_a(ICommandSender s) {
      return "/srp_extremesnow <on|off|toggle> [intensity 0..1] [anywhere 0|1] [windDeg 0..359] [windSpeed 0..1]";
   }

   public int func_82362_a() {
      return 2;
   }

   public void func_184881_a(MinecraftServer server, ICommandSender sender, String[] args) throws CommandException {
      if (args.length < 1) {
         throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
      } else {
         World world = sender.func_130014_f_();
         if (!world.field_72995_K) {
            ExtremeSnowData data = ExtremeSnowData.get(world);
            boolean enabled;
            if ("on".equalsIgnoreCase(args[0])) {
               enabled = true;
            } else if ("off".equalsIgnoreCase(args[0])) {
               enabled = false;
            } else {
               if (!"toggle".equalsIgnoreCase(args[0])) {
                  throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
               }

               enabled = !data.isEnabled();
            }

            float intensity = args.length >= 2 ? (float)func_175756_a(args[1], (double)0.0F, (double)1.0F) : data.getIntensity();
            boolean anywhere = args.length >= 3 ? func_175764_a(args[2], 0, 1) == 1 : data.isForceAnywhere();
            float windDeg = args.length >= 4 ? (float)func_175756_a(args[3], (double)0.0F, (double)359.0F) : data.getWindDeg();
            float windSpeed = args.length >= 5 ? (float)func_175756_a(args[4], (double)0.0F, (double)1.0F) : data.getWindSpeed();
            data.setEnabled(enabled);
            data.setIntensity(intensity);
            data.setForceAnywhere(anywhere);
            data.setWindDeg(windDeg);
            data.setWindSpeed(windSpeed);
            data.func_76185_a();
            if (world instanceof WorldServer) {
               ExtremeSnowNetwork.broadcast((WorldServer)world, enabled, intensity, anywhere, windDeg, windSpeed);
            }

            func_152373_a(sender, this, String.format("Extreme Snow: %s (intensity=%.2f, anywhere=%s, windDeg=%.0f, windSpeed=%.2f)", enabled ? "ON" : "OFF", intensity, anywhere, windDeg, windSpeed), new Object[0]);
         }
      }
   }
}
