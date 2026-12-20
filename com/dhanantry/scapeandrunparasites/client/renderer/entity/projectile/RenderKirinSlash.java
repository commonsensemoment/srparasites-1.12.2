package com.dhanantry.scapeandrunparasites.client.renderer.entity.projectile;

import com.dhanantry.scapeandrunparasites.entity.projectile.EntityProjectileKirinSlash;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager.DestFactor;
import net.minecraft.client.renderer.GlStateManager.SourceFactor;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;

public class RenderKirinSlash extends Render<EntityProjectileKirinSlash> {
   public RenderKirinSlash(RenderManager renderManager) {
      super(renderManager);
      this.field_76989_e = 0.0F;
   }

   public void doRender(EntityProjectileKirinSlash entity, double x, double y, double z, float entityYaw, float partialTicks) {
      float visibleAge = (float)entity.field_70173_aa + partialTicks - (float)entity.getDelayTicks();
      if (!(visibleAge <= 0.0F)) {
         float life = Math.max(1.0F, (float)entity.getLife());
         float growth = entity.getGrowth(partialTicks);
         if (!(growth <= 0.0F)) {
            float fadeInTicks = 5.0F;
            float fadeOutTicks = 18.0F;
            float fadeIn = Math.min(visibleAge / fadeInTicks, 1.0F);
            float fadeOut = 1.0F;
            if (visibleAge > life - fadeOutTicks) {
               fadeOut = 1.0F - Math.min((visibleAge - (life - fadeOutTicks)) / fadeOutTicks, 1.0F);
            }

            float alphaBase = Math.max(0.0F, Math.min(fadeIn, fadeOut));
            float hitPopScale = 1.0F;
            float hitPopWidthScale = 1.0F;
            float hitPopAlphaBoost = 1.0F;
            if (entity.isHitPopping()) {
               float p = Math.min(((float)entity.getHitPopAge() + partialTicks) / Math.max(1.0F, (float)entity.getHitPopTicks()), 1.0F);
               hitPopScale = 1.0F - p * 0.82F;
               hitPopWidthScale = 1.0F - p * 0.92F;
               float flash = 1.0F - Math.abs(p - 0.18F) / 0.18F;
               flash = Math.max(0.0F, Math.min(flash, 1.0F));
               hitPopAlphaBoost = (1.0F - p) * (1.0F + flash * 1.8F);
            }

            if (entity.isFading()) {
               alphaBase *= 0.35F;
            }

            alphaBase *= hitPopAlphaBoost;
            if (!(alphaBase <= 0.01F) && !(hitPopScale <= 0.02F) && !(hitPopWidthScale <= 0.02F)) {
               float length = entity.getSlashLength() * growth * hitPopScale;
               float r = 0.42F;
               float g = 0.86F;
               float b = 1.0F;
               GlStateManager.func_179094_E();
               GlStateManager.func_179109_b((float)x, (float)y, (float)z);
               GlStateManager.func_179140_f();
               GlStateManager.func_179118_c();
               GlStateManager.func_179090_x();
               GlStateManager.func_179147_l();
               GlStateManager.func_179129_p();
               GlStateManager.func_179132_a(false);
               GlStateManager.func_187401_a(SourceFactor.SRC_ALPHA, DestFactor.ONE);
               GlStateManager.func_179114_b(entity.getSlashYaw(), 0.0F, 1.0F, 0.0F);
               GlStateManager.func_179114_b(entity.getSlashPitch(), 1.0F, 0.0F, 0.0F);
               GlStateManager.func_179114_b(entity.getSlashRoll(), 0.0F, 0.0F, 1.0F);
               this.drawForwardCrossSlash(0.52F * hitPopWidthScale, length, r, g, b, 0.13F * alphaBase);
               this.drawForwardCrossSlash(0.2F * hitPopWidthScale, length, r, g, b, 0.42F * alphaBase);
               this.drawForwardCrossSlash(0.055F * hitPopWidthScale, length, 1.0F, 1.0F, 1.0F, 0.9F * alphaBase);
               GlStateManager.func_179132_a(true);
               GlStateManager.func_179089_o();
               GlStateManager.func_179084_k();
               GlStateManager.func_179098_w();
               GlStateManager.func_179141_d();
               GlStateManager.func_179145_e();
               GlStateManager.func_179121_F();
               super.func_76986_a(entity, x, y, z, entityYaw, partialTicks);
            }
         }
      }
   }

   private void drawForwardCrossSlash(float width, float length, float r, float g, float b, float alpha) {
      this.drawForwardPlaneX(width, length, r, g, b, alpha);
      this.drawForwardPlaneY(width, length, r, g, b, alpha);
   }

   private void drawForwardPlaneX(float width, float length, float r, float g, float b, float alpha) {
      float halfW = width * 0.5F;
      int segments = 18;
      Tessellator tessellator = Tessellator.func_178181_a();
      BufferBuilder buffer = tessellator.func_178180_c();
      buffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);

      for(int i = 0; i < segments; ++i) {
         float t0 = (float)i / (float)segments;
         float t1 = (float)(i + 1) / (float)segments;
         float z0 = length * t0;
         float z1 = length * t1;
         float a0 = alpha * this.getBeamEdgeFade(t0);
         float a1 = alpha * this.getBeamEdgeFade(t1);
         buffer.func_181662_b((double)(-halfW), (double)0.0F, (double)z0).func_181666_a(r, g, b, a0).func_181675_d();
         buffer.func_181662_b((double)halfW, (double)0.0F, (double)z0).func_181666_a(r, g, b, a0).func_181675_d();
         buffer.func_181662_b((double)halfW, (double)0.0F, (double)z1).func_181666_a(r, g, b, a1).func_181675_d();
         buffer.func_181662_b((double)(-halfW), (double)0.0F, (double)z1).func_181666_a(r, g, b, a1).func_181675_d();
      }

      tessellator.func_78381_a();
   }

   private void drawForwardPlaneY(float width, float length, float r, float g, float b, float alpha) {
      float halfW = width * 0.5F;
      int segments = 18;
      Tessellator tessellator = Tessellator.func_178181_a();
      BufferBuilder buffer = tessellator.func_178180_c();
      buffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);

      for(int i = 0; i < segments; ++i) {
         float t0 = (float)i / (float)segments;
         float t1 = (float)(i + 1) / (float)segments;
         float z0 = length * t0;
         float z1 = length * t1;
         float a0 = alpha * this.getBeamEdgeFade(t0);
         float a1 = alpha * this.getBeamEdgeFade(t1);
         buffer.func_181662_b((double)0.0F, (double)(-halfW), (double)z0).func_181666_a(r, g, b, a0).func_181675_d();
         buffer.func_181662_b((double)0.0F, (double)halfW, (double)z0).func_181666_a(r, g, b, a0).func_181675_d();
         buffer.func_181662_b((double)0.0F, (double)halfW, (double)z1).func_181666_a(r, g, b, a1).func_181675_d();
         buffer.func_181662_b((double)0.0F, (double)(-halfW), (double)z1).func_181666_a(r, g, b, a1).func_181675_d();
      }

      tessellator.func_78381_a();
   }

   private float getBeamEdgeFade(float t) {
      float edgeFade = Math.min(t, 1.0F - t) * 2.0F;
      edgeFade = edgeFade * edgeFade * (3.0F - 2.0F * edgeFade);
      return Math.max(0.0F, Math.min(edgeFade, 1.0F));
   }

   @Nullable
   protected ResourceLocation getEntityTexture(EntityProjectileKirinSlash entity) {
      return null;
   }
}
