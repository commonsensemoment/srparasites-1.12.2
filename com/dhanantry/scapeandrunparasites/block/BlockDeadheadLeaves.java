package com.dhanantry.scapeandrunparasites.block;

import com.dhanantry.scapeandrunparasites.SRPMain;
import com.dhanantry.scapeandrunparasites.client.IModelSRP;
import com.dhanantry.scapeandrunparasites.init.SRPBlocks;
import com.dhanantry.scapeandrunparasites.init.SRPItems;
import java.util.Objects;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLiving.SpawnPlacementType;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class BlockDeadheadLeaves extends Block implements IModelSRP {
   public static final PropertyBool DECAYABLE = PropertyBool.func_177716_a("decayable");
   public static final PropertyBool CHECK_DECAY = PropertyBool.func_177716_a("check_decay");
   public static final PropertyBool SNOWY = PropertyBool.func_177716_a("snowy");
   private int[] surroundings;

   public BlockDeadheadLeaves(String name) {
      super(Material.field_151584_j);
      this.setRegistryName(name);
      this.func_149663_c("srparasites." + name);
      this.func_149647_a(SRPMain.SRP_CREATIVETAB);
      this.func_149711_c(0.2F);
      this.func_149713_g(1);
      this.func_149672_a(SoundType.field_185850_c);
      this.func_149675_a(true);
      this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a(DECAYABLE, true).func_177226_a(CHECK_DECAY, false).func_177226_a(SNOWY, false));
      SRPBlocks.SRP_BLOCKS.add(this);
      SRPItems.SRP_ITEMS.add((new ItemBlock(this)).setRegistryName((ResourceLocation)Objects.requireNonNull(this.getRegistryName())));
   }

   public void func_180650_b(World world, BlockPos pos, IBlockState state, Random rand) {
      if (!world.field_72995_K) {
         if ((Boolean)state.func_177229_b(CHECK_DECAY) && (Boolean)state.func_177229_b(DECAYABLE)) {
            int decayDistance = 7;
            int checkRadius = decayDistance + 1;
            int arraySize = 32;
            int arrayArea = arraySize * arraySize;
            int arrayCenter = arraySize / 2;
            if (this.surroundings == null) {
               this.surroundings = new int[arraySize * arraySize * arraySize];
            }

            if (world.func_175707_a(pos.func_177982_a(-checkRadius, -checkRadius, -checkRadius), pos.func_177982_a(checkRadius, checkRadius, checkRadius))) {
               BlockPos.MutableBlockPos mutablePos = new BlockPos.MutableBlockPos();

               for(int x = -decayDistance; x <= decayDistance; ++x) {
                  for(int y = -decayDistance; y <= decayDistance; ++y) {
                     for(int z = -decayDistance; z <= decayDistance; ++z) {
                        mutablePos.func_181079_c(pos.func_177958_n() + x, pos.func_177956_o() + y, pos.func_177952_p() + z);
                        IBlockState checkState = world.func_180495_p(mutablePos);
                        Block checkBlock = checkState.func_177230_c();
                        int index = (x + arrayCenter) * arrayArea + (y + arrayCenter) * arraySize + z + arrayCenter;
                        if (checkBlock.canSustainLeaves(checkState, world, mutablePos)) {
                           this.surroundings[index] = 0;
                        } else if (checkBlock.isLeaves(checkState, world, mutablePos)) {
                           this.surroundings[index] = -2;
                        } else {
                           this.surroundings[index] = -1;
                        }
                     }
                  }
               }

               for(int distance = 1; distance <= decayDistance; ++distance) {
                  for(int x = -decayDistance; x <= decayDistance; ++x) {
                     for(int y = -decayDistance; y <= decayDistance; ++y) {
                        for(int z = -decayDistance; z <= decayDistance; ++z) {
                           int index = (x + arrayCenter) * arrayArea + (y + arrayCenter) * arraySize + z + arrayCenter;
                           if (this.surroundings[index] == distance - 1) {
                              if (this.surroundings[index - arrayArea] == -2) {
                                 this.surroundings[index - arrayArea] = distance;
                              }

                              if (this.surroundings[index + arrayArea] == -2) {
                                 this.surroundings[index + arrayArea] = distance;
                              }

                              if (this.surroundings[index - arraySize] == -2) {
                                 this.surroundings[index - arraySize] = distance;
                              }

                              if (this.surroundings[index + arraySize] == -2) {
                                 this.surroundings[index + arraySize] = distance;
                              }

                              if (this.surroundings[index - 1] == -2) {
                                 this.surroundings[index - 1] = distance;
                              }

                              if (this.surroundings[index + 1] == -2) {
                                 this.surroundings[index + 1] = distance;
                              }
                           }
                        }
                     }
                  }
               }

               int centerIndex = arrayCenter * arrayArea + arrayCenter * arraySize + arrayCenter;
               if (this.surroundings[centerIndex] >= 0) {
                  world.func_180501_a(pos, state.func_177226_a(CHECK_DECAY, false), 4);
               } else {
                  world.func_175655_b(pos, true);
               }

            }
         }
      }
   }

   public void beginLeavesDecay(IBlockState state, World world, BlockPos pos) {
      if ((Boolean)state.func_177229_b(DECAYABLE) && !(Boolean)state.func_177229_b(CHECK_DECAY)) {
         world.func_180501_a(pos, state.func_177226_a(CHECK_DECAY, true), 4);
      }

   }

   public boolean isLeaves(IBlockState state, IBlockAccess world, BlockPos pos) {
      return true;
   }

   public boolean func_149662_c(IBlockState state) {
      return false;
   }

   public boolean func_149686_d(IBlockState state) {
      return true;
   }

   public boolean func_176214_u(IBlockState state) {
      return false;
   }

   public IBlockState func_176221_a(IBlockState state, IBlockAccess world, BlockPos pos) {
      IBlockState above = world.func_180495_p(pos.func_177984_a());
      boolean snowy = above.func_177230_c() == Blocks.field_150433_aE || above.func_177230_c() == Blocks.field_150431_aC;
      return state.func_177226_a(SNOWY, snowy);
   }

   public int func_176201_c(IBlockState state) {
      int meta = 0;
      if ((Boolean)state.func_177229_b(DECAYABLE)) {
         meta |= 1;
      }

      if ((Boolean)state.func_177229_b(CHECK_DECAY)) {
         meta |= 2;
      }

      return meta;
   }

   public IBlockState func_176203_a(int meta) {
      return this.func_176223_P().func_177226_a(DECAYABLE, (meta & 1) != 0).func_177226_a(CHECK_DECAY, (meta & 2) != 0);
   }

   protected BlockStateContainer func_180661_e() {
      return new BlockStateContainer(this, new IProperty[]{DECAYABLE, CHECK_DECAY, SNOWY});
   }

   public Item func_180660_a(IBlockState state, Random rand, int fortune) {
      return Item.func_111206_d("srparasites:parasitesapling");
   }

   public int func_149745_a(Random random) {
      return random.nextInt(20) == 0 ? 1 : 0;
   }

   public int func_180651_a(IBlockState state) {
      return 4;
   }

   public boolean canCreatureSpawn(IBlockState state, IBlockAccess world, BlockPos pos, EntityLiving.SpawnPlacementType type) {
      return type == SpawnPlacementType.ON_GROUND;
   }

   public boolean func_149700_E() {
      return true;
   }

   public void registerModels() {
      SRPMain.proxy.modelReg(Item.func_150898_a(this), 0, "inventory");
   }

   @SideOnly(Side.CLIENT)
   public BlockRenderLayer func_180664_k() {
      return BlockRenderLayer.CUTOUT_MIPPED;
   }
}
