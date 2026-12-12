package com.dhanantry.scapeandrunparasites.client.weather;

import java.lang.reflect.Field;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager.DestFactor;
import net.minecraft.client.renderer.GlStateManager.SourceFactor;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.math.MathHelper;

public final class SRPBlizzardFogRenderer {
   private static final int SHELL_COUNT = 8;
   private static final int LONGITUDE_SEGMENTS = 32;
   private static final int LATITUDE_SEGMENTS = 14;
   private static boolean shaderLookupAttempted = false;
   private static Field currentShaderNameField = null;

   private SRPBlizzardFogRenderer() {
   }

   public static void render(Minecraft mc, float partialTicks, float intensity) {
      if (mc != null && mc.field_71441_e != null && mc.func_175606_aa() != null) {
         if (isShaderPackActive()) {
            intensity = MathHelper.func_76131_a(intensity, 0.0F, 1.0F);
            if (!(intensity <= 0.001F)) {
               float strength = smoothStep(intensity);
               double nearRadius = lerp((double)14.0F, (double)5.5F, (double)strength);
               double farRadius = lerp((double)48.0F, (double)20.0F, (double)strength);
               float baseAlpha = 0.02F + strength * 0.14F;
               float blackBlend = MathHelper.func_76131_a(SRPBlizzardDirectionClient.getBlackBlend(partialTicks), 0.0F, 1.0F);
               float red = lerp(0.78F, 0.055F, blackBlend);
               float green = lerp(0.82F, 0.06F, blackBlend);
               float blue = lerp(0.86F, 0.07F, blackBlend);
               float daylight = mc.field_71441_e.func_72971_b(partialTicks);
               float lightMultiplier = 0.78F + daylight * 0.22F;
               red *= lightMultiplier;
               green *= lightMultiplier;
               blue *= lightMultiplier;
               double time = (double)((float)mc.field_71441_e.func_82737_E() + partialTicks);
               GlStateManager.func_179126_j();
               GlStateManager.func_179143_c(515);
               GlStateManager.func_179132_a(false);
               GlStateManager.func_179129_p();
               GlStateManager.func_179140_f();
               GlStateManager.func_179147_l();
               GlStateManager.func_187428_a(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA, SourceFactor.ONE, DestFactor.ZERO);
               GlStateManager.func_179090_x();
               Tessellator tessellator = Tessellator.func_178181_a();
               BufferBuilder buffer = tessellator.func_178180_c();

               for(int shell = 7; shell >= 0; --shell) {
                  float shellProgress = (float)shell / 7.0F;
                  double radius = lerp(nearRadius, farRadius, (double)shellProgress);
                  float shellAlpha = baseAlpha * (0.55F + shellProgress * 0.45F);
                  shellAlpha = MathHelper.func_76131_a(shellAlpha, 0.0F, 0.22F);
                  buffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
                  renderShell(buffer, radius, shell, time, red, green, blue, shellAlpha);
                  tessellator.func_78381_a();
               }

               GlStateManager.func_179098_w();
               GlStateManager.func_179084_k();
               GlStateManager.func_179145_e();
               GlStateManager.func_179089_o();
               GlStateManager.func_179132_a(true);
               GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
            }
         }
      }
   }

   private static void renderShell(BufferBuilder buffer, double radius, int shellIndex, double time, float red, float green, float blue, float alpha) {
      for(int latitude = 0; latitude < 14; ++latitude) {
         double latitude0 = (-Math.PI / 2D) + Math.PI * (double)latitude / (double)14.0F;
         double latitude1 = (-Math.PI / 2D) + Math.PI * (double)(latitude + 1) / (double)14.0F;

         for(int longitude = 0; longitude < 32; ++longitude) {
            double longitude0 = (Math.PI * 2D) * (double)longitude / (double)32.0F;
            double longitude1 = (Math.PI * 2D) * (double)(longitude + 1) / (double)32.0F;
            addShellVertex(buffer, radius, longitude0, latitude0, shellIndex, time, red, green, blue, alpha);
            addShellVertex(buffer, radius, longitude1, latitude0, shellIndex, time, red, green, blue, alpha);
            addShellVertex(buffer, radius, longitude1, latitude1, shellIndex, time, red, green, blue, alpha);
            addShellVertex(buffer, radius, longitude0, latitude1, shellIndex, time, red, green, blue, alpha);
         }
      }

   }

   private static void addShellVertex(BufferBuilder buffer, double radius, double longitude, double latitude, int shellIndex, double time, float red, float green, float blue, float alpha) {
      double waveA = Math.sin(longitude * (double)3.0F + time * 0.01 + (double)shellIndex * 1.73);
      double waveB = Math.cos(latitude * (double)4.0F - time * 0.006 + (double)shellIndex * 0.91);
      double deformation = (double)1.0F + waveA * waveB * 0.018;
      double actualRadius = radius * deformation;
      double cosLatitude = Math.cos(latitude);
      double x = Math.cos(longitude) * cosLatitude * actualRadius;
      double y = Math.sin(latitude) * actualRadius;
      double z = Math.sin(longitude) * cosLatitude * actualRadius;
      buffer.func_181662_b(x, y, z).func_181666_a(red, green, blue, alpha).func_181675_d();
   }

   private static boolean isShaderPackActive() {
      if (!shaderLookupAttempted) {
         shaderLookupAttempted = true;

         try {
            Class<?> shadersClass = Class.forName("net.optifine.shaders.Shaders", false, SRPBlizzardFogRenderer.class.getClassLoader());
            currentShaderNameField = shadersClass.getDeclaredField("currentShaderName");
            currentShaderNameField.setAccessible(true);
         } catch (Throwable var3) {
            currentShaderNameField = null;
         }
      }

      if (currentShaderNameField == null) {
         return false;
      } else {
         try {
            Object value = currentShaderNameField.get((Object)null);
            if (!(value instanceof String)) {
               return false;
            } else {
               String shaderName = ((String)value).trim();
               if (shaderName.isEmpty()) {
                  return false;
               } else {
                  return !"OFF".equalsIgnoreCase(shaderName);
               }
            }
         } catch (Throwable var2) {
            return false;
         }
      }
   }

   private static float smoothStep(float value) {
      value = MathHelper.func_76131_a(value, 0.0F, 1.0F);
      return value * value * (3.0F - 2.0F * value);
   }

   private static float lerp(float from, float to, float amount) {
      return from + (to - from) * amount;
   }

   private static double lerp(double from, double to, double amount) {
      return from + (to - from) * amount;
   }
}
