package com.dhanantry.scapeandrunparasites.init;

import com.dhanantry.scapeandrunparasites.util.config.SRPConfigWorld;
import com.dhanantry.scapeandrunparasites.world.biome.BiomeInfestedPlain;
import com.dhanantry.scapeandrunparasites.world.biome.BiomeParasite;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.common.BiomeManager;
import net.minecraftforge.common.BiomeDictionary.Type;
import net.minecraftforge.common.BiomeManager.BiomeType;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class SRPBiomes {
   public static final BiomeParasite biomeInfested = new BiomeInfestedPlain();

   private static void register(RegistryEvent.Register<Biome> event, Biome biome, BiomeManager.BiomeType type, String name, int weight, BiomeDictionary.Type... biomeDictTypes) {
      biome.setRegistryName(new ResourceLocation("srparasites", name));
      event.getRegistry().register(biome);

      for(BiomeDictionary.Type biomeDictType : biomeDictTypes) {
         BiomeDictionary.addTypes(biome, new BiomeDictionary.Type[]{biomeDictType});
      }

      BiomeManager.addBiome(type, new BiomeManager.BiomeEntry(biome, weight));
   }

   public static void clearMobSpawnList() {
      biomeInfested.mobListClear();
   }

   @EventBusSubscriber(
      modid = "srparasites"
   )
   public static class RegistrationHandler {
      @SubscribeEvent
      public static void onEvent(RegistryEvent.Register<Biome> event) {
         if (SRPConfigWorld.biomeRegster) {
            SRPBiomes.register(event, SRPBiomes.biomeInfested, BiomeType.COOL, "biome_parasite", SRPConfigWorld.biomeweight, Type.SPOOKY);
         }

      }
   }
}
