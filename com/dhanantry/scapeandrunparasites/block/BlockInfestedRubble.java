package com.dhanantry.scapeandrunparasites.block;

import com.dhanantry.scapeandrunparasites.client.particle.ParticleSpawner;
import com.dhanantry.scapeandrunparasites.client.particle.SRPEnumParticle;
import com.dhanantry.scapeandrunparasites.init.SRPBlocks;
import com.dhanantry.scapeandrunparasites.init.SRPSoundTypes;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigSystems;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class BlockInfestedRubble extends BlockParasiteSpreading implements IStagedBlock {
   public static final PropertyInteger STAGE = PropertyInteger.func_177719_a("stage", 0, 5);

   public BlockInfestedRubble(Material material, String name, float hardness, boolean creative, boolean infested, float resistance) {
      super(material, name, hardness, creative, infested, resistance);
      this.setHarvestLevel("pickaxe", 1);
      this.func_149672_a(SRPSoundTypes.SOIL);
      this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a(STAGE, 0));
   }

   public PropertyInteger getStageProperty() {
      return STAGE;
   }

   protected BlockStateContainer func_180661_e() {
      return new BlockStateContainer(this, new IProperty[]{STAGE});
   }

   public int func_176201_c(IBlockState state) {
      return (Integer)state.func_177229_b(STAGE);
   }

   public IBlockState func_176203_a(int meta) {
      if (meta >= 5) {
         meta = 5;
      }

      return this.func_176223_P().func_177226_a(STAGE, meta & 7);
   }

   @SideOnly(Side.CLIENT)
   public void func_180655_c(IBlockState stateIn, World worldIn, BlockPos pos, Random rand) {
      rand = new Random();
      if (worldIn.func_180495_p(pos.func_177984_a()).func_177230_c() == Blocks.field_150350_a || worldIn.func_180495_p(pos.func_177984_a()).func_177230_c() == SRPBlocks.ParasiteBush) {
         int stage = this.func_176201_c(stateIn);
         if (stage == 2) {
            if (rand.nextDouble() <= (double)SRPConfigSystems.rsBlockParticleS) {
               double d0 = (double)pos.func_177958_n() + rand.nextDouble();
               double d1 = (double)pos.func_177956_o() + (double)2.5F;
               double d2 = (double)pos.func_177952_p() + rand.nextDouble();
               ParticleSpawner.spawnParticle(SRPEnumParticle.SPORE, d0, d1, d2, (double)0.0F, (double)0.0F, (double)0.0F, 0, 0, 0);
            }
         } else if (stage == 3) {
            if (rand.nextDouble() <= (double)SRPConfigSystems.rsBlockParticleF) {
               double d0 = (double)pos.func_177958_n() + rand.nextDouble();
               double d1 = (double)pos.func_177956_o() + (double)1.5F;
               double d2 = (double)pos.func_177952_p() + rand.nextDouble();
               int g = 200;
               if (rand.nextInt(3) == 0) {
                  g += 50;
               }

               ParticleSpawner.spawnParticle(SRPEnumParticle.FOG, d0, d1, d2, (double)0.0F, 1.0E-4, (double)0.0F, 0, g, 0);
            }

            if (rand.nextDouble() <= (double)SRPConfigSystems.rsBlockParticleS) {
               double d0 = (double)pos.func_177958_n() + rand.nextDouble();
               double d1 = (double)pos.func_177956_o() + (double)2.5F;
               double d2 = (double)pos.func_177952_p() + rand.nextDouble();
               ParticleSpawner.spawnParticle(SRPEnumParticle.SPORE, d0, d1, d2, (double)0.0F, (double)0.0F, (double)0.0F, 0, 0, 0);
            }
         }

      }
   }
}
