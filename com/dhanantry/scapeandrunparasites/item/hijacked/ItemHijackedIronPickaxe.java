package com.dhanantry.scapeandrunparasites.item.hijacked;

import java.util.List;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class ItemHijackedIronPickaxe extends ItemPickaxe {
   private final String name;

   public ItemHijackedIronPickaxe(String name, Item.ToolMaterial mat) {
      super(mat);
      this.name = name;
      this.setRegistryName(name);
      this.func_77655_b("srparasites." + name);
   }

   public boolean func_77644_a(ItemStack stack, EntityLivingBase target, EntityLivingBase attacker) {
      HijackedHitEffects.apply(attacker, target);
      return super.func_77644_a(stack, target, attacker);
   }

   @SideOnly(Side.CLIENT)
   public void func_77624_a(ItemStack stack, World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
      String key = "item.srparasites." + this.name + ".desc";
      String s = I18n.func_135052_a(key, new Object[0]);
      if (!s.equals(key)) {
         tooltip.add(s);
      }

   }
}
