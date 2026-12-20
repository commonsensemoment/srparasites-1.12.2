package com.dhanantry.scapeandrunparasites.client.model.entity.deterrent;

import com.dhanantry.scapeandrunparasites.client.model.ModelSRP;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;

public class ModelLeemB extends ModelSRP {
   public ModelRenderer joint;
   public ModelRenderer jd;
   public ModelRenderer mainbody;
   public ModelRenderer b;
   public ModelRenderer b_1;
   public ModelRenderer b_2;
   public ModelRenderer b_3;
   public ModelRenderer b_4;

   public ModelLeemB() {
      this.field_78090_t = 64;
      this.field_78089_u = 32;
      this.b = new ModelRenderer(this, 0, 0);
      this.b.func_78793_a(-13.0F, -5.0F, 0.0F);
      this.b.func_78790_a(-5.5F, -1.5F, -4.5F, 9, 12, 11, 0.0F);
      this.setRotateAngle(this.b, 0.0F, 0.0F, -0.81681406F);
      this.b_3 = new ModelRenderer(this, 0, 0);
      this.b_3.func_78793_a(-2.0F, -10.0F, -3.0F);
      this.b_3.func_78790_a(-5.5F, -1.5F, -4.5F, 14, 19, 14, 0.0F);
      this.joint = new ModelRenderer(this, 0, 0);
      this.joint.func_78793_a(0.0F, 0.0F, 0.0F);
      this.joint.func_78790_a(-0.5F, -0.5F, -0.5F, 1, 1, 1, 0.0F);
      this.mainbody = new ModelRenderer(this, 0, 0);
      this.mainbody.func_78793_a(0.0F, 22.0F, 0.0F);
      this.mainbody.func_78790_a(-0.5F, -0.5F, -0.5F, 1, 1, 1, 0.0F);
      this.b_2 = new ModelRenderer(this, 0, 0);
      this.b_2.func_78793_a(2.0F, -5.0F, 13.0F);
      this.b_2.func_78790_a(-5.5F, -1.5F, -4.5F, 9, 12, 11, 0.0F);
      this.setRotateAngle(this.b_2, -1.0681415F, 0.0F, 0.0F);
      this.b_4 = new ModelRenderer(this, 0, 0);
      this.b_4.func_78793_a(0.0F, -5.0F, 0.0F);
      this.b_4.func_78790_a(-1.7F, -1.5F, -0.5F, 7, 6, 6, 0.0F);
      this.b_1 = new ModelRenderer(this, 0, 0);
      this.b_1.func_78793_a(11.0F, -4.0F, -10.0F);
      this.b_1.func_78790_a(-5.5F, -1.5F, -4.5F, 10, 14, 14, 0.0F);
      this.setRotateAngle(this.b_1, 0.43982297F, 0.37699112F, 1.0681415F);
      this.jd = new ModelRenderer(this, 0, 0);
      this.jd.func_78793_a(0.0F, 0.0F, 0.0F);
      this.jd.func_78790_a(-0.5F, -0.5F, -0.5F, 1, 1, 1, 0.0F);
      this.mainbody.func_78792_a(this.b);
      this.mainbody.func_78792_a(this.b_3);
      this.mainbody.func_78792_a(this.b_2);
      this.b_3.func_78792_a(this.b_4);
      this.mainbody.func_78792_a(this.b_1);
   }

   public void func_78088_a(Entity entityIn, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scale) {
      super.func_78088_a(entityIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
      this.mainbody.func_78785_a(scale);
   }

   public void func_78087_a(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Entity entityIn) {
   }
}
