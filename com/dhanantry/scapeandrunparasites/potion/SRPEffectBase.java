package com.dhanantry.scapeandrunparasites.potion;

import com.dhanantry.scapeandrunparasites.SRPMain;
import com.dhanantry.scapeandrunparasites.client.particle.ParticleSpawner;
import com.dhanantry.scapeandrunparasites.client.particle.SRPEnumParticle;
import com.dhanantry.scapeandrunparasites.entity.EntityParasiticScent;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityPMalleable;
import com.dhanantry.scapeandrunparasites.init.SRPPotions;
import com.dhanantry.scapeandrunparasites.network.SRPPacketParticle;
import com.dhanantry.scapeandrunparasites.util.ParasiteEventEntity;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigSystems;
import com.dhanantry.scapeandrunparasites.world.SRPSaveData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Items;
import net.minecraft.init.MobEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.stats.StatList;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.apache.logging.log4j.Level;

public class SRPEffectBase extends Potion {
   private ResourceLocation icon;

   public SRPEffectBase(String name, boolean isBadEffectIn, int liquidColorIn, int IconIndexX, int IconIndexY) {
      super(isBadEffectIn, liquidColorIn);
      this.setRegistryName("srparasites:" + name);
      this.func_76390_b("mob_effect." + this.getRegistryName());
      this.func_76399_b(IconIndexX, IconIndexY);
      this.icon = new ResourceLocation("srparasites:textures/gui/potion_" + name + ".png");
   }

   public boolean func_76400_d() {
      return false;
   }

   public List<ItemStack> getCurativeItems() {
      return new ArrayList();
   }

   public boolean func_76397_a(int duration, int amplifier) {
      if (this != SRPPotions.BLEED_E && this != SRPPotions.EPEL_E && this != SRPPotions.DLER_E && this != SRPPotions.CORRO_E && this != SRPPotions.FOSTER_E) {
         return true;
      } else {
         int j = 25 >> amplifier;
         if (j > 0) {
            return duration % j == 0;
         } else {
            return true;
         }
      }
   }

   public void func_76394_a(EntityLivingBase entity, int amplifier) {
      if (this == SRPPotions.BLEED_E) {
         if (entity.field_70170_p.field_72995_K) {
            return;
         }

         float damage = entity.func_110138_aP() * SRPConfigSystems.bleedingDamage;
         if (entity.field_70165_t != entity.field_70169_q || entity.field_70161_v != entity.field_70166_s) {
            damage *= (float)(amplifier + 1);
         }

         damage = Math.min(damage, SRPConfigSystems.bleedingDamageCap);
         entity.func_70097_a(DamageSource.field_76376_m, damage);
      } else if (this == SRPPotions.CORRO_E) {
         if (entity.field_70170_p.field_72995_K) {
            return;
         }

         this.effectCORRO(entity, amplifier);
      } else if (this == SRPPotions.COTH_E) {
         if (entity.field_70170_p.field_72995_K) {
            return;
         }

         this.effectCOTH(entity, amplifier);
      } else if (this == SRPPotions.RAGE_E) {
         if (entity.field_70170_p.field_72995_K) {
            for(int i = 0; i <= 3; ++i) {
               this.spawnParticles(SRPEnumParticle.GCLOUD, new Random(), entity);
            }
         }
      } else if (this == SRPPotions.PREY_E) {
         if (entity.field_70170_p.field_72995_K) {
            return;
         }

         this.effectPrey(entity, amplifier);
      } else if (this == SRPPotions.DLER_E) {
         if (entity.field_70170_p.field_72995_K) {
            return;
         }

         this.effectNeedler(entity, amplifier);
      } else if (this == SRPPotions.FOSTER_E) {
         if (entity.field_70170_p.field_72995_K) {
            return;
         }

         this.effectFoster(entity, amplifier);
      }

   }

   private void spawnParticles(SRPEnumParticle particleType, Random rand, EntityLivingBase entity) {
      double d0 = rand.nextGaussian() * 0.02;
      double d1 = rand.nextGaussian() * 0.02;
      double d2 = rand.nextGaussian() * 0.02;
      ParticleSpawner.spawnParticle(particleType, entity.field_70165_t + (double)(rand.nextFloat() * entity.field_70130_N * 2.0F) - (double)entity.field_70130_N, entity.field_70163_u + (double)0.5F + (double)(rand.nextFloat() * entity.field_70131_O), entity.field_70161_v + (double)(rand.nextFloat() * entity.field_70130_N * 2.0F) - (double)entity.field_70130_N, d0, d1, d2, 0, 0, 0);
   }

   private void InfectNearby(EntityLivingBase entity, int range) {
      if (SRPConfigSystems.cothAura != 0) {
         AxisAlignedBB axisalignedbb = (new AxisAlignedBB(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, entity.field_70165_t + (double)1.0F, entity.field_70163_u + (double)1.0F, entity.field_70161_v + (double)1.0F)).func_186662_g((double)range);

         for(EntityLivingBase mob : entity.field_70170_p.func_72872_a(EntityLivingBase.class, axisalignedbb)) {
            if (mob != entity && !mob.func_70644_a(SRPPotions.COTH_E)) {
               if (mob.func_70644_a(SRPPotions.EPEL_E)) {
                  if (mob.field_70170_p.field_73012_v.nextDouble() >= SRPConfigSystems.epelChanceCOTH) {
                     mob.func_70690_d(new PotionEffect(SRPPotions.COTH_E, 4800, 0, false, false));
                  }
               } else if (entity.func_70685_l(mob)) {
                  mob.func_70690_d(new PotionEffect(SRPPotions.COTH_E, 4800, 0, false, false));
               }
            }
         }

      }
   }

   private void effectCOTH(EntityLivingBase entity, int amplifier) {
      if (!(entity instanceof EntityPlayer)) {
         boolean flag = !entity.field_70170_p.field_72995_K;
         boolean particle = false;
         int dur = entity.func_70660_b(SRPPotions.COTH_E).func_76459_b();
         switch (entity.func_70660_b(SRPPotions.COTH_E).func_76458_c()) {
            case 0:
               if (dur < 200 && flag) {
                  NBTTagCompound tags = entity.getEntityData();
                  if (tags.func_74764_b("srpcothimmunity")) {
                     if (tags.func_74762_e("srpcothimmunity") != 0) {
                        entity.func_70690_d(new PotionEffect(SRPPotions.COTH_E, 3600, 1, false, false));
                     } else {
                        entity.func_184596_c(SRPPotions.COTH_E);
                     }
                  }
               }
               break;
            case 1:
               if (flag) {
                  boolean tickFlag = entity.field_70173_aa % 20 == 0;
                  if (tickFlag) {
                     this.InfectNearby(entity, SRPConfigSystems.cothAura);
                  }

                  if (entity.func_110138_aP() * SRPConfigSystems.cothUnhide > entity.func_110143_aJ() && entity.func_110143_aJ() > 0.0F) {
                     NBTTagCompound tags = entity.getEntityData();
                     if (tags.func_74764_b("srpcothimmunity")) {
                        if (tags.func_74762_e("srpcothimmunity") != 0 && tickFlag) {
                           ParasiteEventEntity.spawnInsider(entity, entity.field_70170_p, tags);
                        }

                        if (tags.func_74762_e("srpcothimmunity") > 1) {
                           particle = true;
                        }
                     } else {
                        entity.func_184596_c(SRPPotions.COTH_E);
                     }
                  }

                  if (dur < 200) {
                     NBTTagCompound tags = entity.getEntityData();
                     if (tags.func_74764_b("srpcothimmunity")) {
                        if (tags.func_74762_e("srpcothimmunity") != 0) {
                           entity.func_70690_d(new PotionEffect(SRPPotions.COTH_E, 3600, 2, false, false));
                           if (!entity.field_70170_p.field_72995_K && SRPConfigSystems.useEvolution) {
                              SRPSaveData data = SRPSaveData.get(entity.field_70170_p);
                              data.setTotalKills(entity.field_70170_p.field_73011_w.getDimension(), SRPConfigSystems.valueCOTH, true, entity.field_70170_p, true);
                              if (data.getEvolutionPhase(entity.field_70170_p.field_73011_w.getDimension()) >= SRPConfigSystems.evolutionAssimilatedDehiding) {
                                 int key = tags.func_74762_e("srpcothimmunity");
                                 ++key;
                                 tags.func_74768_a("srpcothimmunity", key);
                              }
                           }
                        } else {
                           entity.func_184596_c(SRPPotions.COTH_E);
                        }
                     }
                  }
               }
               break;
            default:
               if (flag) {
                  boolean tickFlag = entity.field_70173_aa % 20 == 0;
                  NBTTagCompound tags = entity.getEntityData();
                  if (tags.func_74764_b("srpcothimmunity")) {
                     if (tags.func_74762_e("srpcothimmunity") > 1) {
                        if (tickFlag) {
                           ParasiteEventEntity.convertEntity(entity, tags, false, SRPConfigSystems.COTHVictimParasite);
                        }

                        particle = true;
                     } else {
                        if (tickFlag) {
                           this.InfectNearby(entity, SRPConfigSystems.cothAura);
                        }

                        if (entity.func_110138_aP() * SRPConfigSystems.cothUnhide > entity.func_110143_aJ() && entity.func_110143_aJ() > 0.0F && tickFlag) {
                           if (tags.func_74762_e("srpcothimmunity") != 0) {
                              ParasiteEventEntity.convertEntity(entity, tags, false, SRPConfigSystems.COTHVictimParasite);
                           }

                           if (tags.func_74762_e("srpcothimmunity") > 1) {
                              particle = true;
                           }
                        }

                        if (dur < 200) {
                           entity.func_70690_d(new PotionEffect(SRPPotions.COTH_E, 3600, 2, false, false));
                           if (SRPConfigSystems.useEvolution && SRPSaveData.get(entity.field_70170_p).getEvolutionPhase(entity.field_70170_p.field_73011_w.getDimension()) >= SRPConfigSystems.evolutionAssimilatedDehiding) {
                              int key = tags.func_74762_e("srpcothimmunity");
                              ++key;
                              tags.func_74768_a("srpcothimmunity", key);
                           }
                        }
                     }
                  } else {
                     entity.func_184596_c(SRPPotions.COTH_E);
                  }
               }
         }

         if (particle) {
            SRPMain.network.sendToAll(new SRPPacketParticle(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, entity.field_70130_N, entity.field_70131_O, (byte)1));
         }

      }
   }

   private void effectPrey(EntityLivingBase entity, int amplifier) {
      if (entity instanceof EntityPlayer) {
         EntityPlayer pa = (EntityPlayer)entity;
         if (pa.func_175149_v() || pa.func_184812_l_()) {
            return;
         }
      }

      if (entity.field_70173_aa % 40 == 0) {
         List<Entity> serverList = entity.field_70170_p.field_72996_f;
         int count = 0;

         for(int x = 0; x < serverList.size(); ++x) {
            if (serverList.get(x) instanceof EntityParasiticScent) {
               ++count;
            }
         }

         if (count > SRPConfigSystems.scentCap) {
            return;
         }

         AxisAlignedBB axisalignedbb = (new AxisAlignedBB(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, entity.field_70165_t + (double)1.0F, entity.field_70163_u + (double)1.0F, entity.field_70161_v + (double)1.0F)).func_186662_g((double)64.0F);

         for(EntityParasiticScent mob : entity.field_70170_p.func_72872_a(EntityParasiticScent.class, axisalignedbb)) {
            if (mob.getTargetToKill() == entity && mob.getCanFollow()) {
               return;
            }
         }

         byte phase = SRPSaveData.get(entity.field_70170_p).getEvolutionPhase(entity.field_70170_p.field_73011_w.getDimension());
         EntityParasiticScent nut = new EntityParasiticScent(entity.field_70170_p, 1, entity);
         nut.func_82149_j(entity);
         nut.setScentLife(SRPConfigSystems.scentLifeObserver * 20);
         nut.increaseDanger(ParasiteEventEntity.getScentBonus(phase), true);
         nut.setScentReaction(ParasiteEventEntity.getScentReactionBonus(phase), false);
         nut.setCanFollow(true);
         entity.field_70170_p.func_72838_d(nut);
      }

   }

   private void effectCORRO(EntityLivingBase entity, int amplifier) {
      ArrayList<ItemStack> off = new ArrayList();
      Iterable<ItemStack> gear = entity.func_184193_aE();
      if (gear != null && !gear.equals(Collections.emptyList())) {
         for(ItemStack part : gear) {
            if (!part.func_190926_b() && part.func_77984_f()) {
               off.add(part);
            }
         }

         if (!off.isEmpty()) {
            for(ItemStack part : off) {
               if ((double)part.func_77958_k() * SRPConfigSystems.corrNot <= (double)(part.func_77958_k() - part.func_77952_i())) {
                  part.func_77972_a(SRPConfigSystems.corroValue, entity);
               }
            }
         }
      }

   }

   private void effectNeedler(EntityLivingBase entity, int amplifier) {
      if (amplifier >= SRPConfigSystems.needlerTerminal) {
         amplifier -= SRPConfigSystems.needlerTerminal;
         entity.func_184596_c(SRPPotions.DLER_E);
         String mobname = null;

         try {
            mobname = EntityList.func_191301_a(entity).toString();
         } catch (Exception e) {
            SRPMain.logger.log(Level.ERROR, "Problem with needler and an entity", e);
            return;
         }

         if (ParasiteEventEntity.checkName(mobname, SRPConfigSystems.needlerImmuneList, SRPConfigSystems.needlerImmuneListWhite)) {
            return;
         }

         entity.func_70690_d(new PotionEffect(SRPPotions.DLER_E, 400, amplifier, false, false));
         float f1 = entity.func_110143_aJ();
         if (f1 <= 0.0F) {
            return;
         }

         float damagee = entity.func_110138_aP() * SRPConfigSystems.needlerDamage;
         if (entity instanceof EntityPlayer) {
            damagee = Math.max(damagee, SRPConfigSystems.needlerMaxDamPlayer);
         } else {
            damagee = Math.max(damagee, SRPConfigSystems.needlerMaxDamMonster);
         }

         entity.func_70606_j(f1 - damagee);
         entity.field_70170_p.func_72960_a(entity, (byte)2);
         entity.field_70170_p.func_72876_a(entity, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, 4.0F, false);
         if (entity.func_110143_aJ() <= 0.0F) {
            ItemStack itemstack = null;

            for(EnumHand enumhand : EnumHand.values()) {
               ItemStack itemstack1 = entity.func_184586_b(enumhand);
               if (itemstack1.func_77973_b() == Items.field_190929_cY) {
                  itemstack = itemstack1.func_77946_l();
                  itemstack1.func_190918_g(1);
                  break;
               }
            }

            if (itemstack != null) {
               if (entity instanceof EntityPlayerMP) {
                  EntityPlayerMP entityplayermp = (EntityPlayerMP)entity;
                  entityplayermp.func_71029_a(StatList.func_188057_b(Items.field_190929_cY));
                  CriteriaTriggers.field_193130_A.func_193187_a(entityplayermp, itemstack);
               }

               entity.func_70606_j(1.0F);
               entity.func_70674_bp();
               entity.func_70690_d(new PotionEffect(MobEffects.field_76428_l, 900, 1));
               entity.func_70690_d(new PotionEffect(MobEffects.field_76444_x, 100, 1));
               entity.field_70170_p.func_72960_a(entity, (byte)35);
            } else {
               entity.func_70645_a(DamageSource.field_76376_m);
            }
         }
      }

   }

   private void effectFoster(EntityLivingBase entity, int amplifier) {
      if (entity instanceof EntityPMalleable) {
         ((EntityPMalleable)entity).increaseAllResistances();
      }

   }

   @SideOnly(Side.CLIENT)
   public void renderInventoryEffect(int x, int y, PotionEffect effect, Minecraft mc) {
      if (mc.field_71462_r != null) {
         mc.func_110434_K().func_110577_a(this.icon);
         Gui.func_146110_a(x + 6, y + 7, 0.0F, 0.0F, 18, 18, 18.0F, 18.0F);
      }

   }

   public void renderHUDEffect(int x, int y, PotionEffect effect, Minecraft mc, float alpha) {
      mc.func_110434_K().func_110577_a(this.icon);
      Gui.func_146110_a(x + 3, y + 3, 0.0F, 0.0F, 18, 18, 18.0F, 18.0F);
   }
}
