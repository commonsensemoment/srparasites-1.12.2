package com.dhanantry.scapeandrunparasites.block;

import com.dhanantry.scapeandrunparasites.client.particle.ParticleSpawner;
import com.dhanantry.scapeandrunparasites.client.particle.SRPEnumParticle;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityParasiteBase;
import com.dhanantry.scapeandrunparasites.init.SRPBlocks;
import com.dhanantry.scapeandrunparasites.init.SRPSounds;
import com.dhanantry.scapeandrunparasites.util.ParasiteEventEntity;
import com.dhanantry.scapeandrunparasites.util.ParasiteEventWorld;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigSystems;
import com.dhanantry.scapeandrunparasites.world.SRPSaveData;
import com.dhanantry.scapeandrunparasites.world.biome.BiomeParasite;
import java.util.Random;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class BlockInfestedStain extends BlockBase {
   public static final PropertyInteger STAGE = PropertyInteger.func_177719_a("stage", 0, 5);

   public BlockInfestedStain(Material material, String name, float hardness, boolean creative, boolean tickRandom) {
      super(material, name, hardness, creative, tickRandom);
      this.setHarvestLevel("shovel", 0);
      this.func_149672_a(new SoundType(1.0F, 0.5F, SRPSounds.BLOCKINFEST_BREAK, SRPSounds.BLOCKINFEST_STEP, SRPSounds.BLOCKINFEST_PLACE, SRPSounds.BLOCKINFEST_HIT, SoundEvents.field_187876_fn));
      this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a(STAGE, 0));
   }

   public boolean removedByPlayer(IBlockState state, World world, BlockPos pos, EntityPlayer player, boolean willHarvest) {
      boolean flag = super.removedByPlayer(state, world, pos, player, willHarvest);
      if (world.field_72995_K) {
         return flag;
      } else {
         if (SRPConfigSystems.useEvolution && this.func_176201_c(state) > 0) {
            SRPSaveData data = SRPSaveData.get(world);
            data.setTotalKills(world.field_73011_w.getDimension(), -SRPConfigSystems.valueLossBlockStain, true, world, false);
         }

         return flag;
      }
   }

   public void func_180645_a(World worldIn, BlockPos pos, IBlockState state, Random rand) {
      if (worldIn.func_175697_a(pos, 3)) {
         if (rand.nextDouble() < (double)0.5F) {
            if (worldIn.func_180494_b(pos) instanceof BiomeParasite) {
               worldIn.func_175656_a(pos, SRPBlocks.ParasiteStain.func_176223_P());
            } else {
               int heart = ParasiteEventWorld.canBiomeStillExist(worldIn, pos, true);
               if (heart > 0) {
                  ParasiteEventWorld.SpreadBiome(worldIn, pos, heart);
               }
            }
         } else if (rand.nextDouble() <= 0.05) {
            if (!worldIn.func_184145_b(pos, state.func_177230_c())) {
               this.func_180650_b(worldIn, pos, state, rand);
            }
         } else if (!worldIn.func_184145_b(pos, state.func_177230_c())) {
            worldIn.func_175654_a(pos, state.func_177230_c(), ParasiteEventWorld.getTimer(this.func_176201_c(state)), 5);
         }

      }
   }

   public void func_180650_b(World worldIn, BlockPos pos, IBlockState state, Random rand) {
      if (worldIn.func_175697_a(pos, 3)) {
         if (!worldIn.field_72995_K) {
            ParasiteEventWorld.canInfestBlock(worldIn, pos, rand, this.func_176201_c(state), true);
         }

      }
   }

   public void func_176199_a(World worldIn, BlockPos pos, Entity entityIn) {
      if (!worldIn.field_72995_K) {
         if (entityIn.field_70173_aa % 20 != 0) {
            return;
         }

         if (!(entityIn instanceof EntityParasiteBase) && entityIn instanceof EntityLivingBase) {
            int meta = this.func_176201_c(worldIn.func_180495_p(pos));
            if (entityIn.field_70173_aa % 400 == 0) {
               if (entityIn instanceof EntityPlayer) {
                  EntityPlayer in = (EntityPlayer)entityIn;
                  if (in.field_71075_bZ.field_75102_a) {
                     return;
                  }
               }

               Random rand = new Random();
               if (rand.nextInt(4) == 0) {
                  ParasiteEventEntity.spawnTurrets((EntityLivingBase)entityIn, 4, (byte)2, meta);
               } else {
                  ParasiteEventEntity.spawnTurrets((EntityLivingBase)entityIn, 10, (byte)1, meta);
               }
            }
         }
      }

      super.func_176199_a(worldIn, pos, entityIn);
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
      if (worldIn.func_180495_p(pos.func_177984_a()).func_177230_c() == Blocks.field_150350_a || worldIn.func_180495_p(pos.func_177984_a()).func_177230_c() == SRPBlocks.ParasiteBush) {
         int stage = this.func_176201_c(stateIn);
         if (stage == 2) {
            if (rand.nextDouble() <= (double)SRPConfigSystems.rsBlockParticleS) {
               double d0 = (double)pos.func_177958_n() + rand.nextDouble();
               double d1 = (double)pos.func_177956_o() + (double)2.5F;
               double d2 = (double)pos.func_177952_p() + rand.nextDouble();
               ParticleSpawner.spawnParticle(SRPEnumParticle.SPORE, d0, d1, d2, (double)0.0F, (double)0.0F, (double)0.0F, 0, 0, 0);
               return;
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
