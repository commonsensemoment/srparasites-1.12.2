package com.dhanantry.scapeandrunparasites.client.renderer;

import com.dhanantry.scapeandrunparasites.client.model.ModelMobilityArmor;
import com.dhanantry.scapeandrunparasites.init.SRPItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumHandSide;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.client.event.RenderSpecificHandEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public final class MobilityArmorFirstPersonHandler {
   private static final ModelMobilityArmor MODEL = new ModelMobilityArmor();

   @SubscribeEvent
   public void onRenderSpecificHand(RenderSpecificHandEvent event) {
      Minecraft mc = Minecraft.func_71410_x();
      EntityPlayerSP player = mc.field_71439_g;
      if (player != null) {
         if (mc.field_71474_y.field_74320_O == 0) {
            if (!player.func_82150_aj()) {
               if (event.getHand() == EnumHand.MAIN_HAND) {
                  ItemStack chest = player.func_184582_a(EntityEquipmentSlot.CHEST);
                  if (!chest.func_190926_b() && chest.func_77973_b() == SRPItems.mobility_armor_chestpiece) {
                     ItemStack held = player.func_184586_b(event.getHand());
                     if (held.func_190926_b()) {
                        event.setCanceled(true);
                        EnumHandSide side = getHandSide(player, event.getHand());
                        GlStateManager.func_179094_E();
                        applyVanillaFirstPersonArmTransform(side, event.getEquipProgress(), event.getSwingProgress());
                        GlStateManager.func_179109_b(0.0F, 0.03F, 0.0F);
                        MODEL.renderFirstPersonArm(player, side, 0.0625F);
                        GlStateManager.func_179121_F();
                     }
                  }
               }
            }
         }
      }
   }

   private static EnumHandSide getHandSide(EntityPlayerSP player, EnumHand hand) {
      EnumHandSide main = player.func_184591_cq();
      if (hand == EnumHand.MAIN_HAND) {
         return main;
      } else {
         return main == EnumHandSide.RIGHT ? EnumHandSide.LEFT : EnumHandSide.RIGHT;
      }
   }

   private static void applyVanillaFirstPersonArmTransform(EnumHandSide side, float equipProgress, float swingProgress) {
      boolean right = side == EnumHandSide.RIGHT;
      float sideSign = right ? 1.0F : -1.0F;
      float swingRoot = MathHelper.func_76129_c(swingProgress);
      float xSwing = -0.3F * MathHelper.func_76126_a(swingRoot * (float)Math.PI);
      float ySwing = 0.4F * MathHelper.func_76126_a(swingRoot * ((float)Math.PI * 2F));
      float zSwing = -0.4F * MathHelper.func_76126_a(swingProgress * (float)Math.PI);
      GlStateManager.func_179109_b(sideSign * (xSwing + 0.64000005F), ySwing - 0.35F + equipProgress * -0.6F, zSwing - 0.71999997F);
      GlStateManager.func_179114_b(sideSign * 45.0F, 0.0F, 1.0F, 0.0F);
      float swingCurveA = MathHelper.func_76126_a(swingProgress * swingProgress * (float)Math.PI);
      float swingCurveB = MathHelper.func_76126_a(swingRoot * (float)Math.PI);
      GlStateManager.func_179114_b(sideSign * swingCurveB * 70.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.func_179114_b(sideSign * swingCurveA * -20.0F, 0.0F, 0.0F, 1.0F);
      GlStateManager.func_179109_b(sideSign * -1.0F, 3.6F, 3.5F);
      GlStateManager.func_179114_b(sideSign * 120.0F, 0.0F, 0.0F, 1.0F);
      GlStateManager.func_179114_b(200.0F, 1.0F, 0.0F, 0.0F);
      GlStateManager.func_179114_b(sideSign * -135.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.func_179109_b(sideSign * 5.6F, 0.0F, 0.0F);
   }
}
