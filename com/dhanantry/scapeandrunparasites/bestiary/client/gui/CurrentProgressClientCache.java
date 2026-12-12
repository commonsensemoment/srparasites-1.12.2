package com.dhanantry.scapeandrunparasites.bestiary.client.gui;

import net.minecraft.nbt.NBTTagCompound;

public final class CurrentProgressClientCache {
   public static boolean hasData = false;
   public static int dimension = 0;
   public static int phase = 0;
   public static int udl = 0;
   public static boolean phaseUnlocked = false;
   public static boolean udUnlocked = false;
   public static double phasePassiveGain = (double)0.0F;
   public static double phaseReinforcementChance = (double)0.0F;
   public static double phaseCothSpawnChance = (double)0.0F;
   public static double phaseCropStuntChance = (double)0.0F;
   public static int phaseSleepPenalty = 0;
   public static double beckonStageIGrowPenalty = (double)1.0F;
   public static double beckonStageIIGrowPenalty = (double)1.0F;
   public static double beckonStageIIIGrowPenalty = (double)1.0F;
   public static int udDislodgmentLevel = 1;
   public static int udMergeLevel = 1;
   public static int udCollectiveConsciousnessLevel = 2;
   public static int udScentLevel = 2;
   public static int udVectorlessLevel = 2;
   public static int udNestsLevel = 3;
   public static int udVariantsLevel = 3;
   public static int udColoniesLevel = 4;
   public static int udHivesLevel = 4;
   public static int udNodesLevel = 4;
   public static double udMobChance = (double)0.5F;

   private CurrentProgressClientCache() {
   }

   public static void read(NBTTagCompound tag) {
      if (tag != null) {
         dimension = tag.func_74762_e("dimension");
         phase = tag.func_74762_e("phase");
         udl = tag.func_74762_e("udl");
         phaseUnlocked = tag.func_74767_n("phaseUnlocked");
         udUnlocked = tag.func_74767_n("udUnlocked");
         phasePassiveGain = tag.func_74769_h("phasePassiveGain");
         phaseReinforcementChance = tag.func_74769_h("phaseReinforcementChance");
         phaseCothSpawnChance = tag.func_74769_h("phaseCothSpawnChance");
         phaseCropStuntChance = tag.func_74769_h("phaseCropStuntChance");
         phaseSleepPenalty = tag.func_74762_e("phaseSleepPenalty");
         beckonStageIGrowPenalty = tag.func_74769_h("beckonStageIGrowPenalty");
         beckonStageIIGrowPenalty = tag.func_74769_h("beckonStageIIGrowPenalty");
         beckonStageIIIGrowPenalty = tag.func_74769_h("beckonStageIIIGrowPenalty");
         udDislodgmentLevel = tag.func_74762_e("udDislodgmentLevel");
         udMergeLevel = tag.func_74762_e("udMergeLevel");
         udCollectiveConsciousnessLevel = tag.func_74762_e("udCollectiveConsciousnessLevel");
         udScentLevel = tag.func_74762_e("udScentLevel");
         udVectorlessLevel = tag.func_74762_e("udVectorlessLevel");
         udNestsLevel = tag.func_74762_e("udNestsLevel");
         udVariantsLevel = tag.func_74762_e("udVariantsLevel");
         udColoniesLevel = tag.func_74762_e("udColoniesLevel");
         udHivesLevel = tag.func_74762_e("udHivesLevel");
         udNodesLevel = tag.func_74762_e("udNodesLevel");
         udMobChance = tag.func_74769_h("udMobChance");
         hasData = true;
      }
   }
}
