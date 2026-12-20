package com.dhanantry.scapeandrunparasites.world.star;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.world.storage.MapStorage;
import net.minecraft.world.storage.WorldSavedData;

public class SRPStarWorldData extends WorldSavedData {
   private static final String DATA_NAME = "srp_star_world_data";
   private int starType = 0;
   private boolean mushroomTreesEnabled = false;
   private boolean fracturedTerrainEnabled = false;

   public SRPStarWorldData() {
      super("srp_star_world_data");
   }

   public SRPStarWorldData(String name) {
      super(name);
   }

   public static SRPStarWorldData get(World world) {
      MapStorage storage = world.getPerWorldStorage();
      SRPStarWorldData data = (SRPStarWorldData)storage.func_75742_a(SRPStarWorldData.class, "srp_star_world_data");
      if (data == null) {
         data = new SRPStarWorldData();
         storage.func_75745_a("srp_star_world_data", data);
         data.func_76185_a();
      }

      return data;
   }

   public int getStarType() {
      return this.starType;
   }

   public void setStarType(int starType) {
      if (starType < 0 || starType > 2) {
         starType = 0;
      }

      boolean changed = this.starType != starType;
      this.starType = starType;
      if (this.starType != 1 && this.fracturedTerrainEnabled) {
         this.fracturedTerrainEnabled = false;
         changed = true;
      }

      if (changed) {
         this.func_76185_a();
      }

   }

   public boolean isMushroomTreesEnabled() {
      return this.mushroomTreesEnabled;
   }

   public void setMushroomTreesEnabled(boolean enabled) {
      if (this.mushroomTreesEnabled != enabled) {
         this.mushroomTreesEnabled = enabled;
         this.func_76185_a();
      }

   }

   public boolean isFracturedTerrainEnabled() {
      return this.starType == 1 && this.fracturedTerrainEnabled;
   }

   public void setFracturedTerrainEnabled(boolean enabled) {
      boolean allowed = this.starType == 1 && enabled;
      if (this.fracturedTerrainEnabled != allowed) {
         this.fracturedTerrainEnabled = allowed;
         this.func_76185_a();
      }

   }

   public void func_76184_a(NBTTagCompound nbt) {
      this.starType = nbt.func_74762_e("StarType");
      if (this.starType < 0 || this.starType > 2) {
         this.starType = 0;
      }

      this.mushroomTreesEnabled = nbt.func_74764_b("MushroomTrees") && nbt.func_74767_n("MushroomTrees");
      this.fracturedTerrainEnabled = this.starType == 1 && nbt.func_74764_b("FracturedTerrain") && nbt.func_74767_n("FracturedTerrain");
   }

   public NBTTagCompound func_189551_b(NBTTagCompound compound) {
      compound.func_74768_a("StarType", this.starType);
      compound.func_74757_a("MushroomTrees", this.mushroomTreesEnabled);
      compound.func_74757_a("FracturedTerrain", this.fracturedTerrainEnabled);
      return compound;
   }
}
