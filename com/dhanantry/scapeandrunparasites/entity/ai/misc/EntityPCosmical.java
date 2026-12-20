package com.dhanantry.scapeandrunparasites.entity.ai.misc;

import net.minecraft.util.DamageSource;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public abstract class EntityPCosmical extends EntityPMalleable {
   protected int shakeee;
   protected boolean canAvoidD;
   protected int showC;

   public EntityPCosmical(World worldIn) {
      super(worldIn);
      this.type = 71;
      this.canAvoidD = true;
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (this.shakeee > 0) {
         --this.shakeee;
      }

      if (this.showC > -10) {
         --this.showC;
      }

      if (this.field_70146_Z.nextInt(10) == 0 && this.showC <= -10) {
         this.showC = this.field_70146_Z.nextInt(1) * 60;
      }

   }

   public boolean func_70097_a(DamageSource source, float amount) {
      if (this.field_70170_p.field_72995_K) {
         return false;
      } else if (this.canAvoidD) {
         this.shakeee = 15;
         this.showC = 15;
         this.field_70170_p.func_72960_a(this, (byte)41);
         return false;
      } else {
         return super.func_70097_a(source, amount);
      }
   }

   public int shakingC() {
      return this.shakeee;
   }

   public int showC() {
      return this.showC;
   }

   @SideOnly(Side.CLIENT)
   public void func_70103_a(byte id) {
      switch (id) {
         case 41:
            this.shakeee = 15;
            this.showC = 15;
            break;
         default:
            super.func_70103_a(id);
      }

   }
}
