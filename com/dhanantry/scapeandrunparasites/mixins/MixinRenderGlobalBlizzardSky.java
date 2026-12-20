package com.dhanantry.scapeandrunparasites.mixins;

import com.dhanantry.scapeandrunparasites.client.weather.SRPBlizzardClient;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.world.WorldProvider;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({RenderGlobal.class})
public abstract class MixinRenderGlobalBlizzardSky {
   @Redirect(
      method = {"renderSky(FI)V"},
      at = @At(
   value = "INVOKE",
   target = "Lnet/minecraft/world/WorldProvider;calcSunriseSunsetColors(FF)[F"
)
   )
   private float[] srp$hideSunriseSunset(WorldProvider provider, float celestialAngle, float partialTicks) {
      return SRPBlizzardClient.getIntensity(partialTicks) > 0.001F ? null : provider.func_76560_a(celestialAngle, partialTicks);
   }
}
