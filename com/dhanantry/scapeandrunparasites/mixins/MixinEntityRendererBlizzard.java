package com.dhanantry.scapeandrunparasites.mixins;

import com.dhanantry.scapeandrunparasites.client.weather.SRPBlizzardClient;
import com.dhanantry.scapeandrunparasites.client.weather.SRPBlizzardFogRenderer;
import com.dhanantry.scapeandrunparasites.client.weather.SRPBlizzardRenderer;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.GlStateManager.FogMode;
import net.minecraft.entity.Entity;
import net.minecraft.world.biome.Biome;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({EntityRenderer.class})
public abstract class MixinEntityRendererBlizzard {
   @Inject(
      method = {"renderRainSnow(F)V"},
      at = {@At("RETURN")}
   )
   private void srp$renderBlizzard(float partialTicks, CallbackInfo ci) {
      float intensity = SRPBlizzardClient.getIntensity(partialTicks);
      if (!(intensity <= 0.001F)) {
         Minecraft mc = Minecraft.func_71410_x();
         SRPBlizzardFogRenderer.render(mc, partialTicks, intensity);
         SRPBlizzardRenderer.render(mc, partialTicks, intensity);
      }
   }

   @Inject(
      method = {"setupFog(IF)V"},
      at = {@At("TAIL")}
   )
   private void srp$setupBlizzardFog(int startCoords, float partialTicks, CallbackInfo ci) {
      float intensity = SRPBlizzardClient.getIntensity(partialTicks);
      if (!(intensity <= 0.001F)) {
         Minecraft mc = Minecraft.func_71410_x();
         Entity camera = mc.func_175606_aa();
         if (camera != null) {
            if (!camera.func_70055_a(Material.field_151586_h) && !camera.func_70055_a(Material.field_151587_i)) {
               float fogEnd = 72.0F - intensity * 56.0F;
               float fogStart = fogEnd * 0.08F;
               GlStateManager.func_187430_a(FogMode.LINEAR);
               GlStateManager.func_179102_b(fogStart);
               GlStateManager.func_179153_c(fogEnd);
            }
         }
      }
   }

   @Redirect(
      method = {"renderRainSnow(F)V"},
      at = @At(
   value = "INVOKE",
   target = "Lnet/minecraft/world/biome/Biome;canRain()Z"
),
      require = 0
   )
   private boolean srp$disableVanillaRain(Biome biome) {
      return SRPBlizzardClient.getIntensity(1.0F) > 0.001F ? false : biome.func_76738_d();
   }

   @Redirect(
      method = {"renderRainSnow(F)V"},
      at = @At(
   value = "INVOKE",
   target = "Lnet/minecraft/world/biome/Biome;getEnableSnow()Z"
),
      require = 0
   )
   private boolean srp$disableVanillaSnow(Biome biome) {
      return SRPBlizzardClient.getIntensity(1.0F) > 0.001F ? false : biome.func_76746_c();
   }

   private static float lerp(float from, float to, float amount) {
      return from + (to - from) * amount;
   }
}
