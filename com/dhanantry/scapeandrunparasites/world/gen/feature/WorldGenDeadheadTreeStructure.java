package com.dhanantry.scapeandrunparasites.world.gen.feature;

import com.dhanantry.scapeandrunparasites.block.BlockParasiteTrunk;
import com.dhanantry.scapeandrunparasites.init.SRPBlocks;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Mirror;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Rotation;
import net.minecraft.util.EnumFacing.Axis;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.gen.feature.WorldGenerator;
import net.minecraft.world.gen.structure.template.PlacementSettings;
import net.minecraft.world.gen.structure.template.Template;
import net.minecraft.world.gen.structure.template.TemplateManager;

public class WorldGenDeadheadTreeStructure extends WorldGenerator {
   private static final int SOURCE_SEARCH_RADIUS = 6;
   private static final int LOWER_TRUNK_SEARCH_RADIUS = 5;
   private static final int LOWER_TRUNK_SEARCH_DEPTH = 96;
   private static final int ROOT_MAX_DEPTH = 48;
   private static final int ROOT_LEAF_START_DEPTH = 5;
   private static final float ROOT_WANDER_CHANCE = 0.22F;
   private static final float ROOT_LEAF_CHANCE = 0.28F;
   private static final EnumFacing[] ROOT_DIRECTIONS;
   private final boolean mushroomMode;
   private final boolean rootMode;
   private static final TreeTemplate[] TREES;

   public WorldGenDeadheadTreeStructure(boolean notify) {
      this(notify, false, false);
   }

   public WorldGenDeadheadTreeStructure(boolean notify, boolean mushroomMode) {
      this(notify, mushroomMode, false);
   }

   public WorldGenDeadheadTreeStructure(boolean notify, boolean mushroomMode, boolean rootMode) {
      super(notify);
      this.mushroomMode = mushroomMode;
      this.rootMode = rootMode;
   }

   public boolean func_180709_b(World worldIn, Random rand, BlockPos position) {
      if (!(worldIn instanceof WorldServer)) {
         return false;
      } else {
         WorldServer worldServer = (WorldServer)worldIn;
         MinecraftServer server = worldServer.func_73046_m();
         if (server == null) {
            return false;
         } else {
            boolean stackingOnDeadheadLeaves = this.mushroomMode && this.isDeadheadLeaves(worldIn.func_180495_p(position));
            TreeTemplate selected = TREES[rand.nextInt(TREES.length)];
            Rotation rotation = Rotation.values()[rand.nextInt(Rotation.values().length)];
            TemplateManager templateManager = worldServer.func_184163_y();
            Template template = templateManager.func_186237_a(server, new ResourceLocation("srparasites", selected.name));
            if (template == null) {
               return false;
            } else {
               PlacementSettings settings = (new PlacementSettings()).func_186214_a(Mirror.NONE).func_186220_a(rotation).func_186222_a(true).func_186226_b(true);
               BlockPos transformedAnchor = Template.func_186266_a(settings, selected.saplingAnchor);
               BlockPos origin = position.func_177973_b(transformedAnchor);
               BlockPos[] bounds = this.getTransformedBounds(template, settings, origin);
               BlockPos min = bounds[0];
               BlockPos max = bounds[1];
               if (min.func_177956_o() >= 0 && max.func_177956_o() < worldIn.func_72800_K()) {
                  if (!worldIn.func_175707_a(min, max)) {
                     return false;
                  } else {
                     List<PreservedBlock> preservedIce = this.capturePreservedIce(worldIn, min, max);
                     template.func_189962_a(worldIn, origin, settings, 3);
                     this.restorePreservedIce(worldIn, preservedIce);
                     if (this.rootMode && !this.mushroomMode) {
                        this.growFloatingRoots(worldIn, rand, min, max);
                     }

                     if (stackingOnDeadheadLeaves) {
                        this.connectStackedTree(worldIn, position, min, max);
                     }

                     return true;
                  }
               } else {
                  return false;
               }
            }
         }
      }
   }

   private List<PreservedBlock> capturePreservedIce(World world, BlockPos min, BlockPos max) {
      List<PreservedBlock> preserved = new ArrayList();

      for(int x = min.func_177958_n(); x <= max.func_177958_n(); ++x) {
         for(int y = min.func_177956_o(); y <= max.func_177956_o(); ++y) {
            for(int z = min.func_177952_p(); z <= max.func_177952_p(); ++z) {
               BlockPos pos = new BlockPos(x, y, z);
               IBlockState state = world.func_180495_p(pos);
               if (this.isPreservedIce(state)) {
                  preserved.add(new PreservedBlock(pos, state));
               }
            }
         }
      }

      return preserved;
   }

   private void restorePreservedIce(World world, List<PreservedBlock> preserved) {
      for(PreservedBlock entry : preserved) {
         world.func_180501_a(entry.pos, entry.state, 2);
      }

   }

   private boolean isPreservedIce(IBlockState state) {
      return state.func_177230_c() == Blocks.field_150432_aD || state.func_177230_c() == Blocks.field_150403_cj || state.func_177230_c() == Blocks.field_185778_de;
   }

   private void growFloatingRoots(World world, Random rand, BlockPos min, BlockPos max) {
      for(BlockPos start : this.findLowestTrunkLayer(world, min, max)) {
         this.growSingleRoot(world, rand, start);
      }

   }

   private List<BlockPos> findLowestTrunkLayer(World world, BlockPos min, BlockPos max) {
      List<BlockPos> result = new ArrayList();

      for(int y = min.func_177956_o(); y <= max.func_177956_o(); ++y) {
         result.clear();

         for(int x = min.func_177958_n(); x <= max.func_177958_n(); ++x) {
            for(int z = min.func_177952_p(); z <= max.func_177952_p(); ++z) {
               BlockPos pos = new BlockPos(x, y, z);
               if (this.isDeadheadTrunk(world.func_180495_p(pos))) {
                  result.add(pos);
               }
            }
         }

         if (!result.isEmpty()) {
            return new ArrayList(result);
         }
      }

      return result;
   }

   private void growSingleRoot(World world, Random rand, BlockPos start) {
      BlockPos cursor = start;
      List<BlockPos> rootBlocks = new ArrayList();
      int verticalDepth = 0;

      for(int i = 0; i < 48; ++i) {
         BlockPos below = cursor.func_177977_b();
         if (this.isRootGround(world, below) || !this.canRootReplace(world, below)) {
            break;
         }

         this.placeRootTrunk(world, below);
         rootBlocks.add(below);
         cursor = below;
         ++verticalDepth;
         if (rand.nextFloat() < 0.22F) {
            EnumFacing direction = ROOT_DIRECTIONS[rand.nextInt(ROOT_DIRECTIONS.length)];
            BlockPos side = below.func_177972_a(direction);
            if (this.canRootReplace(world, side) && !this.isRootGround(world, side.func_177977_b())) {
               this.placeRootTrunk(world, side);
               rootBlocks.add(side);
               cursor = side;
            }
         }
      }

      if (verticalDepth > 5) {
         this.addRootLeaves(world, rand, rootBlocks);
      }

   }

   private void addRootLeaves(World world, Random rand, List<BlockPos> rootBlocks) {
      if (rootBlocks.size() > 5) {
         IBlockState leaves = SRPBlocks.DeadheadLeaves.func_176223_P();

         for(int i = 5; i < rootBlocks.size(); ++i) {
            if (!(rand.nextFloat() >= 0.28F)) {
               BlockPos rootPos = (BlockPos)rootBlocks.get(i);
               int attempts = 1 + rand.nextInt(2);

               for(int j = 0; j < attempts; ++j) {
                  EnumFacing direction = ROOT_DIRECTIONS[rand.nextInt(ROOT_DIRECTIONS.length)];
                  BlockPos leafPos = rootPos.func_177972_a(direction);
                  if (this.canPlaceRootLeaf(world, leafPos)) {
                     world.func_180501_a(leafPos, leaves, 2);
                  }
               }
            }
         }

      }
   }

   private boolean canPlaceRootLeaf(World world, BlockPos pos) {
      if (pos.func_177956_o() > 0 && pos.func_177956_o() < world.func_72800_K()) {
         IBlockState state = world.func_180495_p(pos);
         if (this.isDeadheadTrunk(state)) {
            return false;
         } else if (state.func_177230_c().isLeaves(state, world, pos)) {
            return false;
         } else {
            return world.func_175623_d(pos) || state.func_177230_c().func_176200_f(world, pos);
         }
      } else {
         return false;
      }
   }

   private boolean isRootGround(World world, BlockPos pos) {
      if (pos.func_177956_o() <= 0) {
         return true;
      } else {
         IBlockState state = world.func_180495_p(pos);
         if (this.isDeadheadTrunk(state)) {
            return true;
         } else if (state.func_177230_c().isLeaves(state, world, pos)) {
            return false;
         } else if (!world.func_175623_d(pos) && !state.func_177230_c().func_176200_f(world, pos)) {
            return state.func_185904_a().func_76220_a() || state.func_185904_a().func_76224_d();
         } else {
            return false;
         }
      }
   }

   private boolean canRootReplace(World world, BlockPos pos) {
      if (pos.func_177956_o() > 0 && pos.func_177956_o() < world.func_72800_K()) {
         IBlockState state = world.func_180495_p(pos);
         if (world.func_175623_d(pos)) {
            return true;
         } else {
            return state.func_177230_c().isLeaves(state, world, pos) ? true : state.func_177230_c().func_176200_f(world, pos);
         }
      } else {
         return false;
      }
   }

   private void placeRootTrunk(World world, BlockPos pos) {
      world.func_180501_a(pos, this.getDeadheadTrunkState(), 2);
   }

   private void connectStackedTree(World world, BlockPos anchor, BlockPos min, BlockPos max) {
      BlockPos upperTrunk = this.findLowestUpperTrunk(world, anchor, min, max);
      if (upperTrunk != null) {
         BlockPos lowerTrunk = this.findHighestLowerTrunk(world, upperTrunk);
         if (lowerTrunk != null) {
            List<BlockPos> path = this.buildDownwardPath(upperTrunk, lowerTrunk);
            if (this.canCarveConnection(world, path, lowerTrunk)) {
               IBlockState trunkState = this.getDeadheadTrunkState();

               for(BlockPos pos : path) {
                  if (!this.isDeadheadTrunk(world.func_180495_p(pos))) {
                     world.func_180501_a(pos, trunkState, 2);
                  }
               }

            }
         }
      }
   }

   private BlockPos findLowestUpperTrunk(World world, BlockPos anchor, BlockPos min, BlockPos max) {
      int minX = Math.max(min.func_177958_n(), anchor.func_177958_n() - 6);
      int maxX = Math.min(max.func_177958_n(), anchor.func_177958_n() + 6);
      int minZ = Math.max(min.func_177952_p(), anchor.func_177952_p() - 6);
      int maxZ = Math.min(max.func_177952_p(), anchor.func_177952_p() + 6);
      int minY = Math.max(min.func_177956_o(), anchor.func_177956_o());
      int maxY = max.func_177956_o();
      BlockPos best = null;
      long bestHorizontalDistance = Long.MAX_VALUE;

      for(int y = minY; y <= maxY; ++y) {
         BlockPos bestAtY = null;
         long bestAtYDistance = Long.MAX_VALUE;

         for(int x = minX; x <= maxX; ++x) {
            for(int z = minZ; z <= maxZ; ++z) {
               BlockPos pos = new BlockPos(x, y, z);
               IBlockState state = world.func_180495_p(pos);
               if (this.isDeadheadTrunk(state)) {
                  long dx = (long)(x - anchor.func_177958_n());
                  long dz = (long)(z - anchor.func_177952_p());
                  long distance = dx * dx + dz * dz;
                  if (distance < bestAtYDistance) {
                     bestAtYDistance = distance;
                     bestAtY = pos;
                  }
               }
            }
         }

         if (bestAtY != null) {
            best = bestAtY;
            break;
         }
      }

      return best;
   }

   private BlockPos findHighestLowerTrunk(World world, BlockPos upperTrunk) {
      int minY = Math.max(1, upperTrunk.func_177956_o() - 96);

      for(int y = upperTrunk.func_177956_o() - 1; y >= minY; --y) {
         BlockPos bestAtY = null;
         long bestDistance = Long.MAX_VALUE;

         for(int x = upperTrunk.func_177958_n() - 5; x <= upperTrunk.func_177958_n() + 5; ++x) {
            for(int z = upperTrunk.func_177952_p() - 5; z <= upperTrunk.func_177952_p() + 5; ++z) {
               BlockPos pos = new BlockPos(x, y, z);
               IBlockState state = world.func_180495_p(pos);
               if (this.isDeadheadTrunk(state)) {
                  long dx = (long)(x - upperTrunk.func_177958_n());
                  long dz = (long)(z - upperTrunk.func_177952_p());
                  long distance = dx * dx + dz * dz;
                  if (distance < bestDistance) {
                     bestDistance = distance;
                     bestAtY = pos;
                  }
               }
            }
         }

         if (bestAtY != null) {
            return bestAtY;
         }
      }

      return null;
   }

   private List<BlockPos> buildDownwardPath(BlockPos upper, BlockPos lower) {
      List<BlockPos> path = new ArrayList();
      BlockPos cursor = upper;
      int totalDrop = Math.max(1, upper.func_177956_o() - lower.func_177956_o());

      for(int step = 1; cursor.func_177956_o() > lower.func_177956_o(); ++step) {
         cursor = cursor.func_177977_b();
         this.addUnique(path, cursor);
         double progress = Math.min((double)1.0F, (double)step / (double)totalDrop);
         int desiredX = (int)Math.round((double)upper.func_177958_n() + (double)(lower.func_177958_n() - upper.func_177958_n()) * progress);
         int desiredZ = (int)Math.round((double)upper.func_177952_p() + (double)(lower.func_177952_p() - upper.func_177952_p()) * progress);

         while(cursor.func_177958_n() != desiredX) {
            cursor = cursor.func_177982_a(Integer.compare(desiredX, cursor.func_177958_n()), 0, 0);
            this.addUnique(path, cursor);
         }

         while(cursor.func_177952_p() != desiredZ) {
            cursor = cursor.func_177982_a(0, 0, Integer.compare(desiredZ, cursor.func_177952_p()));
            this.addUnique(path, cursor);
         }
      }

      while(cursor.func_177958_n() != lower.func_177958_n()) {
         cursor = cursor.func_177982_a(Integer.compare(lower.func_177958_n(), cursor.func_177958_n()), 0, 0);
         this.addUnique(path, cursor);
      }

      while(cursor.func_177952_p() != lower.func_177952_p()) {
         cursor = cursor.func_177982_a(0, 0, Integer.compare(lower.func_177952_p(), cursor.func_177952_p()));
         this.addUnique(path, cursor);
      }

      return path;
   }

   private boolean canCarveConnection(World world, List<BlockPos> path, BlockPos targetTrunk) {
      for(BlockPos pos : path) {
         IBlockState state = world.func_180495_p(pos);
         if (!pos.equals(targetTrunk) && !this.isDeadheadTrunk(state) && !world.func_175623_d(pos) && !state.func_177230_c().isLeaves(state, world, pos) && !state.func_177230_c().func_176200_f(world, pos)) {
            return false;
         }
      }

      return true;
   }

   private void addUnique(List<BlockPos> path, BlockPos pos) {
      if (path.isEmpty() || !((BlockPos)path.get(path.size() - 1)).equals(pos)) {
         path.add(pos);
      }

   }

   private boolean isDeadheadLeaves(IBlockState state) {
      return state.func_177230_c() == SRPBlocks.DeadheadLeaves;
   }

   private boolean isDeadheadTrunk(IBlockState state) {
      return state.func_177230_c() == SRPBlocks.ParasiteTrunk && state.func_177229_b(BlockParasiteTrunk.VARIANT) == BlockParasiteTrunk.EnumType.DEADHEAD;
   }

   private IBlockState getDeadheadTrunkState() {
      return SRPBlocks.ParasiteTrunk.func_176223_P().func_177226_a(BlockParasiteTrunk.VARIANT, BlockParasiteTrunk.EnumType.DEADHEAD).func_177226_a(BlockParasiteTrunk.field_176298_M, Axis.Y);
   }

   private BlockPos[] getTransformedBounds(Template template, PlacementSettings settings, BlockPos origin) {
      BlockPos size = template.func_186259_a();
      int x1 = Math.max(0, size.func_177958_n() - 1);
      int y1 = Math.max(0, size.func_177956_o() - 1);
      int z1 = Math.max(0, size.func_177952_p() - 1);
      BlockPos[] corners = new BlockPos[]{new BlockPos(0, 0, 0), new BlockPos(x1, 0, 0), new BlockPos(0, y1, 0), new BlockPos(0, 0, z1), new BlockPos(x1, y1, 0), new BlockPos(x1, 0, z1), new BlockPos(0, y1, z1), new BlockPos(x1, y1, z1)};
      int minX = Integer.MAX_VALUE;
      int minY = Integer.MAX_VALUE;
      int minZ = Integer.MAX_VALUE;
      int maxX = Integer.MIN_VALUE;
      int maxY = Integer.MIN_VALUE;
      int maxZ = Integer.MIN_VALUE;

      for(BlockPos corner : corners) {
         BlockPos transformed = Template.func_186266_a(settings, corner).func_177971_a(origin);
         minX = Math.min(minX, transformed.func_177958_n());
         minY = Math.min(minY, transformed.func_177956_o());
         minZ = Math.min(minZ, transformed.func_177952_p());
         maxX = Math.max(maxX, transformed.func_177958_n());
         maxY = Math.max(maxY, transformed.func_177956_o());
         maxZ = Math.max(maxZ, transformed.func_177952_p());
      }

      return new BlockPos[]{new BlockPos(minX, minY, minZ), new BlockPos(maxX, maxY, maxZ)};
   }

   static {
      ROOT_DIRECTIONS = new EnumFacing[]{EnumFacing.NORTH, EnumFacing.SOUTH, EnumFacing.WEST, EnumFacing.EAST};
      TREES = new TreeTemplate[]{new TreeTemplate("deadhead_tree_large_1", new BlockPos(4, 0, 5)), new TreeTemplate("deadhead_tree_large_2", new BlockPos(5, 0, 5)), new TreeTemplate("deadhead_tree_large_3", new BlockPos(4, 0, 5)), new TreeTemplate("deadhead_tree_large_4", new BlockPos(6, 0, 6))};
   }

   private static class PreservedBlock {
      private final BlockPos pos;
      private final IBlockState state;

      private PreservedBlock(BlockPos pos, IBlockState state) {
         this.pos = pos;
         this.state = state;
      }
   }

   private static class TreeTemplate {
      private final String name;
      private final BlockPos saplingAnchor;

      private TreeTemplate(String name, BlockPos saplingAnchor) {
         this.name = name;
         this.saplingAnchor = saplingAnchor;
      }
   }
}
