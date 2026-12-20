package com.dhanantry.scapeandrunparasites.client.particle;

import net.minecraft.client.particle.Particle;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;

public class ParticlePure extends Particle {
   public static final int KIND_WAVE = 0;
   public static final int KIND_PULSE = 1;
   private final double cx;
   private final double cy;
   private final double cz;
   private final int kind;
   private double angle;
   private double radius;
   private double omega;
   private double up;
   private double out;
   private float startScale;

   public ParticlePure(World world, double x, double y, double z, int kind, TextureAtlasSprite sprite) {
      super(world, x, y, z, (double)0.0F, (double)0.0F, (double)0.0F);
      this.cx = x;
      this.cy = y;
      this.cz = z;
      this.kind = kind;
      this.field_70547_e = 22 + this.field_187136_p.nextInt(14);
      this.field_190017_n = false;
      this.field_70545_g = 0.0F;
      this.field_82339_as = 0.95F;
      this.angle = this.field_187136_p.nextDouble() * Math.PI * (double)2.0F;
      this.radius = 0.15 + this.field_187136_p.nextDouble() * (double)0.25F;
      this.omega = 0.2 + this.field_187136_p.nextDouble() * 0.2;
      this.up = 0.01 + this.field_187136_p.nextDouble() * 0.02;
      this.out = 0.07 + this.field_187136_p.nextDouble() * 0.05;
      this.startScale = 0.9F + this.field_187136_p.nextFloat() * 0.5F;
      this.field_70544_f = 0.0F;
      this.func_187117_a(sprite);
      this.field_187126_f += (this.field_187136_p.nextDouble() - (double)0.5F) * 0.05;
      this.field_187127_g += this.field_187136_p.nextDouble() * 0.03;
      this.field_187128_h += (this.field_187136_p.nextDouble() - (double)0.5F) * 0.05;
   }

   public int func_189214_a(float p_189214_1_) {
      float f = ((float)this.field_70546_d + p_189214_1_) / (float)this.field_70547_e;
      f = MathHelper.func_76131_a(f, 0.0F, 1.0F);
      int i = super.func_189214_a(p_189214_1_);
      int j = i & 255;
      int k = i >> 16 & 255;
      j += (int)(f * 15.0F * 16.0F);
      if (j > 240) {
         j = 240;
      }

      return j | k << 16;
   }

   public void func_189213_a() {
      this.field_187123_c = this.field_187126_f;
      this.field_187124_d = this.field_187127_g;
      this.field_187125_e = this.field_187128_h;
      int age = this.field_70546_d++;
      if (age >= this.field_70547_e) {
         this.func_187112_i();
      } else {
         float t = (float)age / (float)this.field_70547_e;
         float easeIn = (float)Math.min((double)1.0F, (double)t * (double)8.0F);
         float easeOut = (float)((double)1.0F - Math.max((double)0.0F, (double)(t - 0.5F) * (double)2.0F));
         this.field_70544_f = this.startScale * easeIn * easeOut;
         this.field_82339_as = 0.95F * easeOut + 0.05F;
         if (age % 4 == 0 && this.field_187136_p.nextBoolean()) {
            TextureAtlasSprite alt = SRPParticleRegistry.randPureSprite(this.field_187136_p);
            if (alt != null) {
               this.func_187117_a(alt);
            }
         }

         if (this.kind == 0) {
            this.angle += this.omega;
            this.radius *= 0.992;
            double sx = Math.cos(this.angle) * this.radius;
            double sz = Math.sin(this.angle) * this.radius;
            double wob = Math.sin((double)age * 0.2 + this.angle) * 0.01;
            this.field_187126_f = this.cx + sx + wob;
            this.field_187128_h = this.cz + sz - wob;
            this.field_187127_g += this.up;
         } else {
            double theta = this.angle;
            double r = (double)age * this.out;
            double curl = Math.sin((double)age * (double)0.25F) * 0.06;
            double sx = Math.cos(theta) * r - Math.sin(theta) * curl;
            double sz = Math.sin(theta) * r + Math.cos(theta) * curl;
            this.field_187126_f = this.cx + sx;
            this.field_187128_h = this.cz + sz;
            this.field_187127_g = this.cy + Math.sin((double)age * (double)0.25F) * 0.03;
         }

      }
   }

   public int func_70537_b() {
      return 1;
   }
}
