package com.dhanantry.scapeandrunparasites.world.star;

import com.dhanantry.scapeandrunparasites.block.BlockParasiteTrunk;
import com.dhanantry.scapeandrunparasites.init.SRPBlocks;
import com.dhanantry.scapeandrunparasites.init.SRPItems;
import com.dhanantry.scapeandrunparasites.world.SRPWorldEntitySpawner;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockRotatedPillar;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.init.Biomes;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Mirror;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Rotation;
import net.minecraft.util.EnumFacing.Axis;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.gen.structure.template.PlacementSettings;
import net.minecraft.world.gen.structure.template.Template;
import net.minecraft.world.gen.structure.template.TemplateManager;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.storage.loot.LootTable;
import net.minecraft.world.storage.loot.LootTableList;
import net.minecraftforge.fml.common.IWorldGenerator;
import net.minecraftforge.fml.relauncher.ReflectionHelper;

public class SRPColdVillageGenerator implements IWorldGenerator {
   private static final int VILLAGE_DISTANCE = 20;
   private static final int VILLAGE_SEPARATION = 5;
   private static final int VILLAGE_SALT = 10387312;
   private static final ResourceLocation WELL = new ResourceLocation("srparasites", "dh_village_well");
   private static final ResourceLocation BLACKSMITH = new ResourceLocation("srparasites", "dh_village_blacksmith");
   private static final ResourceLocation CHURCH = new ResourceLocation("srparasites", "dh_village_church");
   private static final ResourceLocation FARM = new ResourceLocation("srparasites", "dh_village_farm");
   private static final ResourceLocation MEDIUM_HOUSE = new ResourceLocation("srparasites", "dh_village_medium_house");
   private static final ResourceLocation MEDIUM_HOUSE_1 = new ResourceLocation("srparasites", "dh_village_medium_house_1");
   private static final ResourceLocation SMALL_1 = new ResourceLocation("srparasites", "dh_village_small1");
   private static final ResourceLocation SMALL_2 = new ResourceLocation("srparasites", "dh_village_small2");

   public void generate(Random random, int chunkX, int chunkZ, World world, IChunkGenerator chunkGenerator, IChunkProvider chunkProvider) {
      if (world != null && world.field_73011_w != null && world.field_73011_w.getDimension() == 0) {
         if (SRPWorldEntitySpawner.starType == 1) {
            if (this.isVillageChunk(world, chunkX, chunkZ)) {
               int centerX = (chunkX << 4) + 8;
               int centerZ = (chunkZ << 4) + 8;
               BlockPos center = this.findTerrainSurface(world, new BlockPos(centerX, 0, centerZ));
               if (center != null) {
                  if (this.isValidColdVillageBiome(world, center)) {
                     if (!this.isBadBuildArea(world, center, 12)) {
                        this.generateVillage(world, random, center);
                     }
                  }
               }
            }
         }
      }
   }

   private boolean isVillageChunk(World world, int chunkX, int chunkZ) {
      int regionX = chunkX;
      int regionZ = chunkZ;
      if (chunkX < 0) {
         regionX = chunkX - 19;
      }

      if (chunkZ < 0) {
         regionZ = chunkZ - 19;
      }

      int gridX = regionX / 20;
      int gridZ = regionZ / 20;
      Random rand = world.func_72843_D(gridX, gridZ, 10387312);
      gridX *= 20;
      gridZ *= 20;
      gridX += rand.nextInt(15);
      gridZ += rand.nextInt(15);
      return chunkX == gridX && chunkZ == gridZ;
   }

   private boolean isValidColdVillageBiome(World world, BlockPos center) {
      int radius = 20;
      int checked = 0;
      int valid = 0;

      for(int x = -radius; x <= radius; x += 8) {
         for(int z = -radius; z <= radius; z += 8) {
            ++checked;
            if (this.isColdVillageBiome(world.func_180494_b(center.func_177982_a(x, 0, z)))) {
               ++valid;
            }
         }
      }

      return checked > 0 && valid >= Math.max(1, checked * 2 / 3);
   }

   private boolean isColdVillageBiome(Biome biome) {
      return biome == Biomes.field_76774_n || biome == Biomes.field_150584_S || biome == Biomes.field_150579_T || biome == Biomes.field_150577_O || biome == Biomes.field_76777_m;
   }

   private void generateVillage(World world, Random random, BlockPos center) {
      Rotation rotation = Rotation.values()[random.nextInt(Rotation.values().length)];
      VillageStyle style = this.pickVillageStyle(random);
      List<SRPColdVillageWallGenerator.WallExclusion> wallExclusions = new ArrayList();
      int buildingCount = 0;
      BlockPos wellPos = center.func_177979_c(7);
      if (this.placeAnchored(world, WELL, wellPos, rotation, false)) {
         this.addWallExclusion(world, wallExclusions, WELL, wellPos, rotation, 7);
         ++buildingCount;
      }

      buildingCount += this.placePatternBuildings(world, random, center, rotation, style, wallExclusions);
      if (buildingCount >= 2) {
         SRPColdVillageWallGenerator.generate(world, random, center, buildingCount, wallExclusions);
         this.scatterLogPiles(world, random, center, wallExclusions, buildingCount, style);
      }

      this.spawnVillagers(world, random, center, Math.max(2, buildingCount + style.extraVillagers));
   }

   private VillageStyle pickVillageStyle(Random random) {
      int roll = random.nextInt(100);
      if (roll < 28) {
         return new VillageStyle(86, -15, 0, 0);
      } else {
         return roll < 74 ? new VillageStyle(100, 0, 1, 1) : new VillageStyle(116, 15, 2, 2);
      }
   }

   private int placePatternBuildings(World world, Random random, BlockPos center, Rotation rotation, VillageStyle style, List<SRPColdVillageWallGenerator.WallExclusion> wallExclusions) {
      int count = 0;
      if (this.placeAnchoredScaled(world, wallExclusions, SMALL_1, center, this.scaleOffset(-16, style.spreadPercent), 0, rotation, false)) {
         ++count;
      }

      if (this.placeAnchoredScaled(world, wallExclusions, SMALL_2, center, this.scaleOffset(16, style.spreadPercent), 0, rotation, false)) {
         ++count;
      }

      if (this.placeAnchoredScaled(world, wallExclusions, MEDIUM_HOUSE, center, this.scaleOffset(-8, style.spreadPercent), this.scaleOffset(-18, style.spreadPercent), rotation, false)) {
         ++count;
      }

      if (this.shouldPlaceOptional(random, 70 + style.optionalBias) && this.placeAnchoredScaled(world, wallExclusions, MEDIUM_HOUSE_1, center, this.scaleOffset(8, style.spreadPercent), this.scaleOffset(18, style.spreadPercent), rotation, false)) {
         ++count;
      }

      if (this.shouldPlaceOptional(random, 58 + style.optionalBias) && this.placeAnchoredScaled(world, wallExclusions, BLACKSMITH, center, this.scaleOffset(22, style.spreadPercent), this.scaleOffset(-12, style.spreadPercent), rotation, true)) {
         ++count;
      }

      if (this.shouldPlaceOptional(random, 48 + style.optionalBias) && this.placeAnchoredScaled(world, wallExclusions, CHURCH, center, this.scaleOffset(-22, style.spreadPercent), this.scaleOffset(14, style.spreadPercent), rotation, false)) {
         ++count;
      }

      if (this.shouldPlaceOptional(random, 66 + style.optionalBias) && this.placeAnchoredScaled(world, wallExclusions, FARM, center, this.scaleOffset(22, style.spreadPercent), this.scaleOffset(18, style.spreadPercent), rotation, false)) {
         ++count;
      }

      if (style.spreadPercent >= 110 && this.shouldPlaceOptional(random, 45) && this.placeAnchoredScaled(world, wallExclusions, random.nextBoolean() ? SMALL_1 : SMALL_2, center, this.scaleOffset(-24, style.spreadPercent), this.scaleOffset(18, style.spreadPercent), rotation, false)) {
         ++count;
      }

      return count;
   }

   private boolean shouldPlaceOptional(Random random, int percent) {
      percent = Math.max(0, Math.min(100, percent));
      return random.nextInt(100) < percent;
   }

   private int scaleOffset(int value, int percent) {
      return (int)Math.round((double)value * ((double)percent / (double)100.0F));
   }

   private boolean placeAnchoredScaled(World world, List<SRPColdVillageWallGenerator.WallExclusion> wallExclusions, ResourceLocation structure, BlockPos center, int offsetX, int offsetZ, Rotation rotation, boolean blacksmith) {
      BlockPos offset = this.rotateOffset(offsetX, offsetZ, rotation);
      BlockPos doorPos = center.func_177982_a(offset.func_177958_n(), 0, offset.func_177952_p());
      if (this.isBadBuildArea(world, doorPos, 8)) {
         return false;
      } else if (this.isIceLakeArea(world, doorPos, 7)) {
         return false;
      } else {
         BlockPos surfaceDoorPos = this.findTerrainSurface(world, doorPos);
         if (surfaceDoorPos == null) {
            return false;
         } else if (this.placeAnchored(world, structure, surfaceDoorPos, rotation, blacksmith)) {
            this.addWallExclusion(world, wallExclusions, structure, surfaceDoorPos, rotation, 6);
            return true;
         } else {
            return false;
         }
      }
   }

   private void addWallExclusion(World world, List<SRPColdVillageWallGenerator.WallExclusion> wallExclusions, ResourceLocation structure, BlockPos origin, Rotation rotation, int padding) {
      if (world.func_73046_m() != null && wallExclusions != null) {
         TemplateManager manager = world.func_72860_G().func_186340_h();
         Template template = manager.func_186237_a(world.func_73046_m(), structure);
         if (template != null) {
            BlockPos size = template.func_186259_a();
            int maxLocalX = Math.max(0, size.func_177958_n() - 1);
            int maxLocalZ = Math.max(0, size.func_177952_p() - 1);
            BlockPos a = this.transformLocal(origin, 0, 0, 0, size, rotation);
            BlockPos b = this.transformLocal(origin, maxLocalX, 0, 0, size, rotation);
            BlockPos c = this.transformLocal(origin, 0, 0, maxLocalZ, size, rotation);
            BlockPos d = this.transformLocal(origin, maxLocalX, 0, maxLocalZ, size, rotation);
            int minX = Math.min(Math.min(a.func_177958_n(), b.func_177958_n()), Math.min(c.func_177958_n(), d.func_177958_n()));
            int maxX = Math.max(Math.max(a.func_177958_n(), b.func_177958_n()), Math.max(c.func_177958_n(), d.func_177958_n()));
            int minZ = Math.min(Math.min(a.func_177952_p(), b.func_177952_p()), Math.min(c.func_177952_p(), d.func_177952_p()));
            int maxZ = Math.max(Math.max(a.func_177952_p(), b.func_177952_p()), Math.max(c.func_177952_p(), d.func_177952_p()));
            wallExclusions.add(new SRPColdVillageWallGenerator.WallExclusion(minX, maxX, minZ, maxZ, padding));
         }
      }
   }

   private BlockPos rotateOffset(int x, int z, Rotation rotation) {
      switch (rotation) {
         case CLOCKWISE_90:
            return new BlockPos(-z, 0, x);
         case CLOCKWISE_180:
            return new BlockPos(-x, 0, -z);
         case COUNTERCLOCKWISE_90:
            return new BlockPos(z, 0, -x);
         case NONE:
         default:
            return new BlockPos(x, 0, z);
      }
   }

   private boolean placeAnchored(World world, ResourceLocation structure, BlockPos entrancePos, Rotation rotation, boolean blacksmith) {
      if (world.func_73046_m() == null) {
         return false;
      } else {
         TemplateManager manager = world.func_72860_G().func_186340_h();
         Template template = manager.func_186237_a(world.func_73046_m(), structure);
         if (template == null) {
            return false;
         } else if (this.isBadBuildArea(world, entrancePos, 6)) {
            return false;
         } else {
            this.clearTreeBlocksForTemplate(world, template, entrancePos, rotation);
            PlacementSettings settings = (new PlacementSettings()).func_186214_a(Mirror.NONE).func_186220_a(rotation).func_186222_a(false).func_186218_a((ChunkPos)null).func_186225_a((Block)null).func_186226_b(false);
            template.func_186253_b(world, entrancePos, settings);
            this.buildRubbleSupports(world, template, entrancePos, rotation);
            if (blacksmith) {
               this.fillBlacksmithChests(world, entrancePos, template, rotation);
            }

            return true;
         }
      }
   }

   private boolean isIceLakeArea(World world, BlockPos center, int radius) {
      int bad = 0;
      int checked = 0;

      for(int x = -radius; x <= radius; x += 4) {
         for(int z = -radius; z <= radius; z += 4) {
            BlockPos surface = this.findTerrainSurface(world, center.func_177982_a(x, 0, z));
            ++checked;
            if (surface == null || this.isBadVillageSurface(world.func_180495_p(surface.func_177977_b()))) {
               ++bad;
            }
         }
      }

      return checked > 0 && bad > Math.max(4, checked / 2);
   }

   private boolean isBadBuildArea(World world, BlockPos center, int radius) {
      radius = Math.max(3, Math.min(radius, 12));
      int bad = 0;
      int checked = 0;
      int minY = 255;
      int maxY = 0;

      for(int x = -radius; x <= radius; x += 4) {
         for(int z = -radius; z <= radius; z += 4) {
            BlockPos surface = this.findTerrainSurface(world, center.func_177982_a(x, 0, z));
            ++checked;
            if (surface != null && !this.isBadVillageSurface(world.func_180495_p(surface.func_177977_b()))) {
               minY = Math.min(minY, surface.func_177956_o());
               maxY = Math.max(maxY, surface.func_177956_o());
            } else {
               ++bad;
            }
         }
      }

      if (checked <= 0) {
         return true;
      } else if (bad > Math.max(2, checked / 3)) {
         return true;
      } else {
         return maxY - minY > 8;
      }
   }

   private boolean isBadVillageSurface(IBlockState state) {
      Block block = state.func_177230_c();
      Material material = state.func_185904_a();
      return block == Blocks.field_150355_j || block == Blocks.field_150358_i || block == Blocks.field_150432_aD || block == Blocks.field_150403_cj || block == Blocks.field_185778_de || material == Material.field_151586_h;
   }

   private BlockPos findTerrainSurface(World world, BlockPos pos) {
      BlockPos p = world.func_175645_m(new BlockPos(pos.func_177958_n(), 0, pos.func_177952_p())).func_177977_b();

      while(p.func_177956_o() > 1) {
         IBlockState state = world.func_180495_p(p);
         if (!this.isSurfaceJunk(state)) {
            if (state.func_177230_c().isAir(state, world, p)) {
               p = p.func_177977_b();
               continue;
            }

            if (state.isSideSolid(world, p, EnumFacing.UP)) {
               return p.func_177984_a();
            }
         }

         p = p.func_177977_b();
      }

      return null;
   }

   private boolean isSurfaceJunk(IBlockState state) {
      Block block = state.func_177230_c();
      Material material = state.func_185904_a();
      return block == Blocks.field_150350_a || block == Blocks.field_150431_aC || block == Blocks.field_150362_t || block == Blocks.field_150361_u || block == Blocks.field_150364_r || block == Blocks.field_150363_s || block == Blocks.field_150329_H || block == Blocks.field_150330_I || material == Material.field_151585_k || material == Material.field_151582_l || material == Material.field_151584_j || material == Material.field_151597_y;
   }

   private void clearTreeBlocksForTemplate(World world, Template template, BlockPos origin, Rotation rotation) {
      BlockPos size = template.func_186259_a();
      int sizeX = size.func_177958_n();
      int sizeY = Math.min(size.func_177956_o() + 3, 18);
      int sizeZ = size.func_177952_p();

      for(int localX = -1; localX <= sizeX; ++localX) {
         for(int localZ = -1; localZ <= sizeZ; ++localZ) {
            for(int localY = 0; localY <= sizeY; ++localY) {
               BlockPos p = this.transformLocal(origin, localX, localY, localZ, size, rotation);
               IBlockState state = world.func_180495_p(p);
               if (this.isTreeBlock(state)) {
                  world.func_175698_g(p);
               }
            }
         }
      }

   }

   private boolean isTreeBlock(IBlockState state) {
      Block block = state.func_177230_c();
      Material material = state.func_185904_a();
      return block == Blocks.field_150362_t || block == Blocks.field_150361_u || block == Blocks.field_150364_r || block == Blocks.field_150363_s || material == Material.field_151584_j;
   }

   private void buildRubbleSupports(World world, Template template, BlockPos origin, Rotation rotation) {
      List<Template.BlockInfo> blocks = this.getTemplateBlocks(template);
      if (blocks != null && !blocks.isEmpty()) {
         BlockPos size = template.func_186259_a();
         int foundationY = this.findTemplateFoundationLayer(blocks);
         if (foundationY >= 0) {
            IBlockState averageSupportState = this.findAverageSupportState(world, blocks, origin, size, rotation, foundationY);

            for(Template.BlockInfo info : blocks) {
               if (info != null && info.field_186242_a != null && info.field_186243_b != null && info.field_186242_a.func_177956_o() == foundationY && this.isValidFoundationSource(info.field_186243_b)) {
                  BlockPos sourcePos = this.transformLocal(origin, info.field_186242_a.func_177958_n(), info.field_186242_a.func_177956_o(), info.field_186242_a.func_177952_p(), size, rotation);
                  IBlockState sourceState = world.func_180495_p(sourcePos);
                  if (this.isValidFoundationSource(sourceState)) {
                     IBlockState supportState = this.isGoodSupportCube(sourceState) ? sourceState : averageSupportState;
                     this.duplicateFoundationDown(world, sourcePos, supportState);
                  }
               }
            }

         }
      }
   }

   private IBlockState findAverageSupportState(World world, List<Template.BlockInfo> blocks, BlockPos origin, BlockPos size, Rotation rotation, int foundationY) {
      Map<IBlockState, Integer> counts = new HashMap();
      IBlockState bestState = Blocks.field_150346_d.func_176223_P();
      int bestCount = 0;

      for(Template.BlockInfo info : blocks) {
         if (info != null && info.field_186242_a != null && info.field_186243_b != null && info.field_186242_a.func_177956_o() == foundationY && this.isValidFoundationSource(info.field_186243_b)) {
            BlockPos worldPos = this.transformLocal(origin, info.field_186242_a.func_177958_n(), info.field_186242_a.func_177956_o(), info.field_186242_a.func_177952_p(), size, rotation);
            IBlockState worldState = world.func_180495_p(worldPos);
            if (this.isValidFoundationSource(worldState) && this.isGoodSupportCube(worldState)) {
               Integer count = (Integer)counts.get(worldState);
               int newCount = count == null ? 1 : count + 1;
               counts.put(worldState, newCount);
               if (newCount > bestCount) {
                  bestCount = newCount;
                  bestState = worldState;
               }
            }
         }
      }

      return bestState;
   }

   private boolean isGoodSupportCube(IBlockState state) {
      if (state == null) {
         return false;
      } else {
         Block block = state.func_177230_c();
         Material material = state.func_185904_a();
         if (block != Blocks.field_150350_a && block != Blocks.field_189881_dj) {
            return material != Material.field_151579_a && material != Material.field_151585_k && material != Material.field_151582_l && material != Material.field_151584_j && material != Material.field_151597_y && material != Material.field_151586_h && material != Material.field_151587_i ? state.func_185917_h() : false;
         } else {
            return false;
         }
      }
   }

   private int findTemplateFoundationLayer(List<Template.BlockInfo> blocks) {
      int[] counts = new int[256];
      int maxCount = 0;

      for(Template.BlockInfo info : blocks) {
         if (info != null && info.field_186242_a != null && info.field_186243_b != null && this.isValidFoundationSource(info.field_186243_b)) {
            int y = info.field_186242_a.func_177956_o();
            if (y >= 0 && y < counts.length) {
               int var10002 = counts[y]++;
               maxCount = Math.max(maxCount, counts[y]);
            }
         }
      }

      if (maxCount <= 0) {
         return -1;
      } else {
         int minimumUsefulCount = Math.max(6, maxCount / 3);

         for(int y = 0; y < counts.length; ++y) {
            if (counts[y] >= minimumUsefulCount) {
               return y;
            }
         }

         for(int y = 0; y < counts.length; ++y) {
            if (counts[y] > 0) {
               return y;
            }
         }

         return -1;
      }
   }

   private List<Template.BlockInfo> getTemplateBlocks(Template template) {
      try {
         Field field = ReflectionHelper.findField(Template.class, "blocks", "field_186270_a");
         field.setAccessible(true);
         return (List)field.get(template);
      } catch (Throwable var3) {
         return Collections.emptyList();
      }
   }

   private void duplicateFoundationDown(World world, BlockPos sourcePos, IBlockState sourceState) {
      BlockPos pos = sourcePos.func_177977_b();
      int placed = 0;

      while(pos.func_177956_o() > 1 && placed < 32) {
         IBlockState state = world.func_180495_p(pos);
         Block block = state.func_177230_c();
         Material material = state.func_185904_a();
         if (block != Blocks.field_150431_aC && material != Material.field_151597_y) {
            if (!this.shouldFillSupport(world, pos)) {
               break;
            }

            world.func_180501_a(pos, sourceState, 2);
            pos = pos.func_177977_b();
            ++placed;
         } else {
            world.func_180501_a(pos, sourceState, 2);
            pos = pos.func_177977_b();
            ++placed;
         }
      }

   }

   private boolean isValidFoundationSource(IBlockState state) {
      if (state == null) {
         return false;
      } else {
         Block block = state.func_177230_c();
         Material material = state.func_185904_a();
         return block != Blocks.field_150350_a && block != Blocks.field_189881_dj && block != Blocks.field_150431_aC && block != Blocks.field_150329_H && block != Blocks.field_150330_I && block != Blocks.field_150362_t && block != Blocks.field_150361_u && block != Blocks.field_150364_r && block != Blocks.field_150363_s && material != Material.field_151579_a && material != Material.field_151585_k && material != Material.field_151582_l && material != Material.field_151584_j && material != Material.field_151597_y && material != Material.field_151586_h && material != Material.field_151587_i;
      }
   }

   private boolean shouldFillSupport(World world, BlockPos pos) {
      IBlockState state = world.func_180495_p(pos);
      Block block = state.func_177230_c();
      Material material = state.func_185904_a();
      return block == Blocks.field_150350_a || block == Blocks.field_150431_aC || block == Blocks.field_150329_H || block == Blocks.field_150330_I || block == Blocks.field_150362_t || block == Blocks.field_150361_u || block == Blocks.field_150364_r || block == Blocks.field_150363_s || block == Blocks.field_150355_j || block == Blocks.field_150358_i || block == Blocks.field_150432_aD || block == Blocks.field_150403_cj || block == Blocks.field_185778_de || material == Material.field_151585_k || material == Material.field_151582_l || material == Material.field_151584_j || material == Material.field_151597_y || material == Material.field_151586_h;
   }

   private BlockPos transformLocal(BlockPos origin, int localX, int localY, int localZ, BlockPos size, Rotation rotation) {
      switch (rotation) {
         case CLOCKWISE_90:
            return origin.func_177982_a(size.func_177952_p() - 1 - localZ, localY, localX);
         case CLOCKWISE_180:
            return origin.func_177982_a(size.func_177958_n() - 1 - localX, localY, size.func_177952_p() - 1 - localZ);
         case COUNTERCLOCKWISE_90:
            return origin.func_177982_a(localZ, localY, size.func_177958_n() - 1 - localX);
         case NONE:
         default:
            return origin.func_177982_a(localX, localY, localZ);
      }
   }

   private void scatterLogPiles(World world, Random random, BlockPos center, List<SRPColdVillageWallGenerator.WallExclusion> wallExclusions, int buildingCount, VillageStyle style) {
      if (world != null && wallExclusions != null && !wallExclusions.isEmpty()) {
         Bounds bounds = this.computeExclusionBounds(wallExclusions, center);
         bounds.minX -= 10;
         bounds.maxX += 10;
         bounds.minZ -= 10;
         bounds.maxZ += 10;
         int pileCount = 1 + random.nextInt(2 + Math.max(0, style.logPileBias));
         if (buildingCount >= 6 && random.nextBoolean()) {
            ++pileCount;
         }

         for(int i = 0; i < pileCount; ++i) {
            for(int tries = 0; tries < 64; ++tries) {
               int x = this.randomBetween(random, bounds.minX + 8, bounds.maxX - 8);
               int z = this.randomBetween(random, bounds.minZ + 8, bounds.maxZ - 8);
               if (!this.isInsideExclusionWithPadding(x, z, wallExclusions, 8)) {
                  BlockPos surface = this.findTerrainSurface(world, new BlockPos(x, 0, z));
                  if (surface != null && !this.isBadVillageSurface(world.func_180495_p(surface.func_177977_b())) && this.placeLogPile(world, random, surface)) {
                     break;
                  }
               }
            }
         }

      }
   }

   private Bounds computeExclusionBounds(List<SRPColdVillageWallGenerator.WallExclusion> exclusions, BlockPos fallbackCenter) {
      Bounds bounds = new Bounds();
      bounds.minX = Integer.MAX_VALUE;
      bounds.maxX = Integer.MIN_VALUE;
      bounds.minZ = Integer.MAX_VALUE;
      bounds.maxZ = Integer.MIN_VALUE;

      for(SRPColdVillageWallGenerator.WallExclusion exclusion : exclusions) {
         if (exclusion != null) {
            bounds.minX = Math.min(bounds.minX, exclusion.minX);
            bounds.maxX = Math.max(bounds.maxX, exclusion.maxX);
            bounds.minZ = Math.min(bounds.minZ, exclusion.minZ);
            bounds.maxZ = Math.max(bounds.maxZ, exclusion.maxZ);
         }
      }

      if (bounds.minX == Integer.MAX_VALUE) {
         bounds.minX = fallbackCenter.func_177958_n() - 16;
         bounds.maxX = fallbackCenter.func_177958_n() + 16;
         bounds.minZ = fallbackCenter.func_177952_p() - 16;
         bounds.maxZ = fallbackCenter.func_177952_p() + 16;
      }

      return bounds;
   }

   private boolean isInsideExclusionWithPadding(int x, int z, List<SRPColdVillageWallGenerator.WallExclusion> exclusions, int extraPadding) {
      for(SRPColdVillageWallGenerator.WallExclusion exclusion : exclusions) {
         if (exclusion != null && x >= exclusion.minX - extraPadding && x <= exclusion.maxX + extraPadding && z >= exclusion.minZ - extraPadding && z <= exclusion.maxZ + extraPadding) {
            return true;
         }
      }

      return false;
   }

   private int randomBetween(Random random, int min, int max) {
      return max <= min ? min : min + random.nextInt(max - min + 1);
   }

   private boolean placeLogPile(World world, Random random, BlockPos surface) {
      boolean axisX = random.nextBoolean();
      int length = 2 + random.nextInt(3);
      int dir = random.nextBoolean() ? 1 : -1;
      IBlockState logState = SRPBlocks.ParasiteTrunk.func_176223_P().func_177226_a(BlockParasiteTrunk.VARIANT, BlockParasiteTrunk.EnumType.DEADHEAD).func_177226_a(BlockRotatedPillar.field_176298_M, axisX ? Axis.X : Axis.Z);

      for(int i = 0; i < length; ++i) {
         BlockPos target = axisX ? surface.func_177982_a(i * dir, 0, 0) : surface.func_177982_a(0, 0, i * dir);
         BlockPos base = this.findTerrainSurface(world, target);
         if (base == null || !this.canPlaceLogPileAt(world, base)) {
            return false;
         }
      }

      for(int i = 0; i < length; ++i) {
         BlockPos target = axisX ? surface.func_177982_a(i * dir, 0, 0) : surface.func_177982_a(0, 0, i * dir);
         BlockPos base = this.findTerrainSurface(world, target);
         if (base != null) {
            world.func_180501_a(base, logState, 2);
         }
      }

      if (length >= 3 && random.nextBoolean()) {
         BlockPos topTarget = axisX ? surface.func_177982_a(dir, 1, 0) : surface.func_177982_a(0, 1, dir);
         if (world.func_175623_d(topTarget)) {
            world.func_180501_a(topTarget, logState, 2);
         }
      }

      return true;
   }

   private boolean canPlaceLogPileAt(World world, BlockPos pos) {
      if (pos != null && pos.func_177956_o() > 1) {
         IBlockState below = world.func_180495_p(pos.func_177977_b());
         if (this.isBadVillageSurface(below)) {
            return false;
         } else {
            IBlockState state = world.func_180495_p(pos);
            Block block = state.func_177230_c();
            Material material = state.func_185904_a();
            return block == Blocks.field_150350_a || block == Blocks.field_150431_aC || block == Blocks.field_150329_H || block == Blocks.field_150330_I || material == Material.field_151585_k || material == Material.field_151582_l || material == Material.field_151597_y || state.func_177230_c().func_176200_f(world, pos);
         }
      } else {
         return false;
      }
   }

   private void spawnVillagers(World world, Random random, BlockPos center, int count) {
      if (!world.field_72995_K) {
         for(int i = 0; i < count; ++i) {
            BlockPos pos = this.findVillagerSpawnPos(world, random, center);
            if (pos != null) {
               EntityVillager villager = new EntityVillager(world);
               villager.func_70107_b((double)pos.func_177958_n() + (double)0.5F, (double)pos.func_177956_o(), (double)pos.func_177952_p() + (double)0.5F);
               villager.func_180482_a(world.func_175649_E(pos), (IEntityLivingData)null);
               world.func_72838_d(villager);
            }
         }

      }
   }

   private BlockPos findVillagerSpawnPos(World world, Random random, BlockPos center) {
      for(int tries = 0; tries < 32; ++tries) {
         int x = center.func_177958_n() + random.nextInt(45) - 22;
         int z = center.func_177952_p() + random.nextInt(45) - 22;
         BlockPos pos = this.findTerrainSurface(world, new BlockPos(x, 0, z));
         if (pos != null && world.func_175623_d(pos) && world.func_175623_d(pos.func_177984_a()) && world.func_180495_p(pos.func_177977_b()).isSideSolid(world, pos.func_177977_b(), EnumFacing.UP)) {
            return pos;
         }
      }

      return null;
   }

   private void fillBlacksmithChests(World world, BlockPos origin, Template template, Rotation rotation) {
      if (!world.field_72995_K && world instanceof WorldServer) {
         BlockPos size = template.func_186259_a();
         int maxX = Math.max(size.func_177958_n(), size.func_177952_p()) + 4;
         int maxY = size.func_177956_o() + 4;
         int maxZ = Math.max(size.func_177958_n(), size.func_177952_p()) + 4;

         for(int x = -2; x <= maxX; ++x) {
            for(int y = -2; y <= maxY; ++y) {
               for(int z = -2; z <= maxZ; ++z) {
                  BlockPos pos = origin.func_177982_a(x, y, z);
                  TileEntity te = world.func_175625_s(pos);
                  if (te instanceof TileEntityChest) {
                     this.fillChest((WorldServer)world, (TileEntityChest)te, world.field_73012_v);
                  }
               }
            }
         }

      }
   }

   private void fillChest(WorldServer world, TileEntityChest chest, Random random) {
      for(int i = 0; i < chest.func_70302_i_(); ++i) {
         chest.func_70299_a(i, ItemStack.field_190927_a);
      }

      LootTable table = world.func_184146_ak().func_186521_a(LootTableList.field_186423_e);
      LootContext context = (new LootContext.Builder(world)).func_186471_a();
      List<ItemStack> loot = table.func_186462_a(random, context);
      Collections.shuffle(loot, random);

      for(ItemStack stack : loot) {
         this.addRandomStack(chest, stack, random);
      }

      int berries = 2 + random.nextInt(4);
      this.addRandomStack(chest, new ItemStack(SRPItems.itemThornshadeBerry, berries), random);
   }

   private void addRandomStack(IInventory inventory, ItemStack stack, Random random) {
      if (stack != null && !stack.func_190926_b()) {
         for(int tries = 0; tries < 80; ++tries) {
            int slot = random.nextInt(inventory.func_70302_i_());
            if (inventory.func_70301_a(slot).func_190926_b()) {
               inventory.func_70299_a(slot, stack.func_77946_l());
               return;
            }
         }

      }
   }

   private static final class VillageStyle {
      final int spreadPercent;
      final int optionalBias;
      final int extraVillagers;
      final int logPileBias;

      VillageStyle(int spreadPercent, int optionalBias, int extraVillagers, int logPileBias) {
         this.spreadPercent = spreadPercent;
         this.optionalBias = optionalBias;
         this.extraVillagers = extraVillagers;
         this.logPileBias = logPileBias;
      }
   }

   private static final class Bounds {
      int minX;
      int maxX;
      int minZ;
      int maxZ;

      private Bounds() {
      }
   }
}
