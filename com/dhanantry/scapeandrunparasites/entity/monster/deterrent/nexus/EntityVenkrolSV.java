package com.dhanantry.scapeandrunparasites.entity.monster.deterrent.nexus;

import com.dhanantry.scapeandrunparasites.entity.EntityBodyModel;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityPBeckon;
import com.dhanantry.scapeandrunparasites.util.SRPAttributes;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfig;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.world.BossInfoServer;
import net.minecraft.world.World;
import net.minecraft.world.BossInfo.Color;
import net.minecraft.world.BossInfo.Overlay;

public class EntityVenkrolSV extends EntityPBeckon {
   private EntityBodyModel head;
   private EntityBodyModel base;
   private int ticksss;
   private final BossInfoServer bossInfo;

   public EntityVenkrolSV(World worldIn) {
      super(worldIn);
      this.bossInfo = (BossInfoServer)(new BossInfoServer(this.func_145748_c_(), Color.RED, Overlay.PROGRESS)).func_186741_a(false);
      this.func_70105_a(1.0F, 10.8F);
      this.field_70158_ak = true;
      this.field_70728_aV = SRPAttributes.XP_ADAPTED * 4;
      this.buried = 0.1;
      this.setParasiteStatus(3);
      this.damageCap = SRPConfig.nexussivCap;
      this.pointCap = SRPConfig.nexussivPointCap;
      this.pointReduction = SRPConfig.nexussivPointRed;
      this.chanceLearn = SRPConfig.nexussivChanceLe;
      this.chanceLearnFire = SRPConfig.nexussivChanceLeFire;
      this.DamageTypeCap = SRPConfig.nexussivPointDamCap;
      this.head = new EntityBodyModel(this, 2.2F, 3.7F, 1.0F, 0.0F, 13.3F, -1, 1, false, 0.2F);
      this.head.setSkin(3);
      this.base = new EntityBodyModel(this, 3.2F, 1.2F, 1.0F, 0.0F, 0.0F, -1, 2, false, 0.2F);
      this.base.setSkin(2);
      this.valueEvDeath = SRPConfig.nexussivLoosingEPValue;
   }

   public int getParasiteIDRegister() {
      return 42;
   }

   protected void func_184651_r() {
      this.field_70715_bh.func_75776_a(1, new EntityAIHurtByTarget(this, true, new Class[0]));
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(SRPAttributes.VENKROLSII_HEALTH);
      this.func_110148_a(SharedMonsterAttributes.field_188791_g).func_111128_a(SRPAttributes.VENKROLSII_ARMOR);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(SRPAttributes.VENKROLSII_ATTACK_DAMAGE);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a((double)24.0F);
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.head.func_70071_h_();
      this.base.func_70071_h_();
   }

   public float func_70047_e() {
      return 8.5F;
   }

   public void func_70106_y() {
      if (this.head != null) {
         this.field_70170_p.func_72973_f(this.head);
      }

      if (this.base != null) {
         this.field_70170_p.func_72973_f(this.base);
      }

      super.func_70106_y();
   }

   public float getBombDamage() {
      return (float)SRPAttributes.VENKROLSIV_ATTACK_DAMAGE;
   }
}
