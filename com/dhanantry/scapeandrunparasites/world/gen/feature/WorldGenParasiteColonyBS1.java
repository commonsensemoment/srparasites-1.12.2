package com.dhanantry.scapeandrunparasites.world.gen.feature;

import com.dhanantry.scapeandrunparasites.block.BlockParasiteRubble;
import com.dhanantry.scapeandrunparasites.block.BlockParasiteRubbleDense;
import com.dhanantry.scapeandrunparasites.block.BlockParasiteStain;
import com.dhanantry.scapeandrunparasites.init.SRPBlocks;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class WorldGenParasiteColonyBS1 extends WorldGenParasiteColonyBase {
   private IBlockState floor;
   private IBlockState tacle;
   private IBlockState wall;

   public WorldGenParasiteColonyBS1(boolean notify, int stage) {
      super(notify, stage);
      this.floor = SRPBlocks.ParasiteStain.func_176223_P().func_177226_a(BlockParasiteStain.VARIANT, BlockParasiteStain.EnumType.DIRT);
      this.tacle = SRPBlocks.ParasiteStain.func_176223_P().func_177226_a(BlockParasiteStain.VARIANT, BlockParasiteStain.EnumType.FEELER);
      this.wall = SRPBlocks.ParasiteRubbleDense.func_176223_P().func_177226_a(BlockParasiteRubbleDense.VARIANT, BlockParasiteRubbleDense.EnumType.WALL);
   }

   public boolean func_180709_b(World worldIn, Random rand, BlockPos position) {
      this.placeWallsTopIn(worldIn, position.func_177979_c(3), 3, false, rand, 1, this.floorColony);
      this.addFloor(worldIn, position.func_177979_c(1), 10, true);
      int l1 = 9;
      BlockPos helper = this.placeWallsBottom(worldIn, position, l1, rand, this.wall, position.func_177956_o());
      int l2 = 5;
      helper = this.placeWallsTopIn(worldIn, helper, l2, true, rand, 12, this.wall);
      this.addFloor(worldIn, helper.func_177979_c(l2 + 0), 10, false);
      switch (this.type) {
         case 1:
         case 2:
         case 3:
         default:
            this.replaceLayer(worldIn, position.func_177981_b(0), 10, this.wall, SRPBlocks.ParasiteRubble.func_176223_P().func_177226_a(BlockParasiteRubble.VARIANT, BlockParasiteRubble.EnumType.BONE));
            return true;
      }
   }

   private BlockPos placeWallsBottom(World worldIn, BlockPos position, int loop, Random rand, IBlockState state, int oY) {
      BlockPos currentP = position;

      for(int current = 0; current < loop; currentP = currentP.func_177984_a()) {
         BlockPos helpRoot = currentP;

         for(int i = 0; i <= 3; ++i) {
            BlockPos helper = this.getDirectionRoot(helpRoot, i, 2);
            BlockPos rootH = helper;

            for(int o = 0; o < 1; ++o) {
               for(int times = 1; times <= 1; ++times) {
                  if (o == 0) {
                     helper = this.getDirectionRoot(rootH, (i + 1) % 4, times + 1);
                  } else {
                     helper = this.getDirectionRoot(rootH, (i + 3) % 4, times + 1);
                  }

                  if (!worldIn.func_180495_p(helper.func_177977_b()).func_185913_b()) {
                     this.placeBlock(worldIn, helper.func_177977_b(), state);
                  }

                  this.placeBlock(worldIn, helper, state);
               }
            }

            helper = this.getDirectionRoot(rootH, i, 1);
            rootH = helper;

            for(int o = 0; o < 2; ++o) {
               for(int times = 1; times <= 1; ++times) {
                  if (o == 0) {
                     helper = this.getDirectionRoot(rootH, (i + 1) % 4, times);
                     if (current == 2 && rand.nextInt(2) == 0) {
                        BlockPos var28 = this.directionToGrow(helper, i, false);
                        this.placeBlock(worldIn, var28, this.tacle);

                        while(!worldIn.func_180495_p(var28.func_177977_b()).func_185913_b() && var28.func_177977_b().func_177956_o() >= 1) {
                           if (rand.nextInt(1) == 0) {
                              var28 = this.directionToGrow(var28, i * 10, true);
                           } else {
                              var28 = this.directionToGrow(var28, i, false);
                           }

                           int llimit = var28.func_177956_o() < oY ? 5 : 2;
                           int llimitO = var28.func_177956_o() < oY ? 4 : 0;
                           var28 = this.placeColumn(worldIn, var28, rand.nextInt(llimit) + 2 + llimitO, rand, (double)0.0F, this.tacle);
                        }

                        this.placeBlock(worldIn, var28.func_177977_b(), this.tacle);
                     }

                     if (current == loop - 3) {
                        BlockPos var30 = this.directionToGrow(helper, i, false);
                        if (worldIn.func_180495_p(var30.func_177979_c(4)).func_177230_c() == Blocks.field_150350_a) {
                           BlockPos var34 = this.directionToGrow(helper, i, false);
                           this.placeBlock(worldIn, var34, this.tacle);

                           while(!worldIn.func_180495_p(var34.func_177977_b()).func_185913_b() && var34.func_177977_b().func_177956_o() >= 1) {
                              if (rand.nextInt(1) == 0) {
                                 var34 = this.directionToGrow(var34, i * 10, true);
                              } else {
                                 var34 = this.directionToGrow(var34, i, false);
                              }

                              int llimit = var34.func_177956_o() < oY ? 5 : 2;
                              int llimitO = var34.func_177956_o() < oY ? 4 : 0;
                              var34 = this.placeColumn(worldIn, var34, rand.nextInt(llimit) + 2 + llimitO, rand, (double)0.0F, this.tacle);
                           }

                           this.placeBlock(worldIn, var34.func_177977_b(), this.tacle);
                        }
                     }
                  } else {
                     helper = this.getDirectionRoot(rootH, (i + 3) % 4, times);
                     if (current == 5 && times != 1 && rand.nextInt(2) == 0) {
                        BlockPos atm = this.directionToGrow(helper, i, false);
                        this.placeBlock(worldIn, atm, this.tacle);

                        while(!worldIn.func_180495_p(atm.func_177977_b()).func_185913_b() && atm.func_177977_b().func_177956_o() >= 1) {
                           if (rand.nextInt(1) == 0) {
                              atm = this.directionToGrow(atm, i * 10 + 1, true);
                           } else {
                              atm = this.directionToGrow(atm, i, false);
                           }

                           int llimit = atm.func_177956_o() < oY ? 5 : 2;
                           int llimitO = atm.func_177956_o() < oY ? 4 : 0;
                           atm = this.placeColumn(worldIn, atm, rand.nextInt(llimit) + 2 + llimitO, rand, (double)0.0F, this.tacle);
                        }

                        this.placeBlock(worldIn, atm.func_177977_b(), this.tacle);
                     }

                     if (current == loop - 2 && times != 1) {
                        BlockPos var27 = this.directionToGrow(helper, i, false);
                        if (worldIn.func_180495_p(var27.func_177979_c(5)).func_177230_c() == Blocks.field_150350_a) {
                           BlockPos atm = this.directionToGrow(helper, i, false);
                           this.placeBlock(worldIn, atm, this.tacle);

                           while(!worldIn.func_180495_p(atm.func_177977_b()).func_185913_b() && atm.func_177977_b().func_177956_o() >= 1) {
                              if (rand.nextInt(1) == 0) {
                                 atm = this.directionToGrow(atm, i * 10 + 1, true);
                              } else {
                                 atm = this.directionToGrow(atm, i, false);
                              }

                              int llimit = atm.func_177956_o() < oY ? 5 : 2;
                              int llimitO = atm.func_177956_o() < oY ? 4 : 0;
                              atm = this.placeColumn(worldIn, atm, rand.nextInt(llimit) + 2 + llimitO, rand, (double)0.0F, this.tacle);
                           }

                           this.placeBlock(worldIn, atm.func_177977_b(), this.tacle);
                        }
                     }
                  }

                  if (!worldIn.func_180495_p(helper.func_177977_b()).func_185913_b()) {
                     this.placeBlock(worldIn, helper.func_177977_b(), state);
                  }

                  this.placeBlock(worldIn, helper, state);
               }
            }

            helper = this.getDirectionRoot(rootH, i, 0);
            if (!worldIn.func_180495_p(helper.func_177977_b()).func_185913_b()) {
               this.placeBlock(worldIn, helper.func_177977_b(), state);
            }

            this.placeBlock(worldIn, helper, state);
         }

         ++current;
      }

      return currentP;
   }

   private BlockPos placeWallsTopIn(World worldIn, BlockPos position, int loop, boolean vine, Random rand, int longer, IBlockState state) {
      BlockPos currentP = position;

      for(int current = 0; current < loop; currentP = currentP.func_177984_a()) {
         BlockPos helpRoot = currentP;

         for(int i = 0; i <= 3; ++i) {
            BlockPos helper = this.getDirectionRoot(helpRoot, i, 3);
            BlockPos rootH = helper;

            for(int o = 0; o < 2; ++o) {
               for(int times = 1; times <= 1; ++times) {
                  if (o == 0) {
                     helper = this.getDirectionRoot(rootH, (i + 1) % 4, times + 1);
                  } else {
                     helper = this.getDirectionRoot(rootH, (i + 3) % 4, times + 1);
                  }

                  this.placeBlock(worldIn, helper, state);
                  if (vine && current == 0 && rand.nextBoolean()) {
                     this.addVines(worldIn, helper.func_177977_b(), rand, longer);
                  }
               }
            }

            helper = this.getDirectionRoot(rootH, i, 1);
            rootH = helper;

            for(int o = 0; o < 2; ++o) {
               for(int times = 1; times <= 1; ++times) {
                  if (o == 0) {
                     helper = this.getDirectionRoot(rootH, (i + 1) % 4, times);
                  } else {
                     helper = this.getDirectionRoot(rootH, (i + 3) % 4, times);
                  }

                  this.placeBlock(worldIn, helper, state);
                  if (vine && current == 0 && rand.nextBoolean()) {
                     this.addVines(worldIn, helper.func_177977_b(), rand, longer);
                  }
               }
            }

            helper = this.getDirectionRoot(rootH, i, 0);
            this.placeBlock(worldIn, helper, state);
            if (vine && current == 0 && rand.nextBoolean()) {
               this.addVines(worldIn, helper.func_177977_b(), rand, longer);
            }
         }

         ++current;
      }

      return currentP;
   }

   private void addEntrance(World worldIn, BlockPos position, Random rand, IBlockState state) {
      int chance = 1;

      for(int i = 0; i <= 3; ++i) {
         if (rand.nextInt(chance) == 0) {
            BlockPos helper2 = this.getDirectionRoot(position, i, 5);
            BlockPos root = helper2;

            for(int door = 0; door < 5; ++door) {
               worldIn.func_175656_a(this.getDirectionRoot(helper2.func_177981_b(door), i, 1), Blocks.field_150350_a.func_176223_P());
               if (door == 4) {
                  this.addVines(worldIn, this.getDirectionRoot(helper2.func_177981_b(door), i, 1), rand, rand.nextInt(4) + 2);
               }

               if (door == 4) {
                  BlockPos atmd = this.getDirectionRoot(helper2.func_177981_b(door), i, 1);

                  for(int o = 0; o < 2; ++o) {
                     if (o == 0) {
                        helper2 = this.getDirectionRoot(atmd, (i + 1) % 4, 1);
                     } else {
                        helper2 = this.getDirectionRoot(atmd, (i + 3) % 4, 1);
                     }

                     this.placeBlock(worldIn, helper2, state);
                     this.addVines(worldIn, helper2.func_177977_b(), rand, rand.nextInt(4) + 2);
                  }
               }
            }

            for(int o = 0; o < 2; ++o) {
               for(int times = 1; times <= 2; ++times) {
                  if (o == 0) {
                     helper2 = this.getDirectionRoot(root, (i + 1) % 4, times);
                  } else {
                     helper2 = this.getDirectionRoot(root, (i + 3) % 4, times);
                  }

                  if (times == 2) {
                     helper2 = this.getDirectionRoot(helper2, i, 1);
                     this.placeColumn(worldIn, helper2.func_177981_b(3), 3, rand, (double)0.0F, this.wall);
                     helper2 = this.getDirectionRoot(helper2, i, 1);
                     this.placeBlock(worldIn, helper2, state);

                     for(int door = 0; door < 1; ++door) {
                        if (o == 0) {
                           helper2 = this.getDirectionRoot(root, (i + 1) % 4, 3);
                        } else {
                           helper2 = this.getDirectionRoot(root, (i + 3) % 4, 3);
                        }

                        this.placeBlock(worldIn, helper2, state);
                        helper2 = this.getDirectionRoot(helper2, i, 1);
                        this.placeBlock(worldIn, helper2, state);
                     }
                  } else {
                     for(int door = 0; door < 4; ++door) {
                        worldIn.func_175656_a(helper2.func_177981_b(door), Blocks.field_150350_a.func_176223_P());
                     }
                  }
               }
            }

            chance += 2 + i;
         }
      }

   }
}
