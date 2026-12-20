package com.dhanantry.scapeandrunparasites.item;

import com.dhanantry.scapeandrunparasites.util.handlers.SRPEventHandlerBus;
import com.dhanantry.scapeandrunparasites.world.SRPSaveData;
import java.util.List;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class ItemLure extends ItemBase {
   int sound = 0;

   public ItemLure(String name, int maxStack, byte version) {
      super(name, maxStack, version);
      this.version = version;
   }

   public ActionResult<ItemStack> func_77659_a(World worldIn, EntityPlayer playerIn, EnumHand handIn) {
      if (!worldIn.field_72995_K) {
         MinecraftServer ser = FMLCommonHandler.instance().getMinecraftServerInstance();
         if (ser.field_71305_c.length > 0) {
            SRPSaveData dat = SRPSaveData.get(ser.field_71305_c[0], 89);
            dat.addUpdateNumber(1);
            System.out.println("cccccc  dat ");
         }

         for(int i = 0; i < playerIn.field_71071_by.field_70462_a.size(); ++i) {
         }

         AxisAlignedBB axisalignedbb = (new AxisAlignedBB(playerIn.field_70165_t, playerIn.field_70163_u, playerIn.field_70161_v, playerIn.field_70165_t + (double)1.0F, playerIn.field_70163_u + (double)1.0F, playerIn.field_70161_v + (double)1.0F)).func_186662_g((double)14.0F);

         for(EntityLivingBase mob : playerIn.field_70170_p.func_72872_a(EntityLivingBase.class, axisalignedbb)) {
            if (mob == playerIn) {
            }
         }
      } else {
         System.out.println("client phase " + SRPEventHandlerBus.clientCurrentEvoPhase + " client scent " + SRPEventHandlerBus.clientScent + " client vector " + SRPEventHandlerBus.clientVector + " music " + SRPEventHandlerBus.musicTimer);
      }

      return super.func_77659_a(worldIn, playerIn, handIn);
   }

   @SideOnly(Side.CLIENT)
   public void func_77624_a(ItemStack stack, World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
      tooltip.add(TextFormatting.AQUA + I18n.func_135052_a("tootip.srparasites.lurecomp." + this.version, new Object[0]));
   }
}
