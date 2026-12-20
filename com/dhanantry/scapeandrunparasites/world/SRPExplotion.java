package com.dhanantry.scapeandrunparasites.world;

import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityParasiteBase;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfig;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.util.List;
import java.util.Random;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.enchantment.EnchantmentProtection;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

/** @deprecated */
@Deprecated
public class SRPExplotion extends Explosion {
   private boolean causesFire;
   private boolean damagesTerrain;
   private Random random;
   private World world;
   private double x;
   private double y;
   private double z;
   private Entity exploder;
   private float size;
   private List<BlockPos> affectedBlockPositions;
   private Vec3d position;
   EntityParasiteBase shooterTwo;

   @SideOnly(Side.CLIENT)
   public SRPExplotion(World worldIn, Entity entityIn, double x, double y, double z, float size, List<BlockPos> affectedPositions) {
      this(worldIn, entityIn, x, y, z, size, false, true, affectedPositions);
   }

   @SideOnly(Side.CLIENT)
   public SRPExplotion(World worldIn, Entity entityIn, double x, double y, double z, float size, boolean causesFire, boolean damagesTerrain, List<BlockPos> affectedPositions) {
      this(worldIn, entityIn, x, y, z, size, causesFire, damagesTerrain);
      this.affectedBlockPositions.addAll(affectedPositions);
   }

   public SRPExplotion(World worldIn, Entity entityIn, double x, double y, double z, float size, boolean flaming, boolean damagesTerrain) {
      super(worldIn, entityIn, x, y, z, size, flaming, true);
      this.random = new Random();
      this.affectedBlockPositions = Lists.newArrayList();
      this.world = worldIn;
      this.exploder = entityIn;
      this.size = size;
      this.x = x;
      this.y = y;
      this.z = z;
      this.causesFire = flaming;
      this.damagesTerrain = damagesTerrain;
      this.position = new Vec3d(this.x, this.y, this.z);
      if (entityIn instanceof EntityParasiteBase) {
         this.shooterTwo = (EntityParasiteBase)entityIn;
      }

   }

   public void func_77278_a() {
      if (!this.world.field_72995_K) {
         Set<BlockPos> set = Sets.newHashSet();
         int i = 16;

         for(int j = 0; j < 16; ++j) {
            for(int k = 0; k < 16; ++k) {
               for(int l = 0; l < 16; ++l) {
                  if (j == 0 || j == 15 || k == 0 || k == 15 || l == 0 || l == 15) {
                     double d0 = (double)((float)j / 15.0F * 2.0F - 1.0F);
                     double d1 = (double)((float)k / 15.0F * 2.0F - 1.0F);
                     double d2 = (double)((float)l / 15.0F * 2.0F - 1.0F);
                     double d3 = Math.sqrt(d0 * d0 + d1 * d1 + d2 * d2);
                     d0 /= d3;
                     d1 /= d3;
                     d2 /= d3;
                     float f = this.size * (0.7F + this.world.field_73012_v.nextFloat() * 0.6F);
                     double d4 = this.x;
                     double d6 = this.y;
                     double d8 = this.z;

                     for(float f1 = 0.3F; f > 0.0F; f -= 0.22500001F) {
                        BlockPos blockpos = new BlockPos(d4, d6, d8);
                        IBlockState iblockstate = this.world.func_180495_p(blockpos);
                        if (iblockstate.func_185904_a() != Material.field_151579_a) {
                           float f2 = this.exploder != null ? this.exploder.func_180428_a(this, this.world, blockpos, iblockstate) : iblockstate.func_177230_c().getExplosionResistance(this.world, blockpos, (Entity)null, this);
                           f -= (f2 + 0.3F) * 0.3F;
                        }

                        if (f > 0.0F && (this.exploder == null || this.exploder.func_174816_a(this, this.world, blockpos, iblockstate, f))) {
                           set.add(blockpos);
                        }

                        d4 += d0 * (double)0.3F;
                        d6 += d1 * (double)0.3F;
                        d8 += d2 * (double)0.3F;
                     }
                  }
               }
            }
         }

         this.affectedBlockPositions.addAll(set);
         float f3 = this.size * 2.0F;
         int k1 = MathHelper.func_76128_c(this.x - (double)f3 - (double)1.0F);
         int l1 = MathHelper.func_76128_c(this.x + (double)f3 + (double)1.0F);
         int i2 = MathHelper.func_76128_c(this.y - (double)f3 - (double)1.0F);
         int i1 = MathHelper.func_76128_c(this.y + (double)f3 + (double)1.0F);
         int j2 = MathHelper.func_76128_c(this.z - (double)f3 - (double)1.0F);
         int j1 = MathHelper.func_76128_c(this.z + (double)f3 + (double)1.0F);
         List<Entity> list = this.world.func_72839_b(this.exploder, new AxisAlignedBB((double)k1, (double)i2, (double)j2, (double)l1, (double)i1, (double)j1));
         ForgeEventFactory.onExplosionDetonate(this.world, this, list, (double)f3);
         Vec3d vec3d = new Vec3d(this.x, this.y, this.z);

         for(int k2 = 0; k2 < list.size(); ++k2) {
            Entity entity = (Entity)list.get(k2);
            if ((!(entity instanceof EntityParasiteBase) || !SRPConfig.explotionDamPara) && !entity.func_180427_aV()) {
               double d12 = entity.func_70011_f(this.x, this.y, this.z) / (double)f3;
               if (d12 <= (double)1.0F) {
                  double d5 = entity.field_70165_t - this.x;
                  double d7 = entity.field_70163_u + (double)entity.func_70047_e() - this.y;
                  double d9 = entity.field_70161_v - this.z;
                  double d13 = (double)MathHelper.func_76133_a(d5 * d5 + d7 * d7 + d9 * d9);
                  if (d13 != (double)0.0F) {
                     d5 /= d13;
                     d7 /= d13;
                     d9 /= d13;
                     double d14 = (double)this.world.func_72842_a(vec3d, entity.func_174813_aQ());
                     double d10 = ((double)1.0F - d12) * d14;
                     entity.func_70097_a(DamageSource.func_94539_a(this), (float)((int)((d10 * d10 + d10) / (double)2.0F * (double)7.0F * (double)f3 + (double)1.0F)));
                     double d11 = d10;
                     if (entity instanceof EntityLivingBase) {
                        d11 = EnchantmentProtection.func_92092_a((EntityLivingBase)entity, d10);
                     }

                     entity.field_70159_w += d5 * d11;
                     entity.field_70181_x += d7 * d11;
                     entity.field_70179_y += d9 * d11;
                     if (entity instanceof EntityPlayer) {
                        EntityPlayer entityplayer = (EntityPlayer)entity;
                        if (!entityplayer.func_175149_v() && (!entityplayer.func_184812_l_() || !entityplayer.field_71075_bZ.field_75100_b)) {
                           this.func_77277_b().put(entityplayer, new Vec3d(d5 * d10, d7 * d10, d9 * d10));
                        }
                     }
                  }
               }
            }
         }

      }
   }

   public void func_77279_a(boolean spawnParticles) {
      this.world.func_184148_a((EntityPlayer)null, this.x, this.y, this.z, SoundEvents.field_187539_bB, SoundCategory.BLOCKS, 4.0F, (1.0F + (this.world.field_73012_v.nextFloat() - this.world.field_73012_v.nextFloat()) * 0.2F) * 0.7F);
      if (this.size >= 2.0F && this.damagesTerrain) {
         this.world.func_175688_a(EnumParticleTypes.EXPLOSION_HUGE, this.x, this.y, this.z, (double)1.0F, (double)0.0F, (double)0.0F, new int[0]);
      } else {
         this.world.func_175688_a(EnumParticleTypes.EXPLOSION_LARGE, this.x, this.y, this.z, (double)1.0F, (double)0.0F, (double)0.0F, new int[0]);
      }

      if (this.damagesTerrain) {
         for(BlockPos blockpos : this.affectedBlockPositions) {
            IBlockState iblockstate = this.world.func_180495_p(blockpos);
            Block block = iblockstate.func_177230_c();
            if (spawnParticles) {
               double d0 = (double)((float)blockpos.func_177958_n() + this.world.field_73012_v.nextFloat());
               double d1 = (double)((float)blockpos.func_177956_o() + this.world.field_73012_v.nextFloat());
               double d2 = (double)((float)blockpos.func_177952_p() + this.world.field_73012_v.nextFloat());
               double d3 = d0 - this.x;
               double d4 = d1 - this.y;
               double d5 = d2 - this.z;
               double d6 = (double)MathHelper.func_76133_a(d3 * d3 + d4 * d4 + d5 * d5);
               d3 /= d6;
               d4 /= d6;
               d5 /= d6;
               double d7 = (double)0.5F / (d6 / (double)this.size + 0.1);
               d7 *= (double)(this.world.field_73012_v.nextFloat() * this.world.field_73012_v.nextFloat() + 0.3F);
               d3 *= d7;
               d4 *= d7;
               d5 *= d7;
               this.world.func_175688_a(EnumParticleTypes.EXPLOSION_NORMAL, (d0 + this.x) / (double)2.0F, (d1 + this.y) / (double)2.0F, (d2 + this.z) / (double)2.0F, d3, d4, d5, new int[0]);
               this.world.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, d0, d1, d2, d3, d4, d5, new int[0]);
            }

            if (iblockstate.func_185904_a() != Material.field_151579_a) {
               if (block.func_149659_a(this) && this.shooterTwo != null) {
                  this.shooterTwo.addToBlockInv(block.getRegistryName().toString() + ";" + block.func_176201_c(iblockstate));
               }

               block.onBlockExploded(this.world, blockpos, this);
            }
         }
      }

      if (this.causesFire) {
         for(BlockPos blockpos1 : this.affectedBlockPositions) {
            if (this.world.func_180495_p(blockpos1).func_185904_a() == Material.field_151579_a && this.world.func_180495_p(blockpos1.func_177977_b()).func_185913_b() && this.random.nextInt(3) == 0) {
               this.world.func_175656_a(blockpos1, Blocks.field_150480_ab.func_176223_P());
            }
         }
      }

   }
}
