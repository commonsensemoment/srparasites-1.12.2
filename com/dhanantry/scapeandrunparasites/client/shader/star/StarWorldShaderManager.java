package com.dhanantry.scapeandrunparasites.client.shader.star;

import com.dhanantry.scapeandrunparasites.client.world.SRPClientStarWorldState;
import com.dhanantry.scapeandrunparasites.mixins.accessor.AccessorShaderGroup;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigWorld;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.shader.Shader;
import net.minecraft.client.shader.ShaderGroup;
import net.minecraft.client.shader.ShaderUniform;
import net.minecraft.init.Items;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent.Phase;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public final class StarWorldShaderManager {
   private static final ResourceLocation COLD_SHADER = new ResourceLocation("srparasites", "shaders/post/star_cold.json");
   private static final StarWorldShaderManager INSTANCE = new StarWorldShaderManager();
   private boolean registered = false;
   private boolean applied = false;
   private ResourceLocation activeShader = null;
   private int lastW = -1;
   private int lastH = -1;
   private long startNs = 0L;
   private long nextRetryMs = 0L;
   private float heldLightFade = 0.0F;
   private float fade = 0.0F;
   private boolean fadingOut = false;
   private ResourceLocation fadeOutShader = null;
   private World lastWorld = null;

   public static StarWorldShaderManager get() {
      return INSTANCE;
   }

   private StarWorldShaderManager() {
   }

   public void register() {
      if (!this.registered) {
         MinecraftForge.EVENT_BUS.register(this);
         this.registered = true;
      }

   }

   @SubscribeEvent
   public void onClientTick(TickEvent.ClientTickEvent e) {
      if (e.phase == Phase.END) {
         Minecraft mc = Minecraft.func_71410_x();
         if (this.lastWorld != mc.field_71441_e) {
            this.lastWorld = mc.field_71441_e;
            this.stop(mc);
         }

         ResourceLocation wanted = this.getWantedShader(mc);
         float heldLightTarget = this.isHoldingLightSource(mc) ? 1.0F : 0.0F;
         this.heldLightFade += (heldLightTarget - this.heldLightFade) * 0.085F;
         this.heldLightFade = Math.max(0.0F, Math.min(1.0F, this.heldLightFade));
         if (wanted == null) {
            this.fadeOutOrStop(mc);
         } else {
            this.fadingOut = false;
            this.fadeOutShader = null;
            EntityRenderer er = mc.field_71460_t;
            ShaderGroup current = er.func_147706_e();
            if (wanted.equals(this.activeShader) && this.applied && current != null) {
               this.fade = Math.min(1.0F, this.fade + 0.035F);
               int w = mc.field_71443_c;
               int h = mc.field_71440_d;
               if ((w != this.lastW || h != this.lastH) && er.func_147706_e() != null) {
                  er.func_147706_e().func_148026_a(w, h);
                  this.lastW = w;
                  this.lastH = h;
               }

               ShaderGroup sg = er.func_147706_e();
               if (sg != null) {
                  float timeSec = (float)((double)(System.nanoTime() - this.startNs) / (double)1.0E9F);
                  float exposure = this.getExposure(mc);
                  setUniformAll(sg, "SRP_Time", timeSec);
                  setUniformAll(sg, "SRP_Exposure", exposure);
                  setUniformAll(sg, "SRP_Fade", this.fade);
                  setUniformAll(sg, "SRP_HandLight", this.heldLightFade);
               }

            } else {
               this.load(mc, wanted);
            }
         }
      }
   }

   private void fadeOutOrStop(Minecraft mc) {
      if (mc != null && mc.field_71460_t != null) {
         ShaderGroup sg = mc.field_71460_t.func_147706_e();
         if (this.applied && sg != null) {
            this.fadingOut = true;
            this.fadeOutShader = this.activeShader;
            this.fade = Math.max(0.0F, this.fade - 0.05F);
            float timeSec = (float)((double)(System.nanoTime() - this.startNs) / (double)1.0E9F);
            this.heldLightFade += (0.0F - this.heldLightFade) * 0.085F;
            this.heldLightFade = Math.max(0.0F, Math.min(1.0F, this.heldLightFade));
            setUniformAll(sg, "SRP_Time", timeSec);
            setUniformAll(sg, "SRP_Exposure", 1.0F);
            setUniformAll(sg, "SRP_Fade", this.fade);
            setUniformAll(sg, "SRP_HandLight", this.heldLightFade);
            if (this.fade <= 0.0F) {
               this.fadingOut = false;
               this.fadeOutShader = null;
               this.stop(mc);
            }

         } else {
            this.fade = 0.0F;
            this.fadingOut = false;
            this.fadeOutShader = null;
            this.stop(mc);
         }
      }
   }

   private ResourceLocation getWantedShader(Minecraft mc) {
      if (!SRPConfigWorld.enableStarWorldShaders) {
         return null;
      } else if (mc.field_71441_e != null && mc.field_71439_g != null && mc.field_71441_e.field_73011_w != null) {
         if (mc.field_71441_e.field_73011_w.getDimension() != 0) {
            return null;
         } else if (!SRPClientStarWorldState.isCold()) {
            return null;
         } else if (!SRPConfigWorld.enableColdStarFogShader) {
            return null;
         } else {
            return this.isOutside(mc) ? COLD_SHADER : null;
         }
      } else {
         return null;
      }
   }

   private boolean isExposedToSun(Minecraft mc) {
      if (mc.field_71441_e != null && mc.field_71439_g != null) {
         BlockPos pos = new BlockPos(mc.field_71439_g.field_70165_t, mc.field_71439_g.field_70163_u + (double)mc.field_71439_g.func_70047_e(), mc.field_71439_g.field_70161_v);
         return mc.field_71441_e.func_72935_r() && !mc.field_71441_e.func_72896_J() && mc.field_71441_e.func_175678_i(pos) && mc.field_71441_e.func_175724_o(pos) > 0.75F;
      } else {
         return false;
      }
   }

   private boolean isOutside(Minecraft mc) {
      if (mc.field_71441_e != null && mc.field_71439_g != null) {
         BlockPos pos = new BlockPos(mc.field_71439_g.field_70165_t, mc.field_71439_g.field_70163_u + (double)mc.field_71439_g.func_70047_e(), mc.field_71439_g.field_70161_v);
         return mc.field_71441_e.func_175678_i(pos);
      } else {
         return false;
      }
   }

   private float getExposure(Minecraft mc) {
      if (mc.field_71441_e != null && mc.field_71439_g != null) {
         BlockPos pos = new BlockPos(mc.field_71439_g.field_70165_t, mc.field_71439_g.field_70163_u + (double)mc.field_71439_g.func_70047_e(), mc.field_71439_g.field_70161_v);
         return !mc.field_71441_e.func_175678_i(pos) ? 0.0F : Math.max(0.0F, Math.min(1.0F, mc.field_71441_e.func_175724_o(pos)));
      } else {
         return 0.0F;
      }
   }

   private boolean isHoldingLightSource(Minecraft mc) {
      if (mc != null && mc.field_71439_g != null && mc.field_71441_e != null) {
         return this.getHeldLightStrength(mc, mc.field_71439_g.func_184614_ca()) > 0.0F || this.getHeldLightStrength(mc, mc.field_71439_g.func_184592_cb()) > 0.0F;
      } else {
         return false;
      }
   }

   private float getHeldLightStrength(Minecraft mc, ItemStack stack) {
      if (stack != null && !stack.func_190926_b()) {
         if (stack.func_77973_b() == Items.field_151129_at) {
            return 1.0F;
         } else {
            if (stack.func_77973_b() instanceof ItemBlock) {
               Block block = ((ItemBlock)stack.func_77973_b()).func_179223_d();
               if (block != null) {
                  BlockPos pos = new BlockPos(mc.field_71439_g.field_70165_t, mc.field_71439_g.field_70163_u + (double)mc.field_71439_g.func_70047_e(), mc.field_71439_g.field_70161_v);
                  IBlockState state = block.func_176223_P();
                  int light = block.getLightValue(state, mc.field_71441_e, pos);
                  return Math.max(0.0F, Math.min(1.0F, (float)light / 15.0F));
               }
            }

            return 0.0F;
         }
      } else {
         return 0.0F;
      }
   }

   private void load(Minecraft mc, ResourceLocation shader) {
      long now = System.currentTimeMillis();
      if (now >= this.nextRetryMs) {
         try {
            EntityRenderer er = mc.field_71460_t;
            if (er.func_147706_e() != null) {
               er.func_181022_b();
            }

            er.func_175069_a(shader);
            ShaderGroup sg = er.func_147706_e();
            if (sg != null) {
               int w = mc.field_71443_c;
               int h = mc.field_71440_d;
               sg.func_148026_a(w, h);
               this.lastW = w;
               this.lastH = h;
               this.applied = true;
               this.activeShader = shader;
               this.startNs = System.nanoTime();
               if (!this.fadingOut || this.fadeOutShader == null || !this.fadeOutShader.equals(shader)) {
                  this.fade = Math.max(this.fade, 0.0F);
               }
            } else {
               this.applied = false;
               this.activeShader = null;
            }
         } catch (Throwable var9) {
            this.nextRetryMs = System.currentTimeMillis() + 2000L;
            this.applied = false;
            this.activeShader = null;
         }

      }
   }

   private void stop(Minecraft mc) {
      if (mc != null && mc.field_71460_t != null) {
         ShaderGroup current = mc.field_71460_t.func_147706_e();
         if (current != null && this.applied) {
            mc.field_71460_t.func_181022_b();
         }

         this.applied = false;
         this.activeShader = null;
         this.fade = 0.0F;
         this.heldLightFade = 0.0F;
         this.fadingOut = false;
         this.fadeOutShader = null;
      }
   }

   private static List<Shader> getShaders(ShaderGroup shaderGroup) {
      return shaderGroup == null ? null : ((AccessorShaderGroup)shaderGroup).srp$getShaders();
   }

   private static void setUniformAll(ShaderGroup shaderGroup, String name, float value) {
      List<Shader> shaders = getShaders(shaderGroup);
      if (shaders != null) {
         for(Shader shader : shaders) {
            if (shader != null) {
               ShaderUniform uniform = shader.func_148043_c().func_147991_a(name);
               if (uniform != null) {
                  uniform.func_148090_a(value);
               }
            }
         }

      }
   }
}
