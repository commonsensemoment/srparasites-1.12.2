package com.dhanantry.scapeandrunparasites.world;

import com.dhanantry.scapeandrunparasites.SRPMain;
import com.dhanantry.scapeandrunparasites.init.SRPBlocks;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigWorld;
import java.util.ArrayList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.storage.MapStorage;
import net.minecraft.world.storage.WorldSavedData;
import org.apache.logging.log4j.Level;

public class SRPWorldData extends WorldSavedData {
   private static final String DATA_NAME = "srparasites_data";
   private static SRPWorldData instance;
   private int currentVenkrol;
   private ArrayList<Integer> nodeX = new ArrayList();
   private ArrayList<Integer> nodeY = new ArrayList();
   private ArrayList<Integer> nodeZ = new ArrayList();
   private ArrayList<Integer> nodeA = new ArrayList();
   private ArrayList<Integer> colonyX = new ArrayList();
   private ArrayList<Integer> colonyY = new ArrayList();
   private ArrayList<Integer> colonyZ = new ArrayList();
   private ArrayList<Integer> colonyA = new ArrayList();
   private ArrayList<Integer> resistanceI = new ArrayList();
   private ArrayList<String> resistanceS = new ArrayList();

   public SRPWorldData() {
      super("srparasites_data");
   }

   public SRPWorldData(String name) {
      super(name);
   }

   public static SRPWorldData get(World world) {
      MapStorage storage = world.getPerWorldStorage();
      instance = (SRPWorldData)storage.func_75742_a(SRPWorldData.class, "srparasites_data");
      if (instance == null) {
         instance = create(world, storage);
      }

      return instance;
   }

   private static SRPWorldData create(World world, MapStorage storage) {
      instance = new SRPWorldData();
      storage.func_75745_a("srparasites_data", instance);
      int currentDim = world.field_73011_w.getDimension();
      return instance;
   }

   public void resetInstance(World world) {
      MapStorage storage = world.getPerWorldStorage();
      instance = create(world, storage);
   }

   public void func_76184_a(NBTTagCompound compound) {
      if (compound.func_74764_b("srpcurrentbeckons")) {
         this.currentVenkrol = compound.func_74762_e("srpcurrentbeckons");
      }

      if (compound.func_74764_b("srpnodescoordsx")) {
         NBTTagList tagListX = compound.func_150295_c("srpnodescoordsx", 10);
         NBTTagList tagListY = compound.func_150295_c("srpnodescoordsy", 10);
         NBTTagList tagListZ = compound.func_150295_c("srpnodescoordsz", 10);
         NBTTagList tagListA = compound.func_150295_c("srpnodesages", 10);
         if (tagListX.func_74745_c() == tagListY.func_74745_c() && tagListX.func_74745_c() == tagListZ.func_74745_c() && tagListX.func_74745_c() == tagListA.func_74745_c()) {
            for(int i = 0; i < tagListX.func_74745_c(); ++i) {
               NBTTagCompound tagX = tagListX.func_150305_b(i);
               int coordx = tagX.func_74762_e("nodex" + i);
               this.nodeX.add(i, coordx);
               NBTTagCompound tagY = tagListY.func_150305_b(i);
               int coordy = tagY.func_74762_e("nodey" + i);
               this.nodeY.add(i, coordy);
               NBTTagCompound tagZ = tagListZ.func_150305_b(i);
               int coordz = tagZ.func_74762_e("nodez" + i);
               this.nodeZ.add(i, coordz);
               NBTTagCompound tagA = tagListA.func_150305_b(i);
               int age = tagA.func_74762_e("nodea" + i);
               this.nodeA.add(i, age);
            }
         } else {
            SRPMain.logger.log(Level.ERROR, "Problem while reading nodes coords");
         }
      }

      if (compound.func_74764_b("srpcoloniescoordsx")) {
         NBTTagList tagListX = compound.func_150295_c("srpcoloniescoordsx", 10);
         NBTTagList tagListY = compound.func_150295_c("srpcoloniescoordsy", 10);
         NBTTagList tagListZ = compound.func_150295_c("srpcoloniescoordsz", 10);
         NBTTagList tagListA = compound.func_150295_c("srpcoloniesages", 10);
         if (tagListX.func_74745_c() == tagListY.func_74745_c() && tagListX.func_74745_c() == tagListZ.func_74745_c() && tagListX.func_74745_c() == tagListA.func_74745_c()) {
            for(int i = 0; i < tagListX.func_74745_c(); ++i) {
               NBTTagCompound tagX = tagListX.func_150305_b(i);
               int coordx = tagX.func_74762_e("colonyx" + i);
               this.colonyX.add(i, coordx);
               NBTTagCompound tagY = tagListY.func_150305_b(i);
               int coordy = tagY.func_74762_e("colonyy" + i);
               this.colonyY.add(i, coordy);
               NBTTagCompound tagZ = tagListZ.func_150305_b(i);
               int coordz = tagZ.func_74762_e("colonyz" + i);
               this.colonyZ.add(i, coordz);
               NBTTagCompound tagA = tagListA.func_150305_b(i);
               int age = tagA.func_74762_e("colonya" + i);
               this.colonyA.add(i, age);
            }
         } else {
            SRPMain.logger.log(Level.ERROR, "Problem while reading colonies coords");
         }
      }

      if (compound.func_74764_b("srpcolonyresistances")) {
         NBTTagList tagListX = compound.func_150295_c("srpcolonyresistancei", 10);
         NBTTagList tagListY = compound.func_150295_c("srpcolonyresistances", 10);
         if (tagListX.func_74745_c() != tagListY.func_74745_c()) {
            SRPMain.logger.log(Level.ERROR, "Problem while reading resistance");
         } else {
            for(int i = 0; i < tagListX.func_74745_c(); ++i) {
               NBTTagCompound tagX = tagListX.func_150305_b(i);
               int coordx = tagX.func_74762_e("resistance" + i);
               this.resistanceI.add(i, coordx);
               NBTTagCompound tagY = tagListY.func_150305_b(i);
               String coordy = tagY.func_74779_i("resistance" + i);
               this.resistanceS.add(i, coordy);
            }
         }
      }

   }

   public NBTTagCompound func_189551_b(NBTTagCompound compound) {
      compound.func_74768_a("srpcurrentbeckons", this.currentVenkrol);
      if (this.nodeX.size() == this.nodeY.size() && this.nodeX.size() == this.nodeZ.size() && this.nodeX.size() == this.nodeA.size()) {
         NBTTagList tagListX = new NBTTagList();
         NBTTagList tagListY = new NBTTagList();
         NBTTagList tagListZ = new NBTTagList();
         NBTTagList tagListA = new NBTTagList();

         for(int i = 0; i < this.nodeX.size(); ++i) {
            int coordx = (Integer)this.nodeX.get(i);
            int coordy = (Integer)this.nodeY.get(i);
            int coordz = (Integer)this.nodeZ.get(i);
            int age = (Integer)this.nodeA.get(i);
            NBTTagCompound tagX = new NBTTagCompound();
            tagX.func_74768_a("nodex" + i, coordx);
            tagListX.func_74742_a(tagX);
            NBTTagCompound tagY = new NBTTagCompound();
            tagY.func_74768_a("nodey" + i, coordy);
            tagListY.func_74742_a(tagY);
            NBTTagCompound tagZ = new NBTTagCompound();
            tagZ.func_74768_a("nodez" + i, coordz);
            tagListZ.func_74742_a(tagZ);
            NBTTagCompound tagA = new NBTTagCompound();
            tagA.func_74768_a("nodea" + i, age);
            tagListA.func_74742_a(tagA);
         }

         compound.func_74782_a("srpnodescoordsx", tagListX);
         compound.func_74782_a("srpnodescoordsy", tagListY);
         compound.func_74782_a("srpnodescoordsz", tagListZ);
         compound.func_74782_a("srpnodesages", tagListA);
      } else {
         SRPMain.logger.log(Level.ERROR, "Problem while writing nodes coords");
      }

      if (this.colonyX.size() == this.colonyY.size() && this.colonyX.size() == this.colonyZ.size() && this.colonyX.size() == this.colonyA.size()) {
         NBTTagList tagListX = new NBTTagList();
         NBTTagList tagListY = new NBTTagList();
         NBTTagList tagListZ = new NBTTagList();
         NBTTagList tagListA = new NBTTagList();

         for(int i = 0; i < this.colonyX.size(); ++i) {
            int coordx = (Integer)this.colonyX.get(i);
            int coordy = (Integer)this.colonyY.get(i);
            int coordz = (Integer)this.colonyZ.get(i);
            int age = (Integer)this.colonyA.get(i);
            NBTTagCompound tagX = new NBTTagCompound();
            tagX.func_74768_a("colonyx" + i, coordx);
            tagListX.func_74742_a(tagX);
            NBTTagCompound tagY = new NBTTagCompound();
            tagY.func_74768_a("colonyy" + i, coordy);
            tagListY.func_74742_a(tagY);
            NBTTagCompound tagZ = new NBTTagCompound();
            tagZ.func_74768_a("colonyz" + i, coordz);
            tagListZ.func_74742_a(tagZ);
            NBTTagCompound tagA = new NBTTagCompound();
            tagA.func_74768_a("colonya" + i, age);
            tagListA.func_74742_a(tagA);
         }

         compound.func_74782_a("srpcoloniescoordsx", tagListX);
         compound.func_74782_a("srpcoloniescoordsy", tagListY);
         compound.func_74782_a("srpcoloniescoordsz", tagListZ);
         compound.func_74782_a("srpcoloniesages", tagListA);
      } else {
         SRPMain.logger.log(Level.ERROR, "Problem while writing colonies coords");
      }

      if (this.resistanceI.size() != this.resistanceS.size()) {
         SRPMain.logger.log(Level.ERROR, "Problem while writing resistance");
      } else {
         NBTTagList tagListX = new NBTTagList();
         NBTTagList tagListY = new NBTTagList();

         for(int i = 0; i < this.resistanceI.size(); ++i) {
            int coordx = (Integer)this.resistanceI.get(i);
            String coordy = (String)this.resistanceS.get(i);
            NBTTagCompound tagX = new NBTTagCompound();
            tagX.func_74768_a("resistance" + i, coordx);
            tagListX.func_74742_a(tagX);
            NBTTagCompound tagY = new NBTTagCompound();
            tagY.func_74778_a("resistance" + i, coordy);
            tagListY.func_74742_a(tagY);
         }

         compound.func_74782_a("srpcolonyresistancei", tagListX);
         compound.func_74782_a("srpcolonyresistances", tagListY);
      }

      return compound;
   }

   public void setCurrentV(int in) {
      this.currentVenkrol += in;
      this.func_76185_a();
   }

   public int getCurrentV() {
      return this.currentVenkrol;
   }

   private double getDistanceSQ(double rootx, double rooty, double rootz, double standingx, double standingy, double standingz) {
      double d0 = rootx - standingx;
      double d1 = rooty - standingy;
      double d2 = rootz - standingz;
      return d0 * d0 + d1 * d1 + d2 * d2;
   }

   public void clearNodeList() {
      this.nodeX = new ArrayList();
      this.nodeY = new ArrayList();
      this.nodeZ = new ArrayList();
      this.nodeA = new ArrayList();
      this.func_76185_a();
   }

   public ArrayList<Integer> getNodes(String i) {
      if (i.equals("x")) {
         return this.nodeX;
      } else if (i.equals("y")) {
         return this.nodeY;
      } else if (i.equals("z")) {
         return this.nodeZ;
      } else {
         return i.equals("a") ? this.nodeA : null;
      }
   }

   public int setNode(int x, int y, int z) {
      if (!this.canNodeBeMade(new BlockPos(x, y, z))) {
         return 8;
      } else if (this.nodeX.size() >= SRPConfigWorld.maximumNumberNodes) {
         return 9;
      } else {
         int canAdd = 1;

         for(int i = 0; i < this.nodeX.size(); ++i) {
            if ((Integer)this.nodeX.get(i) == x && (Integer)this.nodeY.get(i) == y && (Integer)this.nodeZ.get(i) == z) {
               if ((Integer)this.nodeA.get(i) != 1) {
                  this.removeNode(x, y, z);
                  this.setNode(x, y, z);
               }

               canAdd = 10;
            }
         }

         if (canAdd == 1) {
            this.nodeX.add(x);
            this.nodeY.add(y);
            this.nodeZ.add(z);
            this.nodeA.add(1);
            this.func_76185_a();
         }

         return canAdd;
      }
   }

   public boolean canNodeBeMade(BlockPos pos) {
      int distance = SRPConfigWorld.minimumDistanceBetweenNodes * SRPConfigWorld.minimumDistanceBetweenNodes;

      for(int i = 0; i < this.nodeX.size(); ++i) {
         double distanceSQ = this.getDistanceSQ((double)(Integer)this.nodeX.get(i), (double)(Integer)this.nodeY.get(i), (double)(Integer)this.nodeZ.get(i), (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p());
         if (distanceSQ <= (double)distance) {
            return false;
         }
      }

      return true;
   }

   public boolean removeNode(int x, int y, int z) {
      for(int i = 0; i < this.nodeX.size(); ++i) {
         if ((Integer)this.nodeX.get(i) == x && (Integer)this.nodeY.get(i) == y && (Integer)this.nodeZ.get(i) == z) {
            this.nodeX.remove(i);
            this.nodeY.remove(i);
            this.nodeZ.remove(i);
            this.nodeA.remove(i);
            this.func_76185_a();
            return true;
         }
      }

      return false;
   }

   public int isInRangeOfHeart(BlockPos pos, double distance) {
      ++distance;

      for(int i = 0; i < this.nodeX.size(); ++i) {
         double distanceSQ = this.getDistanceSQ((double)(Integer)this.nodeX.get(i), (double)(Integer)this.nodeY.get(i), (double)(Integer)this.nodeZ.get(i), (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p());
         if (distanceSQ < distance * distance) {
            return (int)distanceSQ;
         }
      }

      return -1;
   }

   public int nearestHeartAge(BlockPos pos, boolean spread, int currentDay) {
      int heart = -1;
      double distance = (double)-1.0F;

      for(int i = 0; i < this.nodeX.size(); ++i) {
         double distanceSQ = this.getDistanceSQ((double)(Integer)this.nodeX.get(i), (double)(Integer)this.nodeY.get(i), (double)(Integer)this.nodeZ.get(i), (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p());
         int ageDistance = this.convertDayToAgeNode(currentDay, (Integer)this.nodeA.get(i));
         if (spread) {
            ageDistance = this.getDistanceSpreadByAge(ageDistance, true);
         } else {
            ageDistance = this.getDistanceEffectByAge(ageDistance, true);
         }

         if (distanceSQ <= (double)ageDistance) {
            if (distance == (double)-1.0F) {
               heart = ageDistance;
               distance = distanceSQ;
            } else if (distance <= distanceSQ) {
               heart = ageDistance;
               distance = distanceSQ;
            }
         }
      }

      return heart;
   }

   public BlockPos nearestHeartAgePosition(BlockPos pos, int currentDay) {
      BlockPos heart = null;
      double distance = (double)-1.0F;

      for(int i = 0; i < this.nodeX.size(); ++i) {
         double distanceSQ = this.getDistanceSQ((double)(Integer)this.nodeX.get(i), (double)(Integer)this.nodeY.get(i), (double)(Integer)this.nodeZ.get(i), (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p());
         int ageDistance = this.convertDayToAgeNode(currentDay, (Integer)this.nodeA.get(i));
         ageDistance = this.getDistanceEffectByAge(ageDistance, true);
         if (distanceSQ <= (double)ageDistance) {
            if (distance == (double)-1.0F) {
               heart = new BlockPos((Integer)this.nodeX.get(i), (Integer)this.nodeY.get(i), (Integer)this.nodeZ.get(i));
               distance = distanceSQ;
            } else if (distance <= distanceSQ) {
               heart = new BlockPos((Integer)this.nodeX.get(i), (Integer)this.nodeY.get(i), (Integer)this.nodeZ.get(i));
               distance = distanceSQ;
            }
         }
      }

      return heart;
   }

   private int convertDayToAgeNode(int currentDay, int nodeBirthday) {
      if (nodeBirthday >= SRPConfigWorld.timeNeedeToNodeThree) {
         return 3;
      } else {
         return nodeBirthday >= SRPConfigWorld.timeNeedeToNodeTwo ? 2 : 1;
      }
   }

   public int getDistanceSpreadByAge(int age, boolean sq) {
      switch (age) {
         case 1:
            if (sq) {
               return SRPConfigWorld.nodeRangeSpreadOne * SRPConfigWorld.nodeRangeSpreadOne;
            }

            return SRPConfigWorld.nodeRangeSpreadOne;
         case 2:
            if (sq) {
               return SRPConfigWorld.nodeRangeSpreadTwo * SRPConfigWorld.nodeRangeSpreadTwo;
            }

            return SRPConfigWorld.nodeRangeSpreadTwo;
         case 3:
            if (sq) {
               return SRPConfigWorld.nodeRangeSpreadThree * SRPConfigWorld.nodeRangeSpreadThree;
            }

            return SRPConfigWorld.nodeRangeSpreadThree;
         default:
            return -1;
      }
   }

   public int getDistanceEffectByAge(int age, boolean sq) {
      switch (age) {
         case 1:
            if (sq) {
               return SRPConfigWorld.nodeRangeEffectsOne * SRPConfigWorld.nodeRangeEffectsOne;
            }

            return SRPConfigWorld.nodeRangeEffectsOne;
         case 2:
            if (sq) {
               return SRPConfigWorld.nodeRangeEffectsTwo * SRPConfigWorld.nodeRangeEffectsTwo;
            }

            return SRPConfigWorld.nodeRangeEffectsTwo;
         case 3:
            if (sq) {
               return SRPConfigWorld.nodeRangeEffectsThree * SRPConfigWorld.nodeRangeEffectsThree;
            }

            return SRPConfigWorld.nodeRangeEffectsThree;
         default:
            return -1;
      }
   }

   public void checkHeartExistance(World worldIn) {
      for(int i = 0; i < this.nodeX.size(); ++i) {
         BlockPos pos = new BlockPos((Integer)this.nodeX.get(i), (Integer)this.nodeY.get(i), (Integer)this.nodeZ.get(i));
         if (worldIn.func_175697_a(pos, 3)) {
            if (worldIn.func_180495_p(pos).func_177230_c() != SRPBlocks.BiomeHeart) {
               this.removeNode((Integer)this.nodeX.get(i), (Integer)this.nodeY.get(i), (Integer)this.nodeZ.get(i));
            } else {
               int in = (Integer)this.nodeA.get(i) + 1;
               this.nodeA.set(i, in);
            }
         }
      }

   }

   public int getHeartPocition(BlockPos pos, int currentDay) {
      for(int i = 0; i < this.nodeX.size(); ++i) {
         if ((Integer)this.nodeX.get(i) == pos.func_177958_n() && (Integer)this.nodeY.get(i) == pos.func_177956_o() && (Integer)this.nodeZ.get(i) == pos.func_177952_p()) {
            return this.convertDayToAgeNode(currentDay, (Integer)this.nodeA.get(i));
         }
      }

      return -1;
   }

   public int totalNodePoints(int currentDay) {
      int points = 0;

      for(int i = 0; i < this.nodeX.size(); ++i) {
         int age = this.convertDayToAgeNode(currentDay, (Integer)this.nodeA.get(i));
         points += age;
      }

      return points;
   }

   public void clearColonyList() {
      this.colonyX = new ArrayList();
      this.colonyY = new ArrayList();
      this.colonyZ = new ArrayList();
      this.colonyA = new ArrayList();
      this.func_76185_a();
   }

   public ArrayList<Integer> getColonies(String i) {
      if (i.equals("x")) {
         return this.colonyX;
      } else if (i.equals("y")) {
         return this.colonyY;
      } else if (i.equals("z")) {
         return this.colonyZ;
      } else {
         return i.equals("a") ? this.colonyA : null;
      }
   }

   public int setColony(int x, int y, int z) {
      if (!this.canColonyBeMade(new BlockPos(x, y, z))) {
         return 6;
      } else if (this.colonyX.size() >= SRPConfigWorld.maximumNumberColonies) {
         return 7;
      } else {
         int canAdd = 1;

         for(int i = 0; i < this.colonyX.size(); ++i) {
            if ((Integer)this.colonyX.get(i) == x && (Integer)this.colonyY.get(i) == y && (Integer)this.colonyZ.get(i) == z) {
               if ((Integer)this.colonyA.get(i) != 1) {
                  this.removeColony(x, y, z);
                  this.setColony(x, y, z);
               }

               canAdd = 10;
            }
         }

         if (canAdd == 1) {
            this.colonyX.add(x);
            this.colonyY.add(y);
            this.colonyZ.add(z);
            this.colonyA.add(1);
            this.func_76185_a();
         }

         return canAdd;
      }
   }

   public boolean canColonyBeMade(BlockPos pos) {
      int distance = SRPConfigWorld.minimumDistanceBetweenColonies * SRPConfigWorld.minimumDistanceBetweenColonies;

      for(int i = 0; i < this.colonyX.size(); ++i) {
         double distanceSQ = this.getDistanceSQ((double)(Integer)this.colonyX.get(i), (double)(Integer)this.colonyY.get(i), (double)(Integer)this.colonyZ.get(i), (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p());
         if (distanceSQ <= (double)distance) {
            return false;
         }
      }

      return true;
   }

   public boolean removeColony(int x, int y, int z) {
      for(int i = 0; i < this.colonyX.size(); ++i) {
         if ((Integer)this.colonyX.get(i) == x && (Integer)this.colonyY.get(i) == y && (Integer)this.colonyZ.get(i) == z) {
            this.colonyX.remove(i);
            this.colonyY.remove(i);
            this.colonyZ.remove(i);
            this.colonyA.remove(i);
            this.func_76185_a();
            return true;
         }
      }

      return false;
   }

   public BlockPos nearestColonyPosition(BlockPos pos, boolean effect) {
      BlockPos posColony = null;
      double distance = (double)-1.0F;

      for(int i = 0; i < this.colonyX.size(); ++i) {
         double distanceSQ = this.getDistanceSQ((double)(Integer)this.colonyX.get(i), (double)(Integer)this.colonyY.get(i), (double)(Integer)this.colonyZ.get(i), (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p());
         int ageDistance = this.convertDayToPointsColony((Integer)this.colonyA.get(i));
         ageDistance = this.getColonyDistanceSpreadByPoints(ageDistance, true, effect);
         if (distanceSQ <= (double)ageDistance) {
            if (distance == (double)-1.0F) {
               posColony = new BlockPos((Integer)this.colonyX.get(i), (Integer)this.colonyY.get(i), (Integer)this.colonyZ.get(i));
               distance = distanceSQ;
            } else if (distance <= distanceSQ) {
               posColony = new BlockPos((Integer)this.colonyX.get(i), (Integer)this.colonyY.get(i), (Integer)this.colonyZ.get(i));
               distance = distanceSQ;
            }
         }
      }

      return posColony;
   }

   private int convertDayToPointsColony(int nodeBirthday) {
      return Math.min(nodeBirthday, SRPConfigWorld.colonyPointCap);
   }

   public int colonunumber() {
      return this.colonyA.size();
   }

   public int getColonyDistanceSpreadByPoints(int points, boolean sq, boolean effect) {
      if (effect) {
         int baseRange = SRPConfigWorld.colonyBaseEffectRadiusValue;
         int a = points / SRPConfigWorld.colonySpreadEffectPoint;
         int b = a * SRPConfigWorld.colonySpreadEffectValue + baseRange;
         return sq ? b * b : b;
      } else {
         int baseRange = SRPConfigWorld.colonyBaseRadiusValue;
         int a = points / SRPConfigWorld.colonySpreadPoint;
         int b = a * SRPConfigWorld.colonySpreadValue + baseRange;
         return sq ? b * b : b;
      }
   }

   public int getColonyDistanceSpreadByPosition(BlockPos pos, boolean sq) {
      int x = pos.func_177958_n();
      int y = pos.func_177956_o();
      int z = pos.func_177952_p();

      for(int i = 0; i < this.colonyX.size(); ++i) {
         if ((Integer)this.colonyX.get(i) == x && (Integer)this.colonyY.get(i) == y && (Integer)this.colonyZ.get(i) == z) {
            int ageDistance = this.convertDayToPointsColony((Integer)this.colonyA.get(i));
            ageDistance = this.getColonyDistanceSpreadByPoints(ageDistance, sq, false);
            return ageDistance;
         }
      }

      return 0;
   }

   public BlockPos isInRangeOfColony(BlockPos pos, double distance) {
      ++distance;

      for(int i = 0; i < this.nodeX.size(); ++i) {
         double distanceSQ = this.getDistanceSQ((double)(Integer)this.nodeX.get(i), (double)(Integer)this.nodeY.get(i), (double)(Integer)this.nodeZ.get(i), (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p());
         if (distanceSQ < distance * distance) {
            return new BlockPos((Integer)this.nodeX.get(i), (Integer)this.nodeY.get(i), (Integer)this.nodeZ.get(i));
         }
      }

      return null;
   }

   public int totalColonyPoints(int currentDay) {
      int points = 0;

      for(int i = 0; i < this.colonyX.size(); ++i) {
         int age = this.convertDayToPointsColony((Integer)this.colonyA.get(i));
         points += age;
      }

      return Math.min(points, SRPConfigWorld.colonyTotalPointCap);
   }

   public void checkColonyExistance(World worldIn) {
      for(int i = 0; i < this.colonyX.size(); ++i) {
         BlockPos pos = new BlockPos((Integer)this.colonyX.get(i), (Integer)this.colonyY.get(i), (Integer)this.colonyZ.get(i));
         if (worldIn.func_175697_a(pos, 3)) {
            if (worldIn.func_180495_p(pos).func_177230_c() != SRPBlocks.ColonyHeart) {
               this.removeColony((Integer)this.colonyX.get(i), (Integer)this.colonyY.get(i), (Integer)this.colonyZ.get(i));
            } else {
               int in = (Integer)this.colonyA.get(i) + 1;
               this.colonyA.set(i, in);
            }
         }
      }

   }

   public void addGlobalResistance(String damage) {
      boolean flag = true;

      for(int i = 0; i < this.resistanceS.size(); ++i) {
         if (((String)this.resistanceS.get(i)).equals(damage)) {
            int iiii = (Integer)this.resistanceI.get(i) + 1;
            this.resistanceI.set(i, iiii);
            flag = false;
            break;
         }
      }

      if (flag) {
         this.resistanceS.add(damage);
         this.resistanceI.add(1);
      }

      this.func_76185_a();
   }

   public String getMostCommonDamageS() {
      ArrayList<String> resistanceAAAS = this.resistanceS;
      ArrayList<Integer> resistanceAAAI = this.resistanceI;
      String atm = null;
      int times = 0;

      for(int i = 0; i < resistanceAAAI.size(); ++i) {
         if ((Integer)resistanceAAAI.get(i) > times) {
            times = (Integer)resistanceAAAI.get(i);
            atm = (String)resistanceAAAS.get(i);
         }
      }

      return atm;
   }

   public int getMostCommonDamageI() {
      ArrayList<Integer> resistanceAAAI = this.resistanceI;
      int times = 0;

      for(int i = 0; i < resistanceAAAI.size(); ++i) {
         if ((Integer)resistanceAAAI.get(i) > times) {
            times = (Integer)resistanceAAAI.get(i);
         }
      }

      return times;
   }

   public void resetGlobalAdaptation() {
      this.resistanceI = new ArrayList();
      this.resistanceS = new ArrayList();
      this.func_76185_a();
   }

   public ArrayList<String> getAdaptationS() {
      return this.resistanceS;
   }

   public ArrayList<Integer> getAdaptationI() {
      return this.resistanceI;
   }
}
