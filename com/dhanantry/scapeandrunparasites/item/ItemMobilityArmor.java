package com.dhanantry.scapeandrunparasites.item;

import com.dhanantry.scapeandrunparasites.client.model.ModelMobilityArmor;
import javax.annotation.Nullable;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class ItemMobilityArmor extends ItemArmor {
   private static final String VANILLA_ARMOR_FALLBACK = "minecraft:textures/models/armor/leather_layer_1.png";

   public ItemMobilityArmor(String registryName, ItemArmor.ArmorMaterial material, EntityEquipmentSlot slot) {
      super(material, 1, slot);
      this.setRegistryName(new ResourceLocation("srparasites", registryName));
      this.func_77655_b("srparasites." + registryName);
      this.func_77637_a(CreativeTabs.field_78037_j);
   }

   public String getArmorTexture(ItemStack stack, Entity entity, EntityEquipmentSlot slot, String type) {
      return "minecraft:textures/models/armor/leather_layer_1.png";
   }

   @Nullable
   @SideOnly(Side.CLIENT)
   public ModelBiped getArmorModel(EntityLivingBase entityLiving, ItemStack itemStack, EntityEquipmentSlot armorSlot, ModelBiped defaultModel) {
      return ItemMobilityArmor.ClientModels.get(armorSlot, defaultModel);
   }

   @SideOnly(Side.CLIENT)
   private static final class ClientModels {
      private static final ModelMobilityArmor MODEL = new ModelMobilityArmor();

      private static ModelBiped get(EntityEquipmentSlot slot, ModelBiped defaultModel) {
         MODEL.func_178686_a(defaultModel);
         return MODEL.setVisibleForSlot(slot);
      }
   }
}
