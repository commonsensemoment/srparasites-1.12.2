package com.dhanantry.scapeandrunparasites.block;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.pathfinding.Path;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ITickable;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class TileEntityParasiteBarrier extends TileEntity implements ITickable {
   private int centerChunkX;
   private int centerChunkZ;
   private int radiusChunks = 1;
   private final Map<Integer, Integer> insideTicks = new HashMap();

   public void initCenterFromPos(BlockPos pos) {
      this.centerChunkX = pos.func_177958_n() >> 4;
      this.centerChunkZ = pos.func_177952_p() >> 4;
      this.notifySync();
   }

   public int getRadiusChunks() {
      return this.radiusChunks;
   }

   public void setRadiusChunks(int r) {
      r = Math.max(1, Math.min(10, r));
      if (r != this.radiusChunks) {
         this.radiusChunks = r;
         this.notifySync();
         this.scrubMobsAroundField();
      }

   }

   public int[] currentWorldBounds() {
      int r = this.radiusChunks;
      int minChunkX = this.centerChunkX - r;
      int maxChunkX = this.centerChunkX + r;
      int minChunkZ = this.centerChunkZ - r;
      int maxChunkZ = this.centerChunkZ + r;
      int minX = minChunkX * 16;
      int maxX = (maxChunkX + 1) * 16 - 1;
      int minZ = minChunkZ * 16;
      int maxZ = (maxChunkZ + 1) * 16 - 1;
      return new int[]{minX, maxX, minZ, maxZ};
   }

   private boolean isInside(int[] bb, Entity e) {
      double x = e.field_70165_t;
      double z = e.field_70161_v;
      return x >= (double)bb[0] && x <= (double)bb[1] && z >= (double)bb[2] && z <= (double)bb[3];
   }

   private boolean isSRP(Entity e) {
      String n = e.getClass().getName();
      return n.startsWith("com.dhanantry.scapeandrunparasites") || n.contains(".srparasites.");
   }

   public void func_73660_a() {
      if (this.field_145850_b != null) {
         if (this.field_145850_b.field_72995_K) {
            this.spawnBorderParticlesClient();
         } else if (this.field_145850_b.func_82737_E() % 2L == 0L) {
            int[] bb = this.currentWorldBounds();
            AxisAlignedBB search = new AxisAlignedBB((double)(bb[0] - 48), (double)0.0F, (double)(bb[2] - 48), (double)(bb[1] + 48), (double)this.field_145850_b.func_72800_K(), (double)(bb[3] + 48));

            for(EntityLiving attacker : this.field_145850_b.func_72872_a(EntityLiving.class, search)) {
               this.clearCrossFactionAggroIfTargetInside(attacker, bb);
            }

            List<Entity> list = this.field_145850_b.func_175647_a(Entity.class, search, this::isSRP);
            if (list.isEmpty()) {
               this.insideTicks.clear();
            } else {
               for(Entity e : list) {
                  this.clearAggroIfTargetInside(e, bb);
                  this.clearPathIfTouchesInside(e, bb);
                  if (this.isInside(bb, e)) {
                     this.pushOrTeleportOutside(bb, e);
                     if (this.isInside(bb, e)) {
                        int t = (Integer)this.insideTicks.getOrDefault(e.func_145782_y(), 0) + 2;
                        if (t >= 100) {
                           this.pushOrTeleportOutside(bb, e);
                           this.pushOrTeleportOutside(bb, e);
                           t = 0;
                        }

                        this.insideTicks.put(e.func_145782_y(), t);
                     } else {
                        this.insideTicks.remove(e.func_145782_y());
                     }
                  } else {
                     this.insideTicks.remove(e.func_145782_y());
                  }
               }

            }
         }
      }
   }

   public void scrubMobsAroundField() {
      if (this.field_145850_b != null && !this.field_145850_b.field_72995_K) {
         int[] bb = this.currentWorldBounds();
         AxisAlignedBB search = new AxisAlignedBB((double)(bb[0] - 48), (double)0.0F, (double)(bb[2] - 48), (double)(bb[1] + 48), (double)this.field_145850_b.func_72800_K(), (double)(bb[3] + 48));

         for(Entity e : this.field_145850_b.func_175647_a(Entity.class, search, this::isSRP)) {
            this.clearAggroIfTargetInside(e, bb);
            this.clearPathIfTouchesInside(e, bb);
         }

      }
   }

   private void clearCrossFactionAggroIfTargetInside(EntityLiving attacker, int[] bb) {
      EntityLivingBase tgt = attacker.func_70638_az();
      if (tgt == null) {
         tgt = attacker.func_70643_av();
      }

      if (tgt != null) {
         boolean targetInside = tgt.field_70165_t >= (double)bb[0] && tgt.field_70165_t <= (double)bb[1] && tgt.field_70161_v >= (double)bb[2] && tgt.field_70161_v <= (double)bb[3];
         if (targetInside) {
            boolean attackerIsSRP = this.isSRP(attacker);
            boolean targetIsSRP = this.isSRP(tgt);
            if (attackerIsSRP || targetIsSRP) {
               attacker.func_70624_b((EntityLivingBase)null);
               attacker.func_70604_c((EntityLivingBase)null);
               if (attacker.func_70661_as() != null) {
                  attacker.func_70661_as().func_75499_g();
               }
            }

         }
      }
   }

   private void clearAggroIfTargetInside(Entity e, int[] bb) {
      if (e instanceof EntityLiving) {
         EntityLiving el = (EntityLiving)e;
         EntityLivingBase tgt = el.func_70638_az();
         if (tgt != null && this.isInside(bb, tgt)) {
            el.func_70624_b((EntityLivingBase)null);
            el.func_70604_c((EntityLivingBase)null);
            if (el.func_70661_as() != null) {
               el.func_70661_as().func_75499_g();
            }

         } else {
            EntityLivingBase rev = el.func_70643_av();
            if (rev != null && this.isInside(bb, rev)) {
               el.func_70604_c((EntityLivingBase)null);
               if (el.func_70661_as() != null) {
                  el.func_70661_as().func_75499_g();
               }
            }

         }
      }
   }

   private void clearPathIfTouchesInside(Entity e, int[] bb) {
      if (e instanceof EntityLiving) {
         EntityLiving el = (EntityLiving)e;
         if (el.func_70661_as() != null) {
            Path path = el.func_70661_as().func_75505_d();
            if (path != null) {
               int n = path.func_75874_d();

               for(int i = 0; i < n; ++i) {
                  PathPoint p = path.func_75877_a(i);
                  if (p != null && p.field_75839_a >= bb[0] && p.field_75839_a <= bb[1] && p.field_75838_c >= bb[2] && p.field_75838_c <= bb[3]) {
                     el.func_70661_as().func_75499_g();
                     if (el.func_70638_az() != null && this.isInside(bb, el.func_70638_az())) {
                        el.func_70624_b((EntityLivingBase)null);
                        el.func_70604_c((EntityLivingBase)null);
                     }

                     return;
                  }
               }

            }
         }
      }
   }

   private void pushOrTeleportOutside(int[] bb, Entity e) {
      double x = e.field_70165_t;
      double z = e.field_70161_v;
      double dxMin = Math.abs(x - (double)bb[0]);
      double dxMax = Math.abs((double)bb[1] - x);
      double dzMin = Math.abs(z - (double)bb[2]);
      double dzMax = Math.abs((double)bb[3] - z);
      int edge = 0;
      double best = dxMin;
      if (dxMax < dxMin) {
         best = dxMax;
         edge = 1;
      }

      if (dzMin < best) {
         best = dzMin;
         edge = 2;
      }

      if (dzMax < best) {
         edge = 3;
      }

      double OUT = 0.6;
      double tx = x;
      double tz = z;
      if (edge == 0) {
         tx = (double)bb[0] - 0.6;
      } else if (edge == 1) {
         tx = (double)bb[1] + 0.6;
      } else if (edge == 2) {
         tz = (double)bb[2] - 0.6;
      } else {
         tz = (double)bb[3] + 0.6;
      }

      BlockPos top = this.field_145850_b.func_175672_r(new BlockPos(MathHelper.func_76128_c(tx), 0, MathHelper.func_76128_c(tz)));
      double ty = (double)top.func_177956_o() + 0.1;
      e.func_70107_b(tx, ty, tz);
      e.field_70159_w *= 0.1;
      e.field_70179_y *= 0.1;
      e.field_70181_x = Math.min(e.field_70181_x, (double)0.0F);
      e.field_70143_R = 0.0F;
   }

   @SideOnly(Side.CLIENT)
   private void spawnBorderParticlesClient() {
      EntityPlayerSP p = Minecraft.func_71410_x().field_71439_g;
      if (p != null) {
         ItemStack mh = p.func_184614_ca();
         ItemStack oh = p.func_184592_cb();
         Predicate<ItemStack> isBarrierItem = (st) -> {
            if (st != null && !st.func_190926_b()) {
               ResourceLocation rl = st.func_77973_b().getRegistryName();
               return rl != null && "srparasites".equals(rl.func_110624_b()) && "parasite_barrier".equals(rl.func_110623_a());
            } else {
               return false;
            }
         };
         if (isBarrierItem.test(mh) || isBarrierItem.test(oh)) {
            int[] bb = this.currentWorldBounds();
            int minX = bb[0];
            int maxX = bb[1];
            int minZ = bb[2];
            int maxZ = bb[3];
            int R = 48;
            int STEP = 2;
            double y = MathHelper.func_151237_a(p.field_70163_u, (double)2.0F, (double)(this.field_145850_b.func_72800_K() - 2));
            int px = MathHelper.func_76128_c(p.field_70165_t);
            int pz = MathHelper.func_76128_c(p.field_70161_v);
            int fromX = MathHelper.func_76125_a(px - 48, minX, maxX);
            int toX = MathHelper.func_76125_a(px + 48, minX, maxX);
            int fromZ = MathHelper.func_76125_a(pz - 48, minZ, maxZ);
            int toZ = MathHelper.func_76125_a(pz + 48, minZ, maxZ);
            double xA = (double)minX + (double)0.5F;
            double xB = (double)maxX + (double)0.5F;

            for(int z = fromZ; z <= toZ; z += 2) {
               double zz = (double)z + (double)0.5F;
               this.field_145850_b.func_175688_a(EnumParticleTypes.BARRIER, xA, y, zz, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
               this.field_145850_b.func_175688_a(EnumParticleTypes.BARRIER, xB, y, zz, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
            }

            double zA = (double)minZ + (double)0.5F;
            double zB = (double)maxZ + (double)0.5F;

            for(int x = fromX; x <= toX; x += 2) {
               double xx = (double)x + (double)0.5F;
               this.field_145850_b.func_175688_a(EnumParticleTypes.BARRIER, xx, y, zA, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
               this.field_145850_b.func_175688_a(EnumParticleTypes.BARRIER, xx, y, zB, (double)0.0F, (double)0.0F, (double)0.0F, new int[0]);
            }

         }
      }
   }

   private void notifySync() {
      if (this.field_145850_b != null) {
         IBlockState st = this.field_145850_b.func_180495_p(this.field_174879_c);
         this.field_145850_b.func_184138_a(this.field_174879_c, st, st, 3);
         this.func_70296_d();
      }
   }

   public NBTTagCompound func_189515_b(NBTTagCompound nbt) {
      super.func_189515_b(nbt);
      nbt.func_74768_a("centerChunkX", this.centerChunkX);
      nbt.func_74768_a("centerChunkZ", this.centerChunkZ);
      nbt.func_74768_a("radiusChunks", this.radiusChunks);
      return nbt;
   }

   public void func_145839_a(NBTTagCompound nbt) {
      super.func_145839_a(nbt);
      this.centerChunkX = nbt.func_74762_e("centerChunkX");
      this.centerChunkZ = nbt.func_74762_e("centerChunkZ");
      int r = nbt.func_74762_e("radiusChunks");
      this.radiusChunks = Math.max(1, Math.min(10, r == 0 ? 1 : r));
   }

   public NBTTagCompound func_189517_E_() {
      return this.func_189515_b(new NBTTagCompound());
   }

   public void handleUpdateTag(NBTTagCompound nbt) {
      this.func_145839_a(nbt);
   }

   public SPacketUpdateTileEntity func_189518_D_() {
      return new SPacketUpdateTileEntity(this.field_174879_c, 0, this.func_189517_E_());
   }

   public void onDataPacket(NetworkManager net, SPacketUpdateTileEntity pkt) {
      this.handleUpdateTag(pkt.func_148857_g());
   }
}
