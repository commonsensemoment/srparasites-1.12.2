package com.dhanantry.scapeandrunparasites.block;

import com.dhanantry.scapeandrunparasites.init.SRPBlocks;
import com.dhanantry.scapeandrunparasites.tileentity.TileEntityNodeRelay;
import com.dhanantry.scapeandrunparasites.tileentity.TileEntityRelayController;
import java.util.Random;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class BlockNodeRelay extends Block {
   private static final AxisAlignedBB NODE_AABB;

   public BlockNodeRelay(String name) {
      super(Material.field_151573_f);
      this.func_149711_c(3.0F);
      this.func_149752_b(10.0F);
      this.setRegistryName(name);
      this.func_149663_c("srparasites." + name);
      this.func_149713_g(0);
      this.func_149647_a((CreativeTabs)null);
      SRPBlocks.SRP_BLOCKS.add(this);
   }

   public boolean hasTileEntity(IBlockState state) {
      return true;
   }

   public TileEntity createTileEntity(World world, IBlockState state) {
      return new TileEntityNodeRelay();
   }

   public EnumBlockRenderType func_149645_b(IBlockState state) {
      return EnumBlockRenderType.INVISIBLE;
   }

   public boolean func_149662_c(IBlockState state) {
      return false;
   }

   public boolean func_149686_d(IBlockState state) {
      return false;
   }

   public AxisAlignedBB func_185496_a(IBlockState state, IBlockAccess source, BlockPos pos) {
      return NODE_AABB;
   }

   @Nullable
   public AxisAlignedBB func_180646_a(IBlockState state, IBlockAccess worldIn, BlockPos pos) {
      return NODE_AABB;
   }

   public boolean func_176205_b(IBlockAccess worldIn, BlockPos pos) {
      return false;
   }

   public boolean func_176209_a(IBlockState state, boolean hitIfLiquid) {
      return true;
   }

   public float func_176195_g(IBlockState state, World worldIn, BlockPos pos) {
      return 3.0F;
   }

   public float func_149638_a(Entity exploder) {
      return 10.0F;
   }

   @SideOnly(Side.CLIENT)
   public boolean addDestroyEffects(World world, BlockPos pos, ParticleManager manager) {
      return true;
   }

   @SideOnly(Side.CLIENT)
   public boolean addHitEffects(IBlockState state, World world, RayTraceResult target, ParticleManager manager) {
      return true;
   }

   public boolean func_180639_a(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
      if (world.field_72995_K) {
         return true;
      } else {
         TileEntity te = world.func_175625_s(pos);
         if (te instanceof TileEntityNodeRelay) {
            BlockPos controllerPos = ((TileEntityNodeRelay)te).getControllerPos();
            if (controllerPos != null) {
               player.openGui("srparasites", 0, world, controllerPos.func_177958_n(), controllerPos.func_177956_o(), controllerPos.func_177952_p());
               return true;
            }
         }

         return false;
      }
   }

   private void tryDismantle(World world, BlockPos nodePos, @Nullable EntityPlayer player) {
      if (!world.field_72995_K) {
         TileEntity te = world.func_175625_s(nodePos);
         if (te instanceof TileEntityNodeRelay) {
            BlockPos ctrlPos = ((TileEntityNodeRelay)te).getControllerPos();
            TileEntityRelayController controller = null;
            if (ctrlPos != null && world.func_175667_e(ctrlPos)) {
               TileEntity cte = world.func_175625_s(ctrlPos);
               if (cte instanceof TileEntityRelayController) {
                  controller = (TileEntityRelayController)cte;
               }
            }

            if (controller == null) {
               controller = this.findNearbyController(world, nodePos, 8);
            }

            if (controller != null) {
               controller.dismantle();
            } else if (player != null) {
               player.func_146105_b(new TextComponentString("Relay controller missing or unloaded."), true);
            }

         }
      }
   }

   @Nullable
   private TileEntityRelayController findNearbyController(World world, BlockPos origin, int radius) {
      for(int dx = -radius; dx <= radius; ++dx) {
         for(int dy = -radius; dy <= radius; ++dy) {
            for(int dz = -radius; dz <= radius; ++dz) {
               BlockPos p = origin.func_177982_a(dx, dy, dz);
               if (world.func_175667_e(p)) {
                  TileEntity te = world.func_175625_s(p);
                  if (te instanceof TileEntityRelayController) {
                     return (TileEntityRelayController)te;
                  }
               }
            }
         }
      }

      return null;
   }

   public void func_176208_a(World world, BlockPos pos, IBlockState state, EntityPlayer player) {
      this.tryDismantle(world, pos, player);
      super.func_176208_a(world, pos, state, player);
   }

   public void func_180663_b(World worldIn, BlockPos pos, IBlockState state) {
      this.tryDismantle(worldIn, pos, (EntityPlayer)null);
      super.func_180663_b(worldIn, pos, state);
   }

   public ItemStack func_185473_a(World worldIn, BlockPos pos, IBlockState state) {
      return ItemStack.field_190927_a;
   }

   public int func_149745_a(Random random) {
      return 0;
   }

   static {
      NODE_AABB = field_185505_j;
   }
}
