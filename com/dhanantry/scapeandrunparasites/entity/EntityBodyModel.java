package com.dhanantry.scapeandrunparasites.entity;

import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityParasiteBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;

public class EntityBodyModel extends EntityBody {
   private static final DataParameter<Byte> SKIN;
   public float prevRenderYawOffset;
   public float renderYawOffset;
   public float prevRotationYawHead;
   public float rotationYawHead;
   public float prevLimbSwingAmount;
   public float limbSwingAmount;
   public float limbSwing;
   public int hurtTime;
   public int deathTime;

   public EntityBodyModel(EntityParasiteBase parent, float width, float height, float damageMultiplier, float offset, float offheight, int inv, int id, boolean side) {
      super(parent, width, height, damageMultiplier, offset, offheight, inv, id, side);
   }

   public EntityBodyModel(EntityParasiteBase parent, float width, float height, float damageMultiplier, float offset, float offheight, int inv, int id, boolean side, float eyes) {
      super(parent, width, height, damageMultiplier, offset, offheight, inv, id, side, eyes);
   }

   protected void func_70088_a() {
      this.field_70180_af.func_187214_a(SKIN, (byte)0);
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      this.prevRenderYawOffset = this.parent.field_70760_ar;
      this.renderYawOffset = this.parent.field_70761_aq;
      this.prevRotationYawHead = this.parent.field_70758_at;
      this.rotationYawHead = this.parent.field_70759_as;
      this.prevLimbSwingAmount = this.parent.field_184618_aE;
      this.limbSwingAmount = this.parent.field_70721_aZ;
      this.limbSwing = this.parent.field_184619_aG;
      this.hurtTime = this.parent.field_70737_aN;
      this.deathTime = this.parent.field_70725_aQ;
      this.field_70173_aa = this.parent.field_70173_aa;
   }

   public byte getSkin() {
      return (Byte)this.field_70180_af.func_187225_a(SKIN);
   }

   public void setSkin(int texture) {
      this.field_70180_af.func_187227_b(SKIN, (byte)texture);
   }

   public void func_70014_b(NBTTagCompound compound) {
      super.func_70014_b(compound);
      compound.func_74768_a("entityboduskin", this.getSkin());
   }

   public void func_70037_a(NBTTagCompound compound) {
      super.func_70037_a(compound);
      if (compound.func_150297_b("entityboduskin", 99)) {
         this.setSkin(compound.func_74762_e("beckonlifeleft"));
      }

   }

   static {
      SKIN = EntityDataManager.func_187226_a(EntityBodyModel.class, DataSerializers.field_187191_a);
   }
}
