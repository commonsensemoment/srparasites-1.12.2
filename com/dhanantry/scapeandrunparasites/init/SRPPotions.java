package com.dhanantry.scapeandrunparasites.init;

import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityPStationary;
import com.dhanantry.scapeandrunparasites.potion.SRPEffectBase;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfig;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigSystems;
import java.util.UUID;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.PotionType;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry;

public class SRPPotions {
   public static final Potion COTH_E = new SRPEffectBase("coth", true, 894258, 0, 0);
   public static final Potion FEAR_E = new SRPEffectBase("fear", true, 894257, 0, 0);
   public static final Potion RES_E = new SRPEffectBase("antimall", true, 894257, 0, 0);
   public static final Potion BLEED_E = new SRPEffectBase("bleed", true, 894257, 0, 0);
   public static final Potion CORRO_E = new SRPEffectBase("corrosive", true, 894257, 0, 0);
   public static final Potion VIRA_E = new SRPEffectBase("viral", true, 894257, 0, 0);
   public static final Potion RAGE_E;
   public static final Potion EPEL_E;
   public static final Potion SENS_E;
   public static final Potion PREY_E;
   public static final Potion DEBAR_E;
   public static final Potion DLER_E;
   public static final Potion FOSTER_E;
   public static final Potion LINK_E;
   public static final Potion PIVOT_E;
   public static final PotionType COTH_P;
   public static final PotionType FEAR_P;
   public static final PotionType RES_P;
   public static final PotionType CORRO_P;
   public static final PotionType VIRA_P;
   public static final PotionType RAGE_P;
   public static final PotionType EPEL_P;
   public static final PotionType SENS_P;
   public static final PotionType DEBAR_P;
   public static final PotionType FOSTER_P;
   public static final PotionType LINK_P;
   public static final PotionType PIVOT_P;

   public static void applyStackPotion(Potion effect, EntityLivingBase in, int duration, int amp) {
      if (amp >= 0) {
         if (amp + 1 >= 256) {
            return;
         }
      } else if (amp - 1 <= -256) {
         return;
      }

      PotionEffect flag = in.func_70660_b(effect);
      if (flag == null) {
         in.func_70690_d(new PotionEffect(effect, duration, amp, false, false));
      } else {
         String name = effect.getRegistryName().toString();
         int lockAmp = 0;
         String[] here = new String[2];
         int i = 0;

         while(true) {
            if (i < SRPConfig.stackablePotionsLimit.length) {
               here = SRPConfig.stackablePotionsLimit[i].split(";");
               if (!here[0].equals(name)) {
                  ++i;
                  continue;
               }

               lockAmp = Integer.parseInt(here[1]);
               System.out.println("p " + name + " a " + lockAmp + " f " + flag.func_76458_c());
               if (amp > lockAmp || flag.func_76458_c() + 1 > lockAmp) {
                  in.func_70690_d(new PotionEffect(effect, duration, lockAmp, false, false));
                  return;
               }
            }

            if (flag.func_76458_c() < amp) {
               in.func_70690_d(new PotionEffect(effect, duration, amp, false, false));
               return;
            }

            i = flag.func_76458_c();
            if (i < 0) {
               --i;
            } else {
               ++i;
            }

            int newDur = flag.func_76459_b();
            if (newDur + 40 <= duration) {
               newDur = duration;
            } else {
               newDur += 10;
            }

            in.func_70690_d(new PotionEffect(effect, newDur, i, false, false));
            break;
         }
      }

   }

   public static boolean applySense(EntityLivingBase in, int duration, double rangeToCover, int withLimit) {
      if (in instanceof EntityPStationary) {
         return false;
      } else if (rangeToCover >= (double)(withLimit * withLimit)) {
         return false;
      } else {
         double rangeB = in.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111125_b();
         if (rangeB * rangeB > rangeToCover) {
            return true;
         } else {
            int amp = 0;
            double bonus = rangeB * 0.1;
            int count = 0;
            boolean flag = true;

            while(flag) {
               if ((rangeB + bonus) * (rangeB + bonus) >= rangeToCover) {
                  in.func_70690_d(new PotionEffect(SENS_E, duration, amp, false, false));
                  flag = false;
                  return true;
               }

               ++amp;
               bonus = rangeB * 0.1 * (double)amp;
               ++count;
               if (count > 10) {
                  flag = false;
                  return false;
               }
            }

            return false;
         }
      }
   }

   static {
      RAGE_E = (new SRPEffectBase("rage", true, 894257, 0, 0)).func_111184_a(SharedMonsterAttributes.field_111263_d, UUID.randomUUID().toString(), SRPConfigSystems.rageSpeed, 2).func_111184_a(SharedMonsterAttributes.field_111264_e, UUID.randomUUID().toString(), SRPConfigSystems.rageDamage, 2);
      EPEL_E = new SRPEffectBase("repel", true, 894257, 0, 0);
      SENS_E = (new SRPEffectBase("senses", true, 894257, 0, 0)).func_111184_a(SharedMonsterAttributes.field_111265_b, UUID.randomUUID().toString(), 0.1, 2);
      PREY_E = new SRPEffectBase("prey", true, 894257, 0, 0);
      DEBAR_E = new SRPEffectBase("debar", true, 894258, 0, 0);
      DLER_E = new SRPEffectBase("needler", true, 894258, 0, 0);
      FOSTER_E = new SRPEffectBase("foster", true, 894258, 0, 0);
      LINK_E = new SRPEffectBase("link", true, 894258, 0, 0);
      PIVOT_E = new SRPEffectBase("pivot", true, 894258, 0, 0);
      COTH_P = (PotionType)(new PotionType("srparasites:coth", new PotionEffect[]{new PotionEffect(COTH_E, 2400)})).setRegistryName("srparasites:coth");
      FEAR_P = (PotionType)(new PotionType("srparasites:fear", new PotionEffect[]{new PotionEffect(FEAR_E, 2400)})).setRegistryName("srparasites:fear");
      RES_P = (PotionType)(new PotionType("srparasites:antimall", new PotionEffect[]{new PotionEffect(RES_E, 2400)})).setRegistryName("srparasites:res");
      CORRO_P = (PotionType)(new PotionType("srparasites:corrosive", new PotionEffect[]{new PotionEffect(CORRO_E, 2400)})).setRegistryName("srparasites:corro");
      VIRA_P = (PotionType)(new PotionType("srparasites:viral", new PotionEffect[]{new PotionEffect(VIRA_E, 2400)})).setRegistryName("srparasites:vira");
      RAGE_P = (PotionType)(new PotionType("srparasites:rage", new PotionEffect[]{new PotionEffect(RAGE_E, 2400)})).setRegistryName("srparasites:rage");
      EPEL_P = (PotionType)(new PotionType("srparasites:repel", new PotionEffect[]{new PotionEffect(EPEL_E, 2400)})).setRegistryName("srparasites:repel");
      SENS_P = (PotionType)(new PotionType("srparasites:senses", new PotionEffect[]{new PotionEffect(SENS_E, 2400)})).setRegistryName("srparasites:senses");
      DEBAR_P = (PotionType)(new PotionType("srparasites:debar", new PotionEffect[]{new PotionEffect(DEBAR_E, 2400)})).setRegistryName("srparasites:debar");
      FOSTER_P = (PotionType)(new PotionType("srparasites:foster", new PotionEffect[]{new PotionEffect(FOSTER_E, 2400)})).setRegistryName("srparasites:foster");
      LINK_P = (PotionType)(new PotionType("srparasites:link", new PotionEffect[]{new PotionEffect(LINK_E, 2400)})).setRegistryName("srparasites:link");
      PIVOT_P = (PotionType)(new PotionType("srparasites:pivot", new PotionEffect[]{new PotionEffect(PIVOT_E, 2400)})).setRegistryName("srparasites:pivot");
   }

   @EventBusSubscriber(
      modid = "srparasites"
   )
   public static class RegistrationHandler {
      @SubscribeEvent
      public static void onEventE(RegistryEvent.Register<Potion> event) {
         IForgeRegistry<Potion> registry = event.getRegistry();
         registry.register(SRPPotions.COTH_E);
         registry.register(SRPPotions.FEAR_E);
         registry.register(SRPPotions.RES_E);
         registry.register(SRPPotions.BLEED_E);
         registry.register(SRPPotions.CORRO_E);
         registry.register(SRPPotions.VIRA_E);
         registry.register(SRPPotions.RAGE_E);
         registry.register(SRPPotions.EPEL_E);
         registry.register(SRPPotions.SENS_E);
         registry.register(SRPPotions.PREY_E);
         registry.register(SRPPotions.DEBAR_E);
         registry.register(SRPPotions.DLER_E);
         registry.register(SRPPotions.FOSTER_E);
         registry.register(SRPPotions.LINK_E);
         registry.register(SRPPotions.PIVOT_E);
      }

      @SubscribeEvent
      public static void onEventP(RegistryEvent.Register<PotionType> event) {
         IForgeRegistry<PotionType> registry = event.getRegistry();
         registry.register(SRPPotions.COTH_P);
         registry.register(SRPPotions.FEAR_P);
         registry.register(SRPPotions.RES_P);
         registry.register(SRPPotions.CORRO_P);
         registry.register(SRPPotions.VIRA_P);
         registry.register(SRPPotions.RAGE_P);
         registry.register(SRPPotions.EPEL_P);
         registry.register(SRPPotions.SENS_P);
         registry.register(SRPPotions.DEBAR_P);
         registry.register(SRPPotions.FOSTER_P);
         registry.register(SRPPotions.LINK_P);
         registry.register(SRPPotions.PIVOT_P);
      }
   }
}
