package com.dhanantry.scapeandrunparasites.world.gen.feature;

import com.dhanantry.scapeandrunparasites.block.BlockParasiteRubble;
import com.dhanantry.scapeandrunparasites.block.BlockParasiteRubbleDense;
import com.dhanantry.scapeandrunparasites.block.BlockParasiteStain;
import com.dhanantry.scapeandrunparasites.init.SRPBlocks;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class WorldGenParasiteColonyB2 extends WorldGenParasiteColonyBase {
   public WorldGenParasiteColonyB2(boolean notify, int stage) {
      super(notify, stage);
      this.wall = SRPBlocks.ParasiteRubbleDense.func_176223_P().func_177226_a(BlockParasiteRubbleDense.VARIANT, BlockParasiteRubbleDense.EnumType.WALL);
      this.tacle = SRPBlocks.ParasiteStain.func_176223_P().func_177226_a(BlockParasiteStain.VARIANT, BlockParasiteStain.EnumType.FEELER);
      this.floor = SRPBlocks.ParasiteStain.func_176223_P().func_177226_a(BlockParasiteStain.VARIANT, BlockParasiteStain.EnumType.DIRT);
   }

   public boolean func_180709_b(World worldIn, Random rand, BlockPos posss) {
      this.replaceCircleGround(worldIn, posss.func_177977_b(), 12, SRPBlocks.ParasiteStain.func_176223_P().func_177226_a(BlockParasiteStain.VARIANT, BlockParasiteStain.EnumType.RED));
      this.replaceCircleGround(worldIn, posss.func_177979_c(2), 12, SRPBlocks.ParasiteStain.func_176223_P().func_177226_a(BlockParasiteStain.VARIANT, BlockParasiteStain.EnumType.RED));
      this.replaceCircleGround(worldIn, posss.func_177979_c(3), 12, SRPBlocks.ParasiteStain.func_176223_P().func_177226_a(BlockParasiteStain.VARIANT, BlockParasiteStain.EnumType.RED));
      int missing = 40;
      int height = 22 + rand.nextInt(10);
      int kil = 3;
      int sec = 2;
      double spa = (double)(height / sec);
      this.generateDNAHelix(SRPBlocks.ParasiteStain.func_176223_P().func_177226_a(BlockParasiteStain.VARIANT, BlockParasiteStain.EnumType.FLESH), worldIn, worldIn.field_73012_v, posss, (double)kil, sec, spa);
      this.generateDNAHelix(SRPBlocks.ParasiteStain.func_176223_P().func_177226_a(BlockParasiteStain.VARIANT, BlockParasiteStain.EnumType.SACKFLESH), worldIn, worldIn.field_73012_v, posss.func_177981_b(1), (double)kil, sec, spa);
      this.generateDNAHelix(SRPBlocks.ParasiteRubble.func_176223_P().func_177226_a(BlockParasiteRubble.VARIANT, BlockParasiteRubble.EnumType.BONE), worldIn, worldIn.field_73012_v, posss.func_177981_b(2), (double)kil, sec, spa);
      --kil;
      this.generateDNAHelix(Blocks.field_189880_di.func_176223_P(), worldIn, worldIn.field_73012_v, posss.func_177981_b(3), (double)kil, sec, spa);
      kil += 2;
      sec = 2;
      this.generateDNAHelix(SRPBlocks.ParasiteStain.func_176223_P().func_177226_a(BlockParasiteStain.VARIANT, BlockParasiteStain.EnumType.FEELER), worldIn, worldIn.field_73012_v, posss, (double)kil, sec, spa);
      posss = posss.func_177981_b(height);
      if (rand.nextBoolean()) {
         return true;
      } else {
         this.generateSphere(worldIn, posss, 4, 3, rand, rand.nextInt(20) == 0, 4, true, 1, 3, 2, SRPBlocks.ParasiteStain.func_176223_P().func_177226_a(BlockParasiteStain.VARIANT, BlockParasiteStain.EnumType.FLESH), SRPBlocks.ParasiteStain.func_176223_P().func_177226_a(BlockParasiteStain.VARIANT, BlockParasiteStain.EnumType.FEELER), Blocks.field_150350_a.func_176223_P(), missing);
         return true;
      }
   }
}
