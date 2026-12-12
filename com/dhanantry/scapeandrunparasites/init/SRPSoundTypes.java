package com.dhanantry.scapeandrunparasites.init;

import net.minecraft.block.SoundType;

public class SRPSoundTypes {
   public static final SoundType FLESH;
   public static final SoundType FLESH_LIGHT;
   public static final SoundType HEART;
   public static final SoundType PURIFIER;
   public static final SoundType LURE;
   public static final SoundType BECKON;
   public static final SoundType SOIL;
   public static final SoundType VOMIT;
   public static final SoundType TUNNEL;

   static {
      FLESH = new SoundType(1.5F, 1.0F, SRPSounds.FLESH_DIG, SRPSounds.FLESH_STEP, SRPSounds.FLESH_PLACE, SRPSounds.FLESH_HIT, SRPSounds.FLESH_FALL);
      FLESH_LIGHT = new SoundType(1.5F, 1.0F, SRPSounds.FLESH_LIGHT_DIG, SRPSounds.FLESH_LIGHT_STEP, SRPSounds.FLESH_LIGHT_PLACE, SRPSounds.FLESH_LIGHT_HIT, SRPSounds.FLESH_LIGHT_FALL);
      HEART = new SoundType(1.5F, 1.0F, SRPSounds.HEART_DIG, SRPSounds.FLESH_STEP, SRPSounds.FLESH_PLACE, SRPSounds.HEART_HIT, SRPSounds.FLESH_FALL);
      PURIFIER = new SoundType(1.0F, 1.0F, SRPSounds.PURIFIER_DIG, SRPSounds.PURIFIER_STEP, SRPSounds.PURIFIER_PLACE, SRPSounds.PURIFIER_HIT, SRPSounds.PURIFIER_FALL);
      LURE = new SoundType(1.0F, 1.0F, SRPSounds.LURE_DIG, SRPSounds.LURE_STEP, SRPSounds.LURE_PLACE, SRPSounds.LURE_HIT, SRPSounds.LURE_FALL);
      BECKON = new SoundType(1.5F, 1.0F, SRPSounds.BECKON_DIG, SRPSounds.BECKON_STEP, SRPSounds.BECKON_PLACE, SRPSounds.BECKON_HIT, SRPSounds.BECKON_FALL);
      SOIL = new SoundType(1.5F, 1.0F, SRPSounds.SOIL_DIG, SRPSounds.SOIL_STEP, SRPSounds.SOIL_PLACE, SRPSounds.SOIL_HIT, SRPSounds.SOIL_FALL);
      VOMIT = new SoundType(2.0F, 1.0F, SRPSounds.VOMIT_DIG, SRPSounds.VOMIT_STEP, SRPSounds.VOMIT_PLACE, SRPSounds.VOMIT_HIT, SRPSounds.VOMIT_FALL);
      TUNNEL = new SoundType(1.5F, 1.0F, SRPSounds.TUNNEL_DIG, SRPSounds.FLESH_STEP, SRPSounds.FLESH_PLACE, SRPSounds.FLESH_HIT, SRPSounds.FLESH_FALL);
   }
}
