package com.dhanantry.scapeandrunparasites.init;

import com.dhanantry.scapeandrunparasites.block.BlockBiomeCore;
import com.dhanantry.scapeandrunparasites.block.BlockBiomePurifier;
import com.dhanantry.scapeandrunparasites.block.BlockBloodyIce;
import com.dhanantry.scapeandrunparasites.block.BlockBuglin;
import com.dhanantry.scapeandrunparasites.block.BlockColonyCore;
import com.dhanantry.scapeandrunparasites.block.BlockColonyStructure;
import com.dhanantry.scapeandrunparasites.block.BlockDod;
import com.dhanantry.scapeandrunparasites.block.BlockEvolutionLure;
import com.dhanantry.scapeandrunparasites.block.BlockFluid;
import com.dhanantry.scapeandrunparasites.block.BlockGore;
import com.dhanantry.scapeandrunparasites.block.BlockInfestedBush;
import com.dhanantry.scapeandrunparasites.block.BlockInfestedOre;
import com.dhanantry.scapeandrunparasites.block.BlockInfestedRemain;
import com.dhanantry.scapeandrunparasites.block.BlockInfestedRubble;
import com.dhanantry.scapeandrunparasites.block.BlockInfestedStain;
import com.dhanantry.scapeandrunparasites.block.BlockInfestedTrunk;
import com.dhanantry.scapeandrunparasites.block.BlockParasiteBush;
import com.dhanantry.scapeandrunparasites.block.BlockParasiteCanister;
import com.dhanantry.scapeandrunparasites.block.BlockParasiteCanisterC;
import com.dhanantry.scapeandrunparasites.block.BlockParasiteFog;
import com.dhanantry.scapeandrunparasites.block.BlockParasiteMouth;
import com.dhanantry.scapeandrunparasites.block.BlockParasiteRubble;
import com.dhanantry.scapeandrunparasites.block.BlockParasiteRubbleDense;
import com.dhanantry.scapeandrunparasites.block.BlockParasiteSapling;
import com.dhanantry.scapeandrunparasites.block.BlockParasiteStain;
import com.dhanantry.scapeandrunparasites.block.BlockParasiteThin;
import com.dhanantry.scapeandrunparasites.block.BlockParasiteTrunk;
import com.dhanantry.scapeandrunparasites.block.BlockSlabDouble;
import com.dhanantry.scapeandrunparasites.block.BlockSlabHalf;
import com.dhanantry.scapeandrunparasites.block.BlockStairBase;
import com.dhanantry.scapeandrunparasites.block.BlockVineBase;
import com.dhanantry.scapeandrunparasites.block.BlockWebBase;
import com.dhanantry.scapeandrunparasites.block.IMetaName;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigSystems;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.material.MaterialLiquid;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemSlab;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class SRPBlocks {
   public static List<Block> SRP_BLOCKS = new ArrayList();
   public static Block InfestedStain;
   public static Block InfestRemain;
   public static Block InfestedTrunk;
   public static Block InfestedRubble;
   public static BlockInfestedBush InfestedBush;
   public static Block BiomeHeart;
   public static Block ColonyHeart;
   public static Block ColonyOutpost;
   public static Block BiomePurifier;
   public static Block optionalDirt;
   public static Block optionalRub;
   public static Block SRPWeb;
   public static Block evolutionLure;
   public static Block buglin;
   public static BlockParasiteBush ParasiteBush;
   public static Block ParasiteCanister;
   public static Block ParasiteTrunk;
   public static Block ParasiteStain;
   public static Block ParasiteRubble;
   public static Block ParasiteStructure;
   public static Block ParasiteThin;
   public static Block ParasiteSapling;
   public static Block ParasiteMouth;
   public static Block ParasiteRubbleDense;
   public static Block ParasiteRubbleBoneStair;
   public static Block ParasiteStainFleshStair;
   public static BlockSlab ParasiteRubbleSlabHalf;
   public static BlockSlab ParasiteRubbleSlabDouble;
   public static Block ParasiteVine;
   public static Block ParasiteFog;
   public static Block DeadBlood;
   public static BlockGore Gore;
   public static BlockParasiteCanisterC ParasiteCanisterActive;
   public static Block dodN;
   public static Block InfestedOre;
   public static Block BloodyIce;
   public static Material PARASITEBLOOD;

   public static void init() {
      optionalDirt = Block.func_149684_b(SRPConfigSystems.optionalBlock);
      optionalRub = Block.func_149684_b(SRPConfigSystems.optionalBlockRub);
   }

   static {
      InfestedStain = new BlockInfestedStain(Material.field_151578_c, "infestedstain", 0.7F, true, true);
      InfestRemain = new BlockInfestedRemain("infestremain");
      InfestedTrunk = new BlockInfestedTrunk(Material.field_151575_d, "infestedtrunk", 2.1F, true, true);
      InfestedRubble = new BlockInfestedRubble(Material.field_151576_e, "infestedrubble", 2.2F, true, true, 11.0F);
      InfestedBush = new BlockInfestedBush("infestedbush", 0.4F);
      BloodyIce = new BlockBloodyIce(Material.field_151588_w, "bloodyice", 0.7F, true, true);
      PARASITEBLOOD = new MaterialLiquid(MapColor.field_151662_n);
   }

   @EventBusSubscriber(
      modid = "srparasites"
   )
   public static class RegistrationHandler {
      private static IForgeRegistry<Item> itemRegistry;

      @SubscribeEvent
      public static void onEvent(RegistryEvent.Register<Block> event) {
         SRPBlocks.BiomeHeart = new BlockBiomeCore(Material.field_151576_e, "biomeheart", 60.0F, true, true, 2500.0F);
         SRPBlocks.ColonyHeart = new BlockColonyCore(Material.field_151576_e, "colonyheart", 60.0F, true, true, 2500.0F);
         SRPBlocks.ColonyOutpost = new BlockColonyCore(Material.field_151576_e, "colonyoutpost", 30.0F, true, true, 1200.0F);
         SRPBlocks.BiomePurifier = new BlockBiomePurifier("biomepurifier", 2.0F, true, true, 5.0F);
         SRPBlocks.ParasiteBush = new BlockParasiteBush("parasitebush", 0.5F);
         SRPBlocks.ParasiteCanister = new BlockParasiteCanister(Material.field_151570_A, "parasitecanister", 0.7F, true, true);
         SRPBlocks.ParasiteTrunk = new BlockParasiteTrunk(Material.field_151575_d, "parasitetrunk", 2.2F, true, true);
         SRPBlocks.ParasiteStain = new BlockParasiteStain(Material.field_151578_c, "parasitestain", 0.8F, true, true);
         SRPBlocks.ParasiteRubble = new BlockParasiteRubble(Material.field_151576_e, "parasiterubble", 2.3F, true, true);
         SRPBlocks.ParasiteStructure = new BlockColonyStructure(Material.field_151576_e, "parasitestructure", 5.0F, true, true, 20.0F);
         SRPBlocks.ParasiteThin = new BlockParasiteThin("parasitethin", 2.2F);
         SRPBlocks.ParasiteSapling = new BlockParasiteSapling("parasitesapling");
         SRPBlocks.ParasiteMouth = new BlockParasiteMouth(Material.field_151570_A, "parasitemouth", 1.4F, true, true);
         SRPBlocks.ParasiteRubbleDense = new BlockParasiteRubbleDense(Material.field_151576_e, "parasiterubbledense", 3.3F, true, true);
         SRPBlocks.ParasiteRubbleBoneStair = new BlockStairBase("parasiterubble_bonestairs", true, SRPBlocks.ParasiteRubble.func_176223_P().func_177226_a(BlockParasiteRubble.VARIANT, BlockParasiteRubble.EnumType.BONE));
         SRPBlocks.ParasiteStainFleshStair = new BlockStairBase("parasitestain_fleshstairs", true, SRPBlocks.ParasiteStain.func_176223_P().func_177226_a(BlockParasiteStain.VARIANT, BlockParasiteStain.EnumType.FLESH));
         SRPBlocks.ParasiteRubbleSlabHalf = new BlockSlabHalf(Material.field_151576_e, "parasiterubble_slabhalf", 3.3F, true, false, SRPBlocks.ParasiteRubbleSlabHalf, SRPBlocks.ParasiteRubbleSlabDouble);
         SRPBlocks.ParasiteRubbleSlabDouble = new BlockSlabDouble(Material.field_151576_e, "parasiterubble_slabdouble", 3.3F, false, false, SRPBlocks.ParasiteRubbleSlabHalf);
         SRPBlocks.ParasiteVine = new BlockVineBase("parasitetendril", 0.5F, true, true);
         SRPBlocks.ParasiteFog = new BlockParasiteFog("parasitefog");
         SRPBlocks.DeadBlood = new BlockFluid("deadblood", SRPFluids.DEADBLOOD_FLUID, SRPBlocks.PARASITEBLOOD, true);
         SRPBlocks.SRPWeb = new BlockWebBase("srpweb");
         SRPBlocks.evolutionLure = new BlockEvolutionLure(Material.field_151576_e, "evolutionlure", 1.0F, true, true);
         SRPBlocks.buglin = new BlockBuglin("tunnel", 0.1F, true, true, 0.1F);
         SRPBlocks.Gore = new BlockGore("gore");
         SRPBlocks.ParasiteCanisterActive = new BlockParasiteCanisterC(Material.field_151576_e, "canisteractive", 1.5F, true, true);
         SRPBlocks.dodN = new BlockDod("dispatchern", 0.1F, true, true, 0.1F);
         SRPBlocks.InfestedOre = new BlockInfestedOre(Material.field_151578_c, "infestedore", 3.5F, true, false);
         event.getRegistry().registerAll((IForgeRegistryEntry[])SRPBlocks.SRP_BLOCKS.toArray(new Block[0]));
      }

      @SubscribeEvent
      public static void registerItemBlocks(RegistryEvent.Register<Item> event) {
         itemRegistry = event.getRegistry();
         registerItemBlock(SRPBlocks.ParasiteRubbleSlabHalf);
      }

      private static void registerItemBlock(Block block) {
         Item itemBlock;
         if (block instanceof IMetaName) {
            itemBlock = ((IMetaName)block).getItemBlock();
         } else if (block instanceof BlockSlab) {
            itemBlock = new ItemSlab(block, SRPBlocks.ParasiteRubbleSlabHalf, SRPBlocks.ParasiteRubbleSlabDouble);
         } else {
            itemBlock = new ItemBlock(block);
         }

         ResourceLocation registryName = block.getRegistryName();
         itemRegistry.register(itemBlock.setRegistryName(registryName));
      }
   }
}
