package com.dhanantry.scapeandrunparasites.block;

import com.dhanantry.scapeandrunparasites.entity.monster.deterrent.nexus.EntityDod;
import com.dhanantry.scapeandrunparasites.entity.monster.deterrent.nexus.EntityDodSII;
import com.dhanantry.scapeandrunparasites.entity.monster.deterrent.nexus.EntityDodSIII;
import com.dhanantry.scapeandrunparasites.entity.monster.deterrent.nexus.EntityDodSIV;
import com.dhanantry.scapeandrunparasites.util.LangHelper;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockNodeLamp extends BlockBase {
   public static final PropertyBool POWERED = PropertyBool.func_177716_a("powered");
   public static final PropertyInteger RANGE_LEVEL = PropertyInteger.func_177719_a("range_level", 0, 5);

   public BlockNodeLamp() {
      super(Material.field_151591_t, "node_redstone_lamp", 0.3F, true, true);
      this.func_149672_a(SoundType.field_185853_f);
      this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a(POWERED, false).func_177226_a(RANGE_LEVEL, 0));
      this.func_149675_a(true);
   }

   protected BlockStateContainer func_180661_e() {
      return new BlockStateContainer(this, new IProperty[]{POWERED, RANGE_LEVEL});
   }

   public IBlockState func_176203_a(int meta) {
      boolean powered = (meta & 8) != 0;
      int level = meta & 7;
      return this.func_176223_P().func_177226_a(POWERED, powered).func_177226_a(RANGE_LEVEL, level);
   }

   public int func_176201_c(IBlockState state) {
      int meta = (Integer)state.func_177229_b(RANGE_LEVEL);
      if ((Boolean)state.func_177229_b(POWERED)) {
         meta |= 8;
      }

      return meta;
   }

   public boolean func_149744_f(IBlockState state) {
      return false;
   }

   public int func_180656_a(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing side) {
      return 0;
   }

   public int func_176211_b(IBlockState state, IBlockAccess world, BlockPos pos, EnumFacing side) {
      return 0;
   }

   public boolean func_149740_M(IBlockState state) {
      return true;
   }

   public int func_180641_l(IBlockState state, World world, BlockPos pos) {
      return (Integer)state.func_177229_b(RANGE_LEVEL) * 3;
   }

   public void func_180650_b(World world, BlockPos pos, IBlockState state, Random rand) {
      if (!world.field_72995_K) {
         this.updateLampState(world, pos, state);
         world.func_175684_a(pos, this, 100);
      }

   }

   public void func_176213_c(World world, BlockPos pos, IBlockState state) {
      super.func_176213_c(world, pos, state);
      if (!world.field_72995_K) {
         this.updateLampState(world, pos, state);
         world.func_175684_a(pos, this, 20);
      }

   }

   public void func_189540_a(IBlockState state, World world, BlockPos pos, Block blockIn, BlockPos fromPos) {
      if (!world.field_72995_K) {
         this.updateLampState(world, pos, state);
      }

   }

   private boolean updateLampState(World world, BlockPos pos, IBlockState state) {
      int newLevel = 0;
      List<Entity> entities = world.func_72872_a(Entity.class, (new AxisAlignedBB(pos)).func_186662_g((double)250.0F));
      double nearestDistSq = Double.MAX_VALUE;

      for(Entity e : entities) {
         if (e != null && e.func_70089_S() && (e instanceof EntityDod || e instanceof EntityDodSII || e instanceof EntityDodSIII || e instanceof EntityDodSIV)) {
            double distSq = e.func_174818_b(pos);
            if (distSq < nearestDistSq) {
               nearestDistSq = distSq;
            }
         }
      }

      if (nearestDistSq <= (double)2500.0F) {
         newLevel = 5;
      } else if (nearestDistSq <= (double)5625.0F) {
         newLevel = 4;
      } else if (nearestDistSq <= (double)10000.0F) {
         newLevel = 3;
      } else if (nearestDistSq <= (double)22500.0F) {
         newLevel = 2;
      } else if (nearestDistSq <= (double)40000.0F) {
         newLevel = 1;
      } else if (nearestDistSq <= (double)62500.0F) {
         newLevel = 0;
      }

      boolean powered = newLevel > 0;
      boolean changed = powered != (Boolean)state.func_177229_b(POWERED) || newLevel != (Integer)state.func_177229_b(RANGE_LEVEL);
      if (changed) {
         world.func_180501_a(pos, state.func_177226_a(POWERED, powered).func_177226_a(RANGE_LEVEL, newLevel), 3);
         world.func_175664_x(pos);
         world.func_175666_e(pos, this);
      }

      return changed;
   }

   private static String distanceColored(int displayTier) {
      switch (displayTier) {
         case 0:
         default:
            return "§70";
         case 1:
            return "§c1";
         case 2:
            return "§62";
         case 3:
            return "§e3";
         case 4:
            return "§a4";
         case 5:
            return "§25";
      }
   }

   public boolean func_180639_a(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
      if (world.field_72995_K) {
         return true;
      } else {
         boolean powered = (Boolean)state.func_177229_b(POWERED);
         int maxStrength = 0;
         double nearestDistSq = Double.MAX_VALUE;

         for(Entity e : world.func_72872_a(Entity.class, (new AxisAlignedBB(pos)).func_186662_g((double)250.0F))) {
            if (e != null && e.func_70089_S()) {
               int s = 0;
               if (e instanceof EntityDod) {
                  s = 1;
               } else if (e instanceof EntityDodSII) {
                  s = 2;
               } else if (e instanceof EntityDodSIII) {
                  s = 3;
               } else if (e instanceof EntityDodSIV) {
                  s = 4;
               }

               if (s > 0) {
                  if (s > maxStrength) {
                     maxStrength = s;
                  }

                  double d = e.func_174818_b(pos);
                  if (d < nearestDistSq) {
                     nearestDistSq = d;
                  }
               }
            }
         }

         int distanceTierRaw = 0;
         if (nearestDistSq != Double.MAX_VALUE) {
            if (nearestDistSq <= (double)2500.0F) {
               distanceTierRaw = 5;
            } else if (nearestDistSq <= (double)5625.0F) {
               distanceTierRaw = 4;
            } else if (nearestDistSq <= (double)10000.0F) {
               distanceTierRaw = 3;
            } else if (nearestDistSq <= (double)22500.0F) {
               distanceTierRaw = 2;
            } else if (nearestDistSq <= (double)40000.0F) {
               distanceTierRaw = 1;
            } else if (nearestDistSq <= (double)62500.0F) {
               distanceTierRaw = 0;
            }
         }

         if (!powered) {
            maxStrength = 0;
            distanceTierRaw = 0;
         }

         int displayDistanceTier = distanceTierRaw == 0 ? 0 : 6 - distanceTierRaw;
         String strengthLabel = maxStrength == 0 ? "0" : LangHelper.toRoman(maxStrength);
         String distanceLabel = distanceColored(displayDistanceTier);
         player.func_145747_a(new TextComponentTranslation("message.srparasites.node_lamp.strength", new Object[]{strengthLabel}));
         player.func_145747_a(new TextComponentTranslation("message.srparasites.node_lamp.distance", new Object[]{distanceLabel}));
         return true;
      }
   }
}
