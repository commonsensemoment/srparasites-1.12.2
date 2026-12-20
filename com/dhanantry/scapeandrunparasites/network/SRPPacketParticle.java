package com.dhanantry.scapeandrunparasites.network;

import com.dhanantry.scapeandrunparasites.client.particle.ParticleSpawner;
import com.dhanantry.scapeandrunparasites.client.particle.SRPEnumParticle;
import io.netty.buffer.ByteBuf;
import java.util.Random;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class SRPPacketParticle implements IMessage {
   private double x;
   private double y;
   private double z;
   private float width;
   private float height;
   private byte type;

   public SRPPacketParticle() {
   }

   public SRPPacketParticle(double xx, double yy, double zz, float width, float height, byte particleType) {
      this.x = xx;
      this.y = yy;
      this.z = zz;
      this.width = width;
      this.height = height;
      this.type = particleType;
   }

   public void fromBytes(ByteBuf ByteBuf) {
      this.x = ByteBuf.readDouble();
      this.y = ByteBuf.readDouble();
      this.z = ByteBuf.readDouble();
      this.width = ByteBuf.readFloat();
      this.height = ByteBuf.readFloat();
      this.type = ByteBuf.readByte();
   }

   public void toBytes(ByteBuf ByteBuf) {
      ByteBuf.writeDouble(this.x);
      ByteBuf.writeDouble(this.y);
      ByteBuf.writeDouble(this.z);
      ByteBuf.writeFloat(this.width);
      ByteBuf.writeFloat(this.height);
      ByteBuf.writeByte(this.type);
   }

   public static class Handler implements IMessageHandler<SRPPacketParticle, IMessage> {
      public IMessage onMessage(SRPPacketParticle message, MessageContext ctx) {
         FMLCommonHandler.instance().getWorldThread(ctx.netHandler).func_152344_a(() -> this.handle(message, ctx));
         return null;
      }

      private void handle(SRPPacketParticle message, MessageContext ctx) {
         Random rand = new Random();
         switch (message.type) {
            case 1:
               this.spawnParticles(SRPEnumParticle.GSPLASH, rand, message, 0, 0, 0);
               break;
            case 2:
               for(int i = 0; i <= 3; ++i) {
                  this.spawnParticles(SRPEnumParticle.GCLOUD, rand, message, 0, 0, 0);
               }
               break;
            case 3:
               for(int i = 0; i <= 5; ++i) {
                  this.spawnParticles(SRPEnumParticle.RHAPPY, rand, message, 0, 0, 0);
               }
               break;
            case 4:
               for(int i = 0; i <= 23; ++i) {
                  this.spawnParticles(SRPEnumParticle.GCLOUD, rand, message, 125, 227, 118);
               }
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            default:
               break;
            case 10:
               this.spawnParticles(SRPEnumParticle.GSPLASH, rand, message, 0, 0, 0);
               this.spawnParticles(SRPEnumParticle.GSPLASH, rand, message, 0, 0, 0);
               this.spawnParticles(SRPEnumParticle.GSPLASH, rand, message, 0, 0, 0);

               for(int i = 0; i <= 20; ++i) {
                  if (i % 5 == 0) {
                     this.spawnParticlesGore(message, rand, SRPEnumParticle.GSPLASH, 0, -1, -1);
                  }
               }

               for(int i = 0; i <= 20; ++i) {
                  if (i % 5 == 0) {
                     this.spawnParticles(SRPEnumParticle.GCLOUD, rand, message, 127, 0, 0);
                  }
               }
               break;
            case 11:
               for(int i = 0; i <= 160; ++i) {
                  if (i % 5 == 0) {
                     this.spawnParticlesGore(message, rand, SRPEnumParticle.GSPLASH, 0, -1, -1);
                  }
               }

               for(int i = 0; i <= 60; ++i) {
                  if (i % 5 == 0) {
                     this.spawnParticles(SRPEnumParticle.GCLOUD, rand, message, 127, 0, 0);
                  }
               }
               break;
            case 12:
               this.spawnParticles(SRPEnumParticle.RAGE, rand, message, 0, 0, 0);
         }

      }

      private void spawnParticles(SRPEnumParticle particleType, Random rand, SRPPacketParticle message, int r, int g, int b) {
         double d0 = rand.nextGaussian() * 0.02;
         double d1 = rand.nextGaussian() * 0.02;
         double d2 = rand.nextGaussian() * 0.02;
         ParticleSpawner.spawnParticle(particleType, message.x + (double)(rand.nextFloat() * message.width * 2.0F) - (double)message.width, message.y + (double)0.5F + (double)(rand.nextFloat() * message.height), message.z + (double)(rand.nextFloat() * message.width * 2.0F) - (double)message.width, d0, d1, d2, r, g, b);
      }

      private void spawnParticlesGore(SRPPacketParticle message, Random ran, SRPEnumParticle particleType, int r, int g, int b) {
         this.spawnParticlesGore(message, ran, particleType, r, g, b, (double)1.0F, (double)4.0F);
      }

      private void spawnParticlesGore(SRPPacketParticle message, Random ran, SRPEnumParticle particleType, int r, int g, int b, double xF, double yF) {
         Random rand = new Random();
         double d0 = (double)((float)message.x + rand.nextFloat());
         double d1 = (double)((float)message.y + rand.nextFloat());
         double d2 = (double)((float)message.z + rand.nextFloat());
         double d3 = d0 - message.x;
         double d4 = d1 - message.y;
         double d5 = d2 - message.z;
         double d6 = (double)MathHelper.func_76133_a(d3 * d3 + d4 * d4 + d5 * d5);
         d3 /= d6;
         d4 /= d6;
         d5 /= d6;
         double d7 = (double)0.5F / (d6 / (double)4.0F + 0.1);
         d7 *= (double)(rand.nextFloat() * rand.nextFloat() + 0.3F);
         d3 = d3 * d7 * xF;
         d4 = d4 * d7 * yF;
         d5 = d5 * d7 * xF;
         d3 = Math.min(d3, 0.2) * (Math.random() * (double)2.0F - (double)1.0F);
         d4 = Math.min(d4, 0.6) * (Math.random() * (double)2.0F - (double)1.0F);
         d5 = Math.min(d5, 0.2) * (Math.random() * (double)2.0F - (double)1.0F);
         ParticleSpawner.spawnParticle(particleType, message.x, message.y + 0.2 + (double)1.0F, message.z, d3, d4, d5, r, g, b);
      }
   }
}
