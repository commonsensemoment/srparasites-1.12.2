package com.dhanantry.scapeandrunparasites.util.handlers;

import com.dhanantry.scapeandrunparasites.entity.monster.derived.EntityKirin;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigMobs;
import java.util.List;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@EventBusSubscriber(
   modid = "srparasites"
)
public class KirinDebugAttackHandler {
   private static final ResourceLocation DEBUG_ITEM_ID = new ResourceLocation("srparasites", "itemmobspawner_kirin");
   public static boolean DEBUG_FORCE_ENABLE_KIRIN_ITEM = false;

   @SubscribeEvent
   public static void onRightClickItem(PlayerInteractEvent.RightClickItem event) {
      tryTrigger(event.getEntityPlayer(), event.getHand(), event);
   }

   @SubscribeEvent
   public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
      tryTrigger(event.getEntityPlayer(), event.getHand(), event);
   }

   private static void tryTrigger(EntityPlayer player, EnumHand hand, PlayerInteractEvent event) {
      if (SRPConfigMobs.kirinDebugSpecialAttack || DEBUG_FORCE_ENABLE_KIRIN_ITEM) {
         if (player != null && !player.field_70170_p.field_72995_K) {
            if (hand == EnumHand.MAIN_HAND) {
               ItemStack stack = player.func_184586_b(hand);
               if (!stack.func_190926_b()) {
                  ResourceLocation heldId = stack.func_77973_b().getRegistryName();
                  if (heldId != null && DEBUG_ITEM_ID.equals(heldId)) {
                     EntityKirin closestKirin = findClosestKirin(player);
                     if (closestKirin != null) {
                        EntityLivingBase target = closestKirin.func_70638_az();
                        if (!isValidTargetForDebug(closestKirin, target)) {
                           target = findClosestValidTarget(closestKirin, player);
                        }

                        if (target == null && SRPConfigMobs.kirinDebugTargetPlayerIfNoTarget) {
                           target = player;
                        }

                        if (target != null) {
                           closestKirin.func_70624_b(target);
                           closestKirin.spawnJudgementCuts(target);
                           closestKirin.resetIdleTime();
                           event.setCanceled(true);
                           event.setCancellationResult(EnumActionResult.SUCCESS);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static boolean isValidTargetForDebug(EntityKirin kirin, EntityLivingBase living) {
      if (living != null && !living.field_70128_L) {
         if (living == kirin) {
            return false;
         } else if (isSRParasitesMob(living)) {
            return false;
         } else {
            if (living instanceof EntityPlayer) {
               EntityPlayer targetPlayer = (EntityPlayer)living;
               if (targetPlayer.func_175149_v()) {
                  return false;
               }

               if (targetPlayer.func_184812_l_() && !SRPConfigMobs.kirinDebugTargetCreativePlayers) {
                  return false;
               }
            }

            return kirin.func_70685_l(living);
         }
      } else {
         return false;
      }
   }

   private static EntityKirin findClosestKirin(EntityPlayer player) {
      AxisAlignedBB box = player.func_174813_aQ().func_72314_b((double)48.0F, (double)32.0F, (double)48.0F);
      List<EntityKirin> list = player.field_70170_p.func_72872_a(EntityKirin.class, box);
      EntityKirin closest = null;
      double closestDist = Double.MAX_VALUE;

      for(EntityKirin kirin : list) {
         if (kirin != null && !kirin.field_70128_L) {
            double dist = kirin.func_70068_e(player);
            if (dist < closestDist) {
               closestDist = dist;
               closest = kirin;
            }
         }
      }

      return closest;
   }

   private static EntityLivingBase findClosestValidTarget(EntityKirin kirin, EntityPlayer playerUsingItem) {
      AxisAlignedBB box = kirin.func_174813_aQ().func_72314_b((double)48.0F, (double)32.0F, (double)48.0F);
      List<EntityLivingBase> list = kirin.field_70170_p.func_72872_a(EntityLivingBase.class, box);
      EntityLivingBase closest = null;
      double closestDist = Double.MAX_VALUE;

      for(EntityLivingBase living : list) {
         if (living != null && !living.field_70128_L && living != kirin && !isSRParasitesMob(living)) {
            if (living instanceof EntityPlayer) {
               EntityPlayer targetPlayer = (EntityPlayer)living;
               if (targetPlayer.func_175149_v() || targetPlayer.func_184812_l_() && !SRPConfigMobs.kirinDebugTargetCreativePlayers) {
                  continue;
               }
            }

            if (kirin.func_70685_l(living)) {
               double dist = living.func_70068_e(kirin);
               if (dist < closestDist) {
                  closestDist = dist;
                  closest = living;
               }
            }
         }
      }

      return closest;
   }

   private static boolean isSRParasitesMob(EntityLivingBase living) {
      String className = living.getClass().getName();
      return className.startsWith("com.dhanantry.scapeandrunparasites.entity.monster.");
   }
}
