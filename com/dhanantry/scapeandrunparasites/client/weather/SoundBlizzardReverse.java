package com.dhanantry.scapeandrunparasites.client.weather;

import net.minecraft.client.audio.MovingSound;
import net.minecraft.client.audio.ISound.AttenuationType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;

public class SoundBlizzardReverse extends MovingSound {
   private final EntityPlayer player;

   public SoundBlizzardReverse(SoundEvent sound, EntityPlayer player) {
      super(sound, SoundCategory.WEATHER);
      this.player = player;
      this.field_147659_g = false;
      this.field_147665_h = 0;
      this.field_147662_b = 1.0F;
      this.field_147663_c = 1.0F;
      this.field_147666_i = AttenuationType.NONE;
      this.updatePosition();
   }

   public void func_73660_a() {
      if (this.player != null && !this.player.field_70128_L && this.player.field_70170_p != null) {
         this.updatePosition();
      } else {
         this.field_147668_j = true;
      }
   }

   private void updatePosition() {
      this.field_147660_d = (float)this.player.field_70165_t;
      this.field_147661_e = (float)(this.player.field_70163_u + (double)this.player.func_70047_e());
      this.field_147658_f = (float)this.player.field_70161_v;
   }
}
