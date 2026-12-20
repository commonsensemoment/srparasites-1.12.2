package com.dhanantry.scapeandrunparasites.item;

import com.dhanantry.scapeandrunparasites.util.config.SRPConfigSystems;
import com.dhanantry.scapeandrunparasites.world.SRPSaveData;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;

public class ItemEPClock extends ItemBase {
   public ItemEPClock(String name, int maxStack, byte v) {
      super(name, maxStack, v);
   }

   public ActionResult<ItemStack> func_77659_a(World worldIn, EntityPlayer playerIn, EnumHand handIn) {
      if (!worldIn.field_72995_K && SRPConfigSystems.useEvolution) {
         SRPSaveData data = SRPSaveData.get(worldIn);
         playerIn.func_146105_b(new TextComponentString("" + data.getEvolutionPhase(worldIn.field_73011_w.getDimension())), true);
      }

      return super.func_77659_a(worldIn, playerIn, handIn);
   }
}
