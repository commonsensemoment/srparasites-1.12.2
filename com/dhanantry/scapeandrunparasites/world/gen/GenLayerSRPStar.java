package com.dhanantry.scapeandrunparasites.world.gen;

import com.dhanantry.scapeandrunparasites.world.SRPWorldEntitySpawner;
import net.minecraft.init.Biomes;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.IntCache;

public class GenLayerSRPStar extends GenLayer {
   private static final int[] COLD_BIOMES;
   private static final int[] WARM_BIOMES;

   public GenLayerSRPStar(long seed, GenLayer parent) {
      super(seed);
      this.field_75909_a = parent;
   }

   public int[] func_75904_a(int areaX, int areaY, int areaWidth, int areaHeight) {
      int[] input = this.field_75909_a.func_75904_a(areaX, areaY, areaWidth, areaHeight);
      int[] output = IntCache.func_76445_a(areaWidth * areaHeight);
      int starType = SRPWorldEntitySpawner.starType;

      for(int z = 0; z < areaHeight; ++z) {
         for(int x = 0; x < areaWidth; ++x) {
            int index = x + z * areaWidth;
            int biomeId = input[index];
            this.func_75903_a((long)(x + areaX), (long)(z + areaY));
            if (starType == 1) {
               output[index] = this.getColdBiome(biomeId);
            } else if (starType == 2) {
               output[index] = this.getWarmBiome(biomeId);
            } else {
               output[index] = biomeId;
            }
         }
      }

      return output;
   }

   private int getColdBiome(int biomeId) {
      if (biomeId == Biome.func_185362_a(Biomes.field_76781_i)) {
         return Biome.func_185362_a(Biomes.field_76777_m);
      } else if (biomeId != Biome.func_185362_a(Biomes.field_76771_b) && biomeId != Biome.func_185362_a(Biomes.field_150575_M)) {
         return biomeId != Biome.func_185362_a(Biomes.field_76787_r) && biomeId != Biome.func_185362_a(Biomes.field_150576_N) ? COLD_BIOMES[this.func_75902_a(COLD_BIOMES.length)] : Biome.func_185362_a(Biomes.field_150577_O);
      } else {
         return Biome.func_185362_a(Biomes.field_76776_l);
      }
   }

   private int getWarmBiome(int biomeId) {
      if (biomeId == Biome.func_185362_a(Biomes.field_76781_i)) {
         return this.func_75902_a(18) == 0 ? Biome.func_185362_a(Biomes.field_76781_i) : WARM_BIOMES[this.func_75902_a(WARM_BIOMES.length)];
      } else if (biomeId != Biome.func_185362_a(Biomes.field_76771_b) && biomeId != Biome.func_185362_a(Biomes.field_150575_M) && biomeId != Biome.func_185362_a(Biomes.field_76776_l)) {
         return biomeId != Biome.func_185362_a(Biomes.field_76787_r) && biomeId != Biome.func_185362_a(Biomes.field_150577_O) ? WARM_BIOMES[this.func_75902_a(WARM_BIOMES.length)] : Biome.func_185362_a(Biomes.field_150576_N);
      } else {
         return this.func_75902_a(3) == 0 ? Biome.func_185362_a(Biomes.field_150576_N) : WARM_BIOMES[this.func_75902_a(WARM_BIOMES.length)];
      }
   }

   static {
      COLD_BIOMES = new int[]{Biome.func_185362_a(Biomes.field_76774_n), Biome.func_185362_a(Biomes.field_76775_o), Biome.func_185362_a(Biomes.field_150584_S), Biome.func_185362_a(Biomes.field_150579_T), Biome.func_185362_a(Biomes.field_76768_g), Biome.func_185362_a(Biomes.field_76784_u)};
      WARM_BIOMES = new int[]{Biome.func_185362_a(Biomes.field_76769_d), Biome.func_185362_a(Biomes.field_76786_s), Biome.func_185362_a(Biomes.field_150588_X), Biome.func_185362_a(Biomes.field_150587_Y), Biome.func_185362_a(Biomes.field_150589_Z), Biome.func_185362_a(Biomes.field_150607_aa), Biome.func_185362_a(Biomes.field_150608_ab), Biome.func_185362_a(Biomes.field_76770_e), Biome.func_185362_a(Biomes.field_150580_W), Biome.func_185362_a(Biomes.field_150576_N)};
   }
}
