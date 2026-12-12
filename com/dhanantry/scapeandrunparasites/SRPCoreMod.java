package com.dhanantry.scapeandrunparasites;

import com.llamalad7.mixinextras.MixinExtrasBootstrap;
import java.util.Map;
import net.minecraftforge.fml.relauncher.IFMLLoadingPlugin;
import net.minecraftforge.fml.relauncher.IFMLLoadingPlugin.MCVersion;
import org.spongepowered.asm.launch.MixinBootstrap;
import org.spongepowered.asm.mixin.Mixins;

@MCVersion("1.12.2")
public class SRPCoreMod implements IFMLLoadingPlugin {
   public SRPCoreMod() {
      MixinBootstrap.init();
      MixinExtrasBootstrap.init();
      Mixins.addConfiguration("mixins.srparasites.json");
   }

   public String[] getASMTransformerClass() {
      return new String[0];
   }

   public String getModContainerClass() {
      return null;
   }

   public String getSetupClass() {
      return null;
   }

   public void injectData(Map<String, Object> data) {
   }

   public String getAccessTransformerClass() {
      return null;
   }
}
