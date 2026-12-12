package com.dhanantry.scapeandrunparasites.client.renderer.entity.misc;

import com.dhanantry.scapeandrunparasites.client.model.entity.misc.ModelTendrilAnged;
import com.dhanantry.scapeandrunparasites.client.model.entity.misc.ModelTendrilBano;
import com.dhanantry.scapeandrunparasites.client.model.entity.misc.ModelTendrilCanra;
import com.dhanantry.scapeandrunparasites.client.model.entity.misc.ModelTendrilDragonELW;
import com.dhanantry.scapeandrunparasites.client.model.entity.misc.ModelTendrilDragonERW;
import com.dhanantry.scapeandrunparasites.client.model.entity.misc.ModelTendrilEsor;
import com.dhanantry.scapeandrunparasites.client.model.entity.misc.ModelTendrilNogla;
import com.dhanantry.scapeandrunparasites.client.model.entity.misc.ModelTendrilShyco;
import com.dhanantry.scapeandrunparasites.client.renderer.RenderSRP;
import com.dhanantry.scapeandrunparasites.entity.monster.EntityTendril;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.GlStateManager.Profile;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;

public class RenderTendril extends RenderSRP<EntityTendril> {
   private static ModelBase shyco = new ModelTendrilShyco();
   private static ModelBase nogla = new ModelTendrilNogla();
   private static ModelBase bano = new ModelTendrilBano();
   private static ModelBase canra = new ModelTendrilCanra();
   private static ModelBase esor = new ModelTendrilEsor();
   private static ModelBase anged = new ModelTendrilAnged();
   private static ModelBase dragoneLW = new ModelTendrilDragonELW();
   private static ModelBase dragoneRW = new ModelTendrilDragonERW();
   public static final ResourceLocation TEXTURESS = new ResourceLocation("srparasites:textures/entity/monster/tendrilshyco.png");
   public static final ResourceLocation TEXTURESN = new ResourceLocation("srparasites:textures/entity/monster/tendrilnogla.png");
   public static final ResourceLocation TEXTURESB = new ResourceLocation("srparasites:textures/entity/monster/tendrilbano.png");
   public static final ResourceLocation TEXTURESC = new ResourceLocation("srparasites:textures/entity/monster/tendrilcanra.png");
   public static final ResourceLocation TEXTURESE = new ResourceLocation("srparasites:textures/entity/monster/tendrilesor.png");
   public static final ResourceLocation TEXTURESA = new ResourceLocation("srparasites:textures/entity/monster/tendrilanged.png");
   public static final ResourceLocation TEXTURESDLW = new ResourceLocation("srparasites:textures/entity/monster/tendrildragonelw.png");
   public static final ResourceLocation TEXTURESDRW = new ResourceLocation("srparasites:textures/entity/monster/tendrildragonerw.png");

   public RenderTendril(RenderManager manager) {
      super(manager, shyco, 0.3F);
   }

   protected ResourceLocation getEntityTexture(EntityTendril entity) {
      switch (entity.getSkin()) {
         case 1:
            return TEXTURESS;
         case 2:
            return TEXTURESN;
         case 3:
            return TEXTURESC;
         case 4:
            return TEXTURESB;
         case 5:
            return TEXTURESE;
         case 6:
            return TEXTURESA;
         case 7:
            return TEXTURESDLW;
         case 8:
            return TEXTURESDRW;
         default:
            return TEXTURESS;
      }
   }

   protected void renderModel(EntityTendril entitylivingbaseIn, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor) {
      boolean flag = this.func_193115_c(entitylivingbaseIn);
      boolean flag1 = !flag && !entitylivingbaseIn.func_98034_c(Minecraft.func_71410_x().field_71439_g);
      if (flag || flag1) {
         if (!this.func_180548_c(entitylivingbaseIn)) {
            return;
         }

         if (flag1) {
            GlStateManager.func_187408_a(Profile.TRANSPARENT_MODEL);
         }

         switch (entitylivingbaseIn.getSkin()) {
            case 1:
               shyco.func_78088_a(entitylivingbaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor);
               break;
            case 2:
               nogla.func_78088_a(entitylivingbaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor);
               break;
            case 3:
               canra.func_78088_a(entitylivingbaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor);
               break;
            case 4:
               bano.func_78088_a(entitylivingbaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor);
               break;
            case 5:
               esor.func_78088_a(entitylivingbaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor);
               break;
            case 6:
               anged.func_78088_a(entitylivingbaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor);
               break;
            case 7:
               dragoneLW.func_78088_a(entitylivingbaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor);
               break;
            case 8:
               dragoneRW.func_78088_a(entitylivingbaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor);
         }

         if (flag1) {
            GlStateManager.func_187440_b(Profile.TRANSPARENT_MODEL);
         }
      }

   }
}
