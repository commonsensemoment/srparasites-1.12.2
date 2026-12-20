package com.dhanantry.scapeandrunparasites.client.weather;

import com.dhanantry.scapeandrunparasites.client.world.SRPClientStarWorldState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent.ElementType;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

@EventBusSubscriber(
   modid = "srparasites",
   value = {Side.CLIENT}
)
public final class SRPBlizzardClientEvents {
   private SRPBlizzardClientEvents() {
   }

   @SubscribeEvent
   public static void onWorldLoad(WorldEvent.Load event) {
      if (event.getWorld().field_72995_K) {
         SRPClientStarWorldState.reset();
      }
   }

   @SubscribeEvent
   public static void onWorldUnload(WorldEvent.Unload event) {
      if (event.getWorld().field_72995_K) {
         SRPClientStarWorldState.reset();
      }
   }

   @SubscribeEvent
   public static void onBlizzardOverlay(RenderGameOverlayEvent.Pre event) {
      if (event.getType() == ElementType.ALL) {
         Minecraft mc = Minecraft.func_71410_x();
         if (mc.field_71441_e != null && mc.field_71439_g != null) {
            float intensity = SRPBlizzardClient.getIntensity(event.getPartialTicks());
            if (!(intensity <= 0.001F)) {
               float alpha = MathHelper.func_76131_a(intensity * 0.24F, 0.0F, 0.24F);
               int alphaByte = MathHelper.func_76125_a((int)(alpha * 255.0F), 0, 255);
               int red = 205;
               int green = 215;
               int blue = 224;
               int color = alphaByte << 24 | red << 16 | green << 8 | blue;
               Gui.func_73734_a(0, 0, event.getResolution().func_78326_a(), event.getResolution().func_78328_b(), color);
            }
         }
      }
   }
}
