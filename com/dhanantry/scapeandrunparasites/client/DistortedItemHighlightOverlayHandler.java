package com.dhanantry.scapeandrunparasites.client;

import com.dhanantry.scapeandrunparasites.SRPMain;
import com.dhanantry.scapeandrunparasites.bestiary.client.gui.GuiDistortionHelper;
import java.lang.reflect.Field;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.GlStateManager.DestFactor;
import net.minecraft.client.renderer.GlStateManager.SourceFactor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent.ElementType;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class DistortedItemHighlightOverlayHandler {
   private Field remainingHighlightTicksField;
   private Field highlightingItemStackField;
   private int savedTicks = -1;
   private ItemStack savedStack;
   private boolean suppressedThisFrame;

   public DistortedItemHighlightOverlayHandler() {
      this.savedStack = ItemStack.field_190927_a;
      this.suppressedThisFrame = false;

      try {
         this.remainingHighlightTicksField = this.findField(GuiIngame.class, "remainingHighlightTicks", "field_92017_k");
         this.highlightingItemStackField = this.findField(GuiIngame.class, "highlightingItemStack", "field_92016_l");
      } catch (Exception e) {
         SRPMain.logger.error("Failed to resolve item highlight fields.", e);
         GuiDistortionHelper.itemHighlightHookAvailable = false;
      }

   }

   @SubscribeEvent
   public void onRenderHotbarPre(RenderGameOverlayEvent.Pre event) {
      if (event.getType() == ElementType.ALL) {
         if (GuiDistortionHelper.shouldDistortItemHighlight(Minecraft.func_71410_x())) {
            if (this.remainingHighlightTicksField != null && this.highlightingItemStackField != null) {
               Minecraft mc = Minecraft.func_71410_x();
               if (mc != null && mc.field_71456_v != null) {
                  try {
                     ItemStack stack = (ItemStack)this.highlightingItemStackField.get(mc.field_71456_v);
                     int ticks = this.remainingHighlightTicksField.getInt(mc.field_71456_v);
                     this.savedStack = stack == null ? ItemStack.field_190927_a : stack;
                     this.savedTicks = ticks;
                     this.suppressedThisFrame = false;
                     if (!this.savedStack.func_190926_b() && this.savedTicks > 0) {
                        this.remainingHighlightTicksField.setInt(mc.field_71456_v, 0);
                        this.suppressedThisFrame = true;
                     }
                  } catch (Exception e) {
                     GuiDistortionHelper.itemHighlightHookAvailable = false;
                     SRPMain.logger.error("Failed to suppress vanilla item highlight text.", e);
                  }

               }
            }
         }
      }
   }

   @SubscribeEvent
   public void onRenderHotbarPost(RenderGameOverlayEvent.Post event) {
      if (event.getType() == ElementType.ALL) {
         if (this.suppressedThisFrame) {
            Minecraft mc = Minecraft.func_71410_x();
            if (mc != null && mc.field_71456_v != null && mc.field_71466_p != null) {
               try {
                  if (this.savedTicks >= 0 && this.remainingHighlightTicksField != null) {
                     this.remainingHighlightTicksField.setInt(mc.field_71456_v, this.savedTicks);
                  }

                  if (!this.savedStack.func_190926_b() && this.savedTicks > 0) {
                     String s = this.savedStack.func_82833_r();
                     if (s != null && !s.isEmpty()) {
                        s = TextFormatting.func_110646_a(s);
                        s = GuiDistortionHelper.jamText(s);
                        ScaledResolution res = new ScaledResolution(mc);
                        int width = res.func_78326_a();
                        int height = res.func_78328_b();
                        int color = 16777215;
                        int alpha = (int)((float)this.savedTicks * 256.0F / 10.0F);
                        if (alpha > 255) {
                           alpha = 255;
                        }

                        if (alpha > 0) {
                           GlStateManager.func_179094_E();
                           GlStateManager.func_179147_l();
                           GlStateManager.func_187428_a(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA, SourceFactor.ONE, DestFactor.ZERO);
                           int x = (width - mc.field_71466_p.func_78256_a(s)) / 2;
                           int y = height - 59;
                           if (!mc.field_71439_g.field_71075_bZ.field_75098_d) {
                              y += 14;
                           }

                           y += 14;
                           int argb = color + (alpha << 24);
                           GlStateManager.func_179097_i();
                           GlStateManager.func_179140_f();
                           mc.field_71466_p.func_175063_a(s, (float)x, (float)y, argb);
                           GlStateManager.func_179084_k();
                           GlStateManager.func_179121_F();
                           GlStateManager.func_179126_j();
                           return;
                        }

                        this.resetFrameState();
                        return;
                     }

                     this.resetFrameState();
                     return;
                  }

                  this.resetFrameState();
               } catch (Exception e) {
                  GuiDistortionHelper.itemHighlightHookAvailable = false;
                  SRPMain.logger.error("Failed to draw distorted item highlight text.", e);
                  return;
               } finally {
                  this.resetFrameState();
               }

            } else {
               this.resetFrameState();
            }
         }
      }
   }

   private void resetFrameState() {
      this.savedTicks = -1;
      this.savedStack = ItemStack.field_190927_a;
      this.suppressedThisFrame = false;
   }

   private Field findField(Class<?> clazz, String... names) throws NoSuchFieldException {
      for(String name : names) {
         try {
            Field f = clazz.getDeclaredField(name);
            f.setAccessible(true);
            return f;
         } catch (NoSuchFieldException var8) {
         }
      }

      throw new NoSuchFieldException("Could not find any of the requested fields.");
   }
}
