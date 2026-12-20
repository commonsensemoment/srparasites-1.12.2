package com.dhanantry.scapeandrunparasites.entity.ai.misc;

import com.dhanantry.scapeandrunparasites.block.BlockGore;
import com.dhanantry.scapeandrunparasites.client.particle.SRPEnumParticle;
import com.dhanantry.scapeandrunparasites.entity.EntityRemain;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAIEvade;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAINearestAttackableTargetStatus;
import com.dhanantry.scapeandrunparasites.entity.projectile.EntityGore;
import com.dhanantry.scapeandrunparasites.init.SRPBlocks;
import com.dhanantry.scapeandrunparasites.init.SRPPotions;
import com.dhanantry.scapeandrunparasites.util.ParasiteEventEntity;
import com.dhanantry.scapeandrunparasites.util.SRPAttributes;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfig;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigSystems;
import com.google.common.base.Predicate;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityWaterMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public abstract class EntityPFeral extends EntityParasiteBase implements EntityCanSpawn {
   public EntityPFeral(World worldIn) {
      super(worldIn);
      this.field_70715_bh.func_75776_a(4, new EntityAINearestAttackableTargetStatus(this, EntityPlayer.class, 0, true, false, (Predicate)null, SRPConfig.feralSneakPen, SRPConfig.feralInviPen));
      if (SRPConfig.mobattacking) {
         this.field_70715_bh.func_75776_a(4, new EntityAINearestAttackableTargetStatus(this, EntityLiving.class, 0, true, false, new Predicate<EntityLiving>() {
            public boolean apply(@Nullable EntityLiving entity) {
               return !(entity instanceof EntityWaterMob) && !(entity instanceof EntityAnimal) && !ParasiteEventEntity.checkEntity(entity, SRPConfig.mobattackingBlackList, SRPConfig.mobattackingBlackListWhite);
            }
         }, SRPConfig.feralSneakPen, SRPConfig.feralInviPen));
      }

      this.field_70714_bg.func_75776_a(2, new EntityAIEvade(this, 30, 5, 3));
      this.field_70714_bg.func_85156_a(this.folow);
      this.field_70728_aV = SRPAttributes.XP_FERAL;
      this.damageCap = SRPConfig.feralCap;
      this.canD = SRPConfig.feraldespawn;
      this.MiniDamage = SRPConfig.feralMinDamage;
      this.oneMindDeathValue = SRPConfig.feralOneMindDeathV;
      this.foodSteal = 0.1F;
      this.valueEvDeath = SRPConfig.feralLoosingEPValue;
   }

   public void func_70636_d() {
      super.func_70636_d();
      if (this.field_70170_p.field_72995_K && this.field_70146_Z.nextInt(25) == 0) {
         for(int i = 0; i <= 1; ++i) {
            this.spawnParticlesGoreBox(SRPEnumParticle.GSPLASH, 0, -1, -1, 0.1, (double)0.0F);
         }
      }

   }

   protected void fearPlayer(EntityLivingBase player) {
      try {
         if (player == null) {
            return;
         }

         if (!this.func_70685_l(player)) {
            return;
         }

         if (!player.func_70644_a(SRPPotions.FEAR_E)) {
            player.func_70690_d(new PotionEffect(SRPPotions.FEAR_E, 300, 0, false, false));
         } else if (player.func_70660_b(SRPPotions.FEAR_E).func_76458_c() < 0) {
            player.func_70690_d(new PotionEffect(SRPPotions.FEAR_E, 300, 0, false, false));
         }
      } catch (Exception var3) {
      }

   }

   public boolean func_70652_k(Entity entityIn) {
      boolean flag = super.func_70652_k(entityIn);
      if (flag && entityIn instanceof EntityLivingBase && this.field_70146_Z.nextDouble() < (double)SRPConfigSystems.cothInfected) {
         EntityLivingBase target = (EntityLivingBase)entityIn;
         if (!target.func_70644_a(SRPPotions.COTH_E)) {
            if (target.func_70644_a(SRPPotions.EPEL_E)) {
               if (this.field_70146_Z.nextDouble() >= SRPConfigSystems.epelChanceCOTH) {
                  target.func_70690_d(new PotionEffect(SRPPotions.COTH_E, 3600, 0, false, false));
               }
            } else {
               target.func_70690_d(new PotionEffect(SRPPotions.COTH_E, 3600, 0, false, false));
            }
         }
      }

      return flag;
   }

   public boolean func_70097_a(DamageSource source, float amount) {
      return super.func_70097_a(source, amount);
   }

   public void func_70074_a(EntityLivingBase entityLivingIn) {
      super.func_70074_a(entityLivingIn);
   }

   protected void spawnGore() {
      int range = 2;
      double i1 = (double)MathHelper.func_76128_c(this.field_70163_u + 0.1);
      double l1 = this.field_70165_t;
      double i2 = this.field_70161_v;

      for(int k2 = -1 * range; k2 <= 1 * range && SRPConfig.paraGore; ++k2) {
         for(int l2 = -1 * range; l2 <= 1 * range; ++l2) {
            double i3 = l1 + (double)k2;
            double l = i2 + (double)l2;
            BlockPos blockpos = new BlockPos(i3, i1, l);
            Block block = this.field_70170_p.func_180495_p(blockpos).func_177230_c();
            Block blockDown = this.field_70170_p.func_180495_p(blockpos.func_177977_b()).func_177230_c();
            if (block == Blocks.field_150350_a && blockDown != Blocks.field_150350_a && this.field_70170_p.func_180495_p(blockpos.func_177977_b()).func_185913_b() && blockDown != SRPBlocks.InfestedStain && this.field_70170_p.field_73012_v.nextInt(6) == 0) {
               this.field_70170_p.func_175656_a(blockpos, SRPBlocks.Gore.func_176223_P().func_177226_a(BlockGore.VARIANT, BlockGore.EnumType.SIM_FLAT));
            }
         }
      }

      if (this.field_70170_p.func_180495_p(this.func_180425_c().func_177977_b()).func_185913_b() && (this.field_70170_p.func_180495_p(this.func_180425_c()).func_177230_c() instanceof BlockBush || this.field_70170_p.func_180495_p(this.func_180425_c()).func_177230_c() == Blocks.field_150350_a)) {
         this.field_70170_p.func_175656_a(this.func_180425_c(), SRPBlocks.Gore.func_176223_P().func_177226_a(BlockGore.VARIANT, BlockGore.EnumType.SIM_BIG));
         EntityRemain nnn = new EntityRemain(this.field_70170_p);
         nnn.func_70012_b((double)this.func_180425_c().func_177958_n() + (double)0.5F, (double)this.func_180425_c().func_177956_o(), (double)this.func_180425_c().func_177952_p() + (double)0.5F, 0.0F, 0.0F);
         nnn.setParasite(EntityList.func_191301_a(this).toString());
         nnn.setSkin((byte)this.getSkin());
         nnn.setGoal(20 * SRPConfig.feralRemainValue);
         this.field_70170_p.func_72838_d(nnn);
      }

      for(int i = 0; i < 3 && SRPConfig.paraGore; ++i) {
         double d0 = (double)((float)this.field_70165_t + this.field_70170_p.field_73012_v.nextFloat());
         double d1 = (double)((float)this.field_70163_u + this.field_70170_p.field_73012_v.nextFloat());
         double d2 = (double)((float)this.field_70161_v + this.field_70170_p.field_73012_v.nextFloat());
         double d3 = d0 - this.field_70165_t;
         double d4 = d1 - this.field_70163_u;
         double d5 = d2 - this.field_70161_v;
         double d6 = (double)MathHelper.func_76133_a(d3 * d3 + d4 * d4 + d5 * d5);
         d3 /= d6;
         d4 /= d6;
         d5 /= d6;
         double d7 = (double)0.5F / (d6 / (double)4.0F + 0.1);
         d7 *= (double)(this.field_70170_p.field_73012_v.nextFloat() * this.field_70170_p.field_73012_v.nextFloat() + 0.3F);
         d3 *= d7;
         d4 = d4 * d7 * (double)2.0F;
         d5 *= d7;
         EntityGore bomb = new EntityGore(this.field_70170_p);
         bomb.setType((byte)1);
         bomb.func_82149_j(this);
         bomb.setMotion(d3, d4, d5, 0.1, (double)0.5F);
         this.field_70170_p.func_72838_d(bomb);
      }

   }

   @SideOnly(Side.CLIENT)
   public void spawnEffectsGore() {
      for(int i = 0; i <= 100; ++i) {
         if (i % 5 == 0) {
            this.spawnParticlesGore(SRPEnumParticle.GSPLASH, 0, -1, -1);
         }
      }

      for(int i = 0; i <= 20; ++i) {
         if (i % 5 == 0) {
            this.spawnParticles(SRPEnumParticle.GCLOUD, 127, 0, 0);
         }

         if (i % 5 == 0) {
            this.spawnParticles(SRPEnumParticle.GSPLASH, 0, -1, -1);
         }
      }

   }

   public void func_70014_b(NBTTagCompound compound) {
      super.func_70014_b(compound);
   }

   public void func_70037_a(NBTTagCompound compound) {
      super.func_70037_a(compound);
   }
}
