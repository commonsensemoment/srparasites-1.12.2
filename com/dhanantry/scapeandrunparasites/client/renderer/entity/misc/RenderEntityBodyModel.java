package com.dhanantry.scapeandrunparasites.client.renderer.entity.misc;

import com.dhanantry.scapeandrunparasites.client.model.ModelSRP;
import com.dhanantry.scapeandrunparasites.client.model.entity.deterrent.nexus.ModelDodSIVH;
import com.dhanantry.scapeandrunparasites.client.model.entity.deterrent.nexus.ModelVenkrolSVBase;
import com.dhanantry.scapeandrunparasites.client.model.entity.deterrent.nexus.ModelVenkrolSVTop;
import com.dhanantry.scapeandrunparasites.entity.EntityBodyModel;
import java.nio.FloatBuffer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.GlStateManager.Profile;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TextFormatting;

public class RenderEntityBodyModel extends Render<EntityBodyModel> {
   public static final ResourceLocation TDODSIVH = new ResourceLocation("srparasites:textures/entity/monster/dodsivh.png");
   public static final ResourceLocation STEXTURE = new ResourceLocation("srparasites:textures/entity/monster/sdodivhead.png");
   public static final ResourceLocation TVENKROLSVTOP = new ResourceLocation("srparasites:textures/entity/monster/venkrolsvtop.png");
   public static final ResourceLocation STEXTUREVENKROLSVTOP = new ResourceLocation("srparasites:textures/entity/monster/svenkrolsvtop.png");
   public static final ResourceLocation TVENKROLSVBASE = new ResourceLocation("srparasites:textures/entity/monster/venkrolsvbase.png");
   public static final ResourceLocation STEXTUREVENKROLSVBASE = new ResourceLocation("srparasites:textures/entity/monster/svenkrolsvbase.png");
   protected ModelSRP MDODSIVH = new ModelDodSIVH();
   protected ModelSRP MVENKROLSVBASE = new ModelVenkrolSVBase();
   protected ModelSRP MVENKROLSVTOP = new ModelVenkrolSVTop();
   private static final DynamicTexture TEXTURE_BRIGHTNESS = new DynamicTexture(16, 16);
   protected FloatBuffer brightnessBuffer = GLAllocation.func_74529_h(4);

   public RenderEntityBodyModel(RenderManager p_i47208_1_) {
      super(p_i47208_1_);
   }

   protected ResourceLocation getEntityTexture(EntityBodyModel entity) {
      switch (entity.getSkin()) {
         case 0:
            return TDODSIVH;
         case 2:
            return TVENKROLSVBASE;
         case 3:
            return TVENKROLSVTOP;
         case 120:
            return STEXTURE;
         default:
            return TDODSIVH;
      }
   }

   public void doRender(EntityBodyModel entity, double x, double y, double z, float entityYaw, float partialTicks) {
      GlStateManager.func_179094_E();
      byte typePart = entity.getSkin();
      float f = this.interpolateRotation(entity.prevRenderYawOffset, entity.renderYawOffset, partialTicks);
      float f1 = this.interpolateRotation(entity.prevRotationYawHead, entity.rotationYawHead, partialTicks);
      float f2 = f1 - f;
      float f7 = entity.field_70127_C + (entity.field_70125_A - entity.field_70127_C) * partialTicks;
      this.renderLivingAt(entity, x, y, z);
      float f8 = this.handleRotationFloat(entity, partialTicks);
      this.applyRotations(entity, f8, f, partialTicks);
      float f4 = this.prepareScale(entity, partialTicks);
      float f5 = 0.0F;
      float f6 = 0.0F;
      f5 = entity.prevLimbSwingAmount + (entity.limbSwingAmount - entity.prevLimbSwingAmount) * partialTicks;
      f6 = entity.limbSwing - entity.limbSwingAmount * (1.0F - partialTicks);
      GlStateManager.func_179141_d();
      switch (typePart) {
         case 0:
            this.MDODSIVH.setLivingAnimations(entity, f6, f5, partialTicks);
            this.MDODSIVH.func_78087_a(f6, f5, f8, f2, f7, f4, entity);
            break;
         case 2:
            this.MVENKROLSVBASE.setLivingAnimations(entity, f6, f5, partialTicks);
            this.MVENKROLSVBASE.func_78087_a(f6, f5, f8, f2, f7, f4, entity);
            break;
         case 3:
            this.MVENKROLSVTOP.setLivingAnimations(entity, f6, f5, partialTicks);
            this.MVENKROLSVTOP.func_78087_a(f6, f5, f8, f2, f7, f4, entity);
            break;
         case 120:
            this.MDODSIVH.setLivingAnimations(entity, f6, f5, partialTicks);
            this.MDODSIVH.func_78087_a(f6, f5, f8, f2, f7, f4, entity);
      }

      boolean flag = this.setDoRenderBrightness(entity, partialTicks);
      this.renderModel(entity, f6, f5, f8, f2, f7, f4);
      if (flag) {
         this.unsetBrightness();
      }

      GlStateManager.func_179132_a(true);
      GlStateManager.func_179101_C();
      GlStateManager.func_179138_g(OpenGlHelper.field_77476_b);
      GlStateManager.func_179098_w();
      GlStateManager.func_179138_g(OpenGlHelper.field_77478_a);
      GlStateManager.func_179089_o();
      GlStateManager.func_179121_F();
   }

   protected float interpolateRotation(float prevYawOffset, float yawOffset, float partialTicks) {
      float f;
      for(f = yawOffset - prevYawOffset; f < -180.0F; f += 360.0F) {
      }

      while(f >= 180.0F) {
         f -= 360.0F;
      }

      return prevYawOffset + partialTicks * f;
   }

   protected void renderLivingAt(EntityBodyModel entityLivingBaseIn, double x, double y, double z) {
      GlStateManager.func_179109_b((float)x, (float)y, (float)z);
   }

   protected float handleRotationFloat(EntityBodyModel livingBase, float partialTicks) {
      return (float)livingBase.field_70173_aa + partialTicks;
   }

   protected void applyRotations(EntityBodyModel entityLiving, float ageInTicks, float rotationYaw, float partialTicks) {
      GlStateManager.func_179114_b(180.0F - rotationYaw, 0.0F, 1.0F, 0.0F);
      String s = TextFormatting.func_110646_a(entityLiving.func_70005_c_());
      if (s != null && ("Dinnerbone".equals(s) || "Grumm".equals(s))) {
         GlStateManager.func_179109_b(0.0F, entityLiving.field_70131_O + 0.1F, 0.0F);
         GlStateManager.func_179114_b(180.0F, 0.0F, 0.0F, 1.0F);
      }

   }

   public float prepareScale(EntityBodyModel entitylivingbaseIn, float partialTicks) {
      GlStateManager.func_179091_B();
      GlStateManager.func_179152_a(-1.0F, -1.0F, 1.0F);
      this.preRenderCallback(entitylivingbaseIn, partialTicks);
      float f = 0.0625F;
      GlStateManager.func_179109_b(0.0F, -1.501F, 0.0F);
      return 0.0625F;
   }

   protected void preRenderCallback(EntityBodyModel entitylivingbaseIn, float partialTickTime) {
   }

   protected void renderModel(EntityBodyModel entitylivingbaseIn, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor) {
      boolean flag = this.isVisible(entitylivingbaseIn);
      boolean flag1 = !flag && !entitylivingbaseIn.func_98034_c(Minecraft.func_71410_x().field_71439_g);
      if (flag || flag1) {
         if (!this.func_180548_c(entitylivingbaseIn)) {
            return;
         }

         if (flag1) {
            GlStateManager.func_187408_a(Profile.TRANSPARENT_MODEL);
         }

         switch (entitylivingbaseIn.getSkin()) {
            case 0:
               this.MDODSIVH.func_78088_a(entitylivingbaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor);
               break;
            case 2:
               this.MVENKROLSVBASE.func_78088_a(entitylivingbaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor);
               break;
            case 3:
               this.MVENKROLSVTOP.func_78088_a(entitylivingbaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor);
               break;
            case 120:
               this.MDODSIVH.func_78088_a(entitylivingbaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor);
         }

         if (flag1) {
            GlStateManager.func_187440_b(Profile.TRANSPARENT_MODEL);
         }
      }

   }

   protected boolean setDoRenderBrightness(EntityBodyModel entityLivingBaseIn, float partialTicks) {
      return this.setBrightness(entityLivingBaseIn, partialTicks, true);
   }

   protected boolean setBrightness(EntityBodyModel entitylivingbaseIn, float partialTicks, boolean combineTextures) {
      float f = entitylivingbaseIn.func_70013_c();
      int i = this.getColorMultiplier(entitylivingbaseIn, f, partialTicks);
      boolean flag = (i >> 24 & 255) > 0;
      boolean flag1 = entitylivingbaseIn.hurtTime > 0 || entitylivingbaseIn.deathTime > 0;
      if (!flag && !flag1) {
         return false;
      } else if (!flag && !combineTextures) {
         return false;
      } else {
         GlStateManager.func_179138_g(OpenGlHelper.field_77478_a);
         GlStateManager.func_179098_w();
         GlStateManager.func_187399_a(8960, 8704, OpenGlHelper.field_176095_s);
         GlStateManager.func_187399_a(8960, OpenGlHelper.field_176099_x, 8448);
         GlStateManager.func_187399_a(8960, OpenGlHelper.field_176098_y, OpenGlHelper.field_77478_a);
         GlStateManager.func_187399_a(8960, OpenGlHelper.field_176097_z, OpenGlHelper.field_176093_u);
         GlStateManager.func_187399_a(8960, OpenGlHelper.field_176081_B, 768);
         GlStateManager.func_187399_a(8960, OpenGlHelper.field_176082_C, 768);
         GlStateManager.func_187399_a(8960, OpenGlHelper.field_176077_E, 7681);
         GlStateManager.func_187399_a(8960, OpenGlHelper.field_176078_F, OpenGlHelper.field_77478_a);
         GlStateManager.func_187399_a(8960, OpenGlHelper.field_176085_I, 770);
         GlStateManager.func_179138_g(OpenGlHelper.field_77476_b);
         GlStateManager.func_179098_w();
         GlStateManager.func_187399_a(8960, 8704, OpenGlHelper.field_176095_s);
         GlStateManager.func_187399_a(8960, OpenGlHelper.field_176099_x, OpenGlHelper.field_176094_t);
         GlStateManager.func_187399_a(8960, OpenGlHelper.field_176098_y, OpenGlHelper.field_176092_v);
         GlStateManager.func_187399_a(8960, OpenGlHelper.field_176097_z, OpenGlHelper.field_176091_w);
         GlStateManager.func_187399_a(8960, OpenGlHelper.field_176080_A, OpenGlHelper.field_176092_v);
         GlStateManager.func_187399_a(8960, OpenGlHelper.field_176081_B, 768);
         GlStateManager.func_187399_a(8960, OpenGlHelper.field_176082_C, 768);
         GlStateManager.func_187399_a(8960, OpenGlHelper.field_176076_D, 770);
         GlStateManager.func_187399_a(8960, OpenGlHelper.field_176077_E, 7681);
         GlStateManager.func_187399_a(8960, OpenGlHelper.field_176078_F, OpenGlHelper.field_176091_w);
         GlStateManager.func_187399_a(8960, OpenGlHelper.field_176085_I, 770);
         this.brightnessBuffer.position(0);
         if (flag1) {
            this.brightnessBuffer.put(1.0F);
            this.brightnessBuffer.put(0.0F);
            this.brightnessBuffer.put(0.0F);
            this.brightnessBuffer.put(0.3F);
         } else {
            float f1 = (float)(i >> 24 & 255) / 255.0F;
            float f2 = (float)(i >> 16 & 255) / 255.0F;
            float f3 = (float)(i >> 8 & 255) / 255.0F;
            float f4 = (float)(i & 255) / 255.0F;
            this.brightnessBuffer.put(f2);
            this.brightnessBuffer.put(f3);
            this.brightnessBuffer.put(f4);
            this.brightnessBuffer.put(1.0F - f1);
         }

         this.brightnessBuffer.flip();
         GlStateManager.func_187448_b(8960, 8705, this.brightnessBuffer);
         GlStateManager.func_179138_g(OpenGlHelper.field_176096_r);
         GlStateManager.func_179098_w();
         GlStateManager.func_179144_i(TEXTURE_BRIGHTNESS.func_110552_b());
         GlStateManager.func_187399_a(8960, 8704, OpenGlHelper.field_176095_s);
         GlStateManager.func_187399_a(8960, OpenGlHelper.field_176099_x, 8448);
         GlStateManager.func_187399_a(8960, OpenGlHelper.field_176098_y, OpenGlHelper.field_176091_w);
         GlStateManager.func_187399_a(8960, OpenGlHelper.field_176097_z, OpenGlHelper.field_77476_b);
         GlStateManager.func_187399_a(8960, OpenGlHelper.field_176081_B, 768);
         GlStateManager.func_187399_a(8960, OpenGlHelper.field_176082_C, 768);
         GlStateManager.func_187399_a(8960, OpenGlHelper.field_176077_E, 7681);
         GlStateManager.func_187399_a(8960, OpenGlHelper.field_176078_F, OpenGlHelper.field_176091_w);
         GlStateManager.func_187399_a(8960, OpenGlHelper.field_176085_I, 770);
         GlStateManager.func_179138_g(OpenGlHelper.field_77478_a);
         return true;
      }
   }

   protected int getColorMultiplier(EntityBodyModel entitylivingbaseIn, float lightBrightness, float partialTickTime) {
      return 0;
   }

   protected boolean isVisible(EntityBodyModel p_193115_1_) {
      return !p_193115_1_.func_82150_aj() || this.field_188301_f;
   }

   protected void unsetBrightness() {
      GlStateManager.func_179138_g(OpenGlHelper.field_77478_a);
      GlStateManager.func_179098_w();
      GlStateManager.func_187399_a(8960, 8704, OpenGlHelper.field_176095_s);
      GlStateManager.func_187399_a(8960, OpenGlHelper.field_176099_x, 8448);
      GlStateManager.func_187399_a(8960, OpenGlHelper.field_176098_y, OpenGlHelper.field_77478_a);
      GlStateManager.func_187399_a(8960, OpenGlHelper.field_176097_z, OpenGlHelper.field_176093_u);
      GlStateManager.func_187399_a(8960, OpenGlHelper.field_176081_B, 768);
      GlStateManager.func_187399_a(8960, OpenGlHelper.field_176082_C, 768);
      GlStateManager.func_187399_a(8960, OpenGlHelper.field_176077_E, 8448);
      GlStateManager.func_187399_a(8960, OpenGlHelper.field_176078_F, OpenGlHelper.field_77478_a);
      GlStateManager.func_187399_a(8960, OpenGlHelper.field_176079_G, OpenGlHelper.field_176093_u);
      GlStateManager.func_187399_a(8960, OpenGlHelper.field_176085_I, 770);
      GlStateManager.func_187399_a(8960, OpenGlHelper.field_176086_J, 770);
      GlStateManager.func_179138_g(OpenGlHelper.field_77476_b);
      GlStateManager.func_187399_a(8960, 8704, OpenGlHelper.field_176095_s);
      GlStateManager.func_187399_a(8960, OpenGlHelper.field_176099_x, 8448);
      GlStateManager.func_187399_a(8960, OpenGlHelper.field_176081_B, 768);
      GlStateManager.func_187399_a(8960, OpenGlHelper.field_176082_C, 768);
      GlStateManager.func_187399_a(8960, OpenGlHelper.field_176098_y, 5890);
      GlStateManager.func_187399_a(8960, OpenGlHelper.field_176097_z, OpenGlHelper.field_176091_w);
      GlStateManager.func_187399_a(8960, OpenGlHelper.field_176077_E, 8448);
      GlStateManager.func_187399_a(8960, OpenGlHelper.field_176085_I, 770);
      GlStateManager.func_187399_a(8960, OpenGlHelper.field_176078_F, 5890);
      GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.func_179138_g(OpenGlHelper.field_176096_r);
      GlStateManager.func_179090_x();
      GlStateManager.func_179144_i(0);
      GlStateManager.func_187399_a(8960, 8704, OpenGlHelper.field_176095_s);
      GlStateManager.func_187399_a(8960, OpenGlHelper.field_176099_x, 8448);
      GlStateManager.func_187399_a(8960, OpenGlHelper.field_176081_B, 768);
      GlStateManager.func_187399_a(8960, OpenGlHelper.field_176082_C, 768);
      GlStateManager.func_187399_a(8960, OpenGlHelper.field_176098_y, 5890);
      GlStateManager.func_187399_a(8960, OpenGlHelper.field_176097_z, OpenGlHelper.field_176091_w);
      GlStateManager.func_187399_a(8960, OpenGlHelper.field_176077_E, 8448);
      GlStateManager.func_187399_a(8960, OpenGlHelper.field_176085_I, 770);
      GlStateManager.func_187399_a(8960, OpenGlHelper.field_176078_F, 5890);
      GlStateManager.func_179138_g(OpenGlHelper.field_77478_a);
   }
}
