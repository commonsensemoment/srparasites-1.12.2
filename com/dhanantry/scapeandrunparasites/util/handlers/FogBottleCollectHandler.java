package com.dhanantry.scapeandrunparasites.util.handlers;

import com.dhanantry.scapeandrunparasites.init.SRPBlocks;
import com.dhanantry.scapeandrunparasites.init.SRPItems;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class FogBottleCollectHandler {
   @SubscribeEvent
   public void onRightClickItem(PlayerInteractEvent.RightClickItem event) {
      this.tryCollectFog(event.getWorld(), event.getEntityPlayer(), event.getHand(), event);
   }

   @SubscribeEvent
   public void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
      this.tryCollectFog(event.getWorld(), event.getEntityPlayer(), event.getHand(), event);
   }

   private void tryCollectFog(World world, EntityPlayer player, EnumHand hand, PlayerInteractEvent event) {
      if (world != null && player != null && hand != null) {
         ItemStack held = player.func_184586_b(hand);
         if (!held.func_190926_b() && held.func_77973_b() == Items.field_151069_bo) {
            BlockPos fogPos = this.findFogInLook(world, player);
            if (fogPos != null) {
               event.setCanceled(true);
               event.setCancellationResult(EnumActionResult.SUCCESS);
               if (!world.field_72995_K) {
                  if (!player.field_71075_bZ.field_75098_d) {
                     held.func_190918_g(1);
                  }

                  ItemStack fogBottle = new ItemStack(SRPItems.FOG_BOTTLE);
                  if (!player.field_71071_by.func_70441_a(fogBottle)) {
                     player.func_71019_a(fogBottle, false);
                  }

                  world.func_184133_a((EntityPlayer)null, fogPos, SoundEvents.field_187615_H, SoundCategory.BLOCKS, 1.0F, 1.0F);
                  world.func_180501_a(fogPos, Blocks.field_150350_a.func_176223_P(), 3);
               }
            }
         }
      }
   }

   private BlockPos findFogInLook(World world, EntityPlayer player) {
      double reach = (double)5.0F;
      if (player instanceof EntityPlayerMP) {
         reach = ((EntityPlayerMP)player).field_71134_c.getBlockReachDistance();
      }

      Vec3d eyes = player.func_174824_e(1.0F);
      Vec3d look = player.func_70676_i(1.0F);
      BlockPos lastPos = null;

      for(double d = (double)0.0F; d <= reach; d += 0.15) {
         Vec3d point = eyes.func_72441_c(look.field_72450_a * d, look.field_72448_b * d, look.field_72449_c * d);
         BlockPos pos = new BlockPos(point.field_72450_a, point.field_72448_b, point.field_72449_c);
         if (!pos.equals(lastPos)) {
            lastPos = pos;
            IBlockState state = world.func_180495_p(pos);
            if (state.func_177230_c() == SRPBlocks.ParasiteFog) {
               return pos;
            }
         }
      }

      return null;
   }
}
