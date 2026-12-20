package com.dhanantry.scapeandrunparasites.entity.ai.misc;

import com.dhanantry.scapeandrunparasites.SRPMain;
import com.dhanantry.scapeandrunparasites.block.BlockGore;
import com.dhanantry.scapeandrunparasites.client.particle.SRPEnumParticle;
import com.dhanantry.scapeandrunparasites.entity.EntityRemain;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAIInfectedSearch;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAINearestAttackableTargetStatus;
import com.dhanantry.scapeandrunparasites.entity.projectile.EntityGore;
import com.dhanantry.scapeandrunparasites.init.SRPBlocks;
import com.dhanantry.scapeandrunparasites.init.SRPItems;
import com.dhanantry.scapeandrunparasites.init.SRPPotions;
import com.dhanantry.scapeandrunparasites.network.SRPPacketParticle;
import com.dhanantry.scapeandrunparasites.util.ParasiteEventEntity;
import com.dhanantry.scapeandrunparasites.util.SRPAttributes;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfig;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigSystems;
import com.google.common.base.Predicate;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.passive.EntityWaterMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.MobEffects;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public abstract class EntityPInfected extends EntityParasiteBase implements EntityCanSpawn {
   private String host;
   private int check;
   private int timer;
   private int tiick;
   protected boolean thisMelting;

   public EntityPInfected(World worldIn) {
      super(worldIn);
      this.field_70715_bh.func_75776_a(4, new EntityAINearestAttackableTargetStatus(this, EntityPlayer.class, 0, true, false, (Predicate)null, SRPConfig.infectedSneakPen, SRPConfig.infectedInviPen));
      if (SRPConfig.mobattacking) {
         this.field_70715_bh.func_75776_a(4, new EntityAINearestAttackableTargetStatus(this, EntityLiving.class, 0, true, false, new Predicate<EntityLiving>() {
            public boolean apply(@Nullable EntityLiving entity) {
               return !(entity instanceof EntityWaterMob) && !(entity instanceof EntityAnimal) && !(entity instanceof EntityVillager) && !ParasiteEventEntity.checkEntity(entity, SRPConfig.mobattackingBlackList, SRPConfig.mobattackingBlackListWhite);
            }
         }, SRPConfig.infectedSneakPen, SRPConfig.infectedInviPen));
      }

      this.field_70728_aV = SRPAttributes.XP_INFECTED;
      this.damageCap = SRPConfig.infectedCap;
      this.canD = SRPConfig.infecteddespawn;
      this.MiniDamage = SRPConfig.infectedMinDamage;
      this.oneMindDeathValue = SRPConfig.infectedOneMindDeathV;
      this.foodSteal = 0.1F;
      this.tiick = 0;
      this.check = 0;
      this.timer = 0;
      this.host = "";
      this.valueEvDeath = SRPConfig.infectedLoosingEPValue;
      this.thisMelting = false;
   }

   public int getIDSpawn() {
      return this.getParasiteIDRegister();
   }

   public void func_70636_d() {
      super.func_70636_d();
      ++this.tiick;
      if (this.tiick >= 20 && !this.field_70170_p.field_72995_K) {
         this.tiick = 0;
         if (ParasiteEventEntity.canSpawnNext) {
            if (this.killcount > SRPConfig.primitiveKills) {
               this.field_70714_bg.func_75776_a(3, new EntityAIInfectedSearch(this, 1.1, this.thisMelting));
               this.killcount = (double)0.0F;
            }

            if (this.killcount > SRPConfig.feralKills) {
               EntityPFeral out = this.getFeral();
               if (out != null) {
                  ParasiteEventEntity.spawnNext(this, out, true, false);
                  return;
               }
            }
         }

         if (this.host.length() != 0) {
            if (this.check == 0) {
               EntityLivingBase entityout = (EntityLivingBase)EntityList.func_188429_b(new ResourceLocation(this.host), this.field_70170_p);
               if (entityout != null && !(entityout instanceof EntityMob) && SRPConfig.infectedAssimilation) {
                  this.check = 2;
                  this.field_70170_p.func_72960_a(this, (byte)14);
               } else {
                  this.check = 1;
                  this.field_70170_p.func_72960_a(this, (byte)15);
               }
            }

            ++this.timer;
            if (this.check >= 2 && this.timer > 20) {
               if (SRPConfigSystems.useEvolution) {
                  if (this.phaseCreated < SRPConfigSystems.evolutionAssimilatedDehiding) {
                     this.transform();
                  }
               } else {
                  this.transform();
               }
            }
         }

         this.InfectNearby(this, SRPConfigSystems.cothAura);
      }

      if (this.check >= 3 && this.field_70170_p.field_72995_K) {
         this.spawnParticles(SRPEnumParticle.GSPLASH, 0, 0, 0);
      }

   }

   public void func_70624_b(EntityLivingBase entitylivingbaseIn) {
      super.func_70624_b(entitylivingbaseIn);
      this.check = 0;
      this.field_70170_p.func_72960_a(this, (byte)17);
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

   private void transform() {
      if (this.func_70638_az() == null && !this.func_70644_a(SRPPotions.EPEL_E)) {
         AxisAlignedBB axisalignedbb = (new AxisAlignedBB(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70165_t + (double)1.0F, this.field_70163_u + (double)1.0F, this.field_70161_v + (double)1.0F)).func_72314_b((double)10.0F, (double)3.0F, (double)10.0F);
         List<EntityLivingBase> moblist = this.field_70170_p.func_72872_a(EntityLivingBase.class, axisalignedbb);
         boolean flag = true;

         for(EntityLivingBase mob : moblist) {
            if (mob != this && !(mob instanceof EntityParasiteBase)) {
               if (mob instanceof EntityPlayer) {
                  EntityPlayer player = (EntityPlayer)mob;
                  if (player.func_184812_l_()) {
                     continue;
                  }
               }

               NBTTagCompound tags = mob.getEntityData();
               if (!tags.func_74764_b("srpcothimmunity") || tags.func_74762_e("srpcothimmunity") == 0) {
                  flag = false;
                  this.check = 2;
                  this.timer = 0;
                  this.field_70170_p.func_72960_a(this, (byte)14);
                  break;
               }
            }
         }

         if (flag) {
            ++this.check;
            this.field_70170_p.func_72960_a(this, (byte)16);
            this.func_70690_d(new PotionEffect(MobEffects.field_76421_d, 60, 3, false, false));
            SRPMain.network.sendToAll(new SRPPacketParticle(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70130_N, this.field_70131_O, (byte)1));
            if (this.timer < 25) {
               return;
            }

            EntityLivingBase entityout = (EntityLivingBase)EntityList.func_188429_b(new ResourceLocation(this.host), this.field_70170_p);
            entityout.func_82149_j(this);
            this.particleStatus((byte)7);
            this.field_70170_p.func_72900_e(this);
            if (this.func_145818_k_()) {
               entityout.func_96094_a(this.func_95999_t());
               entityout.func_174805_g(this.func_174833_aM());
            }

            entityout.func_70690_d(new PotionEffect(SRPPotions.COTH_E, 3600, 2, false, false));
            this.field_70170_p.func_72838_d(entityout);
            this.field_70170_p.func_180498_a((EntityPlayer)null, 1026, new BlockPos(entityout), 0);
         }

      } else {
         this.timer = -200;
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
      this.timer = -200;
      return super.func_70097_a(source, amount);
   }

   public void func_70074_a(EntityLivingBase entityLivingIn) {
      super.func_70074_a(entityLivingIn);
      this.particleStatus((byte)5);
      if (!this.field_70170_p.field_72995_K && this.killcount > SRPConfig.primitiveKills) {
         this.field_70714_bg.func_75776_a(3, new EntityAIInfectedSearch(this, 1.1, this.thisMelting));
         this.killcount = (double)0.0F;
      }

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
               } else {
                  mob.func_70690_d(new PotionEffect(SRPPotions.COTH_E, 4800, 0, false, false));
               }
            }
         }

      }
   }

   public void setHost(String mobname) {
      this.host = mobname;
   }

   public String getHost() {
      return this.host;
   }

   protected boolean func_184645_a(EntityPlayer player, EnumHand hand) {
      Item wea = player.func_184582_a(EntityEquipmentSlot.MAINHAND).func_77973_b();
      if (wea == SRPItems.itemAssimilate && this.host.length() != 0 && hand == EnumHand.MAIN_HAND) {
         this.field_70170_p.func_72960_a(this, (byte)16);
         this.func_70690_d(new PotionEffect(MobEffects.field_76421_d, 60, 3, false, false));
         SRPMain.network.sendToAll(new SRPPacketParticle(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70130_N, this.field_70131_O, (byte)1));
         EntityLivingBase entityout = (EntityLivingBase)EntityList.func_188429_b(new ResourceLocation(this.host), this.field_70170_p);
         entityout.func_82149_j(this);
         this.particleStatus((byte)7);
         this.field_70170_p.func_72900_e(this);
         if (this.func_145818_k_()) {
            entityout.func_96094_a(this.func_95999_t());
            entityout.func_174805_g(this.func_174833_aM());
         }

         entityout.func_70690_d(new PotionEffect(SRPPotions.COTH_E, 3600, 2, false, false));
         this.field_70170_p.func_72838_d(entityout);
         this.field_70170_p.func_180498_a((EntityPlayer)null, 1026, new BlockPos(entityout), 0);
         return true;
      } else {
         return super.func_184645_a(player, hand);
      }
   }

   public EntityPFeral getFeral() {
      return null;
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
         nnn.setGoal(20 * SRPConfig.infectedRemainValue);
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
      compound.func_74778_a("parasitehost", this.host);
   }

   public void func_70037_a(NBTTagCompound compound) {
      super.func_70037_a(compound);
      if (compound.func_150297_b("parasitehost", 8)) {
         this.setHost(compound.func_74779_i("parasitehost").toString());
      }

   }

   @SideOnly(Side.CLIENT)
   public void func_70103_a(byte id) {
      if (id == 14) {
         this.check = 2;
      } else if (id == 15) {
         this.check = 1;
      } else if (id == 16) {
         ++this.check;
      } else if (id == 17) {
         this.check = 0;
      } else {
         super.func_70103_a(id);
      }

   }
}
