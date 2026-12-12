package com.dhanantry.scapeandrunparasites.client.weather;

import com.dhanantry.scapeandrunparasites.client.world.SRPClientStarWorldState;
import net.minecraft.client.Minecraft;
import net.minecraft.util.math.MathHelper;

public final class SRPBlizzardClient {
   private SRPBlizzardClient() {
   }

   public static boolean isColdWorld() {
      Minecraft mc = Minecraft.func_71410_x();
      return mc.field_71441_e != null && mc.field_71441_e.field_73011_w != null && mc.field_71441_e.field_73011_w.getDimension() == 0 ? SRPClientStarWorldState.isCold() : false;
   }

   public static float getIntensity(float partialTicks) {
      Minecraft mc = Minecraft.func_71410_x();
      return !isColdWorld() ? 0.0F : MathHelper.func_76131_a(mc.field_71441_e.func_72819_i(partialTicks), 0.0F, 1.0F);
   }
}
