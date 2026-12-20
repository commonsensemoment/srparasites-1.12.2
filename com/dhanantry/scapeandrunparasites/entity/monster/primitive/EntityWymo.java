package com.dhanantry.scapeandrunparasites.entity.monster.primitive;

import com.dhanantry.scapeandrunparasites.entity.ai.EntityAIAttackMeleeStatusAOE;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityCutomAttack;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityPPrimitive;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityParasiteBase;
import com.dhanantry.scapeandrunparasites.init.SRPSounds;
import com.dhanantry.scapeandrunparasites.util.ParasiteEventEntity;
import com.dhanantry.scapeandrunparasites.util.SRPAttributes;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfig;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.init.Blocks;
import net.minecraft.init.MobEffects;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.pathfinding.PathNodeType;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.datafix.DataFixer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class EntityWymo extends EntityPPrimitive implements EntityCutomAttack {
   private boolean open;
   private float buried;
   private int blockI;
   private int buriedC;
   private static final DataParameter<Boolean> UP;
   private float attackTimer;
   private boolean up;
   private int border;
   private boolean skillshockwave;

   public EntityWymo(World worldIn) {
      super(worldIn);
      this.func_70105_a(0.9F, 0.25F);
      this.field_70714_bg.func_85156_a(this.folow);
      this.func_184644_a(PathNodeType.WATER, -1.0F);
      this.canModRender = 0;
      this.buried = 4.6F;
      this.field_70138_W = 1.0F;
   }

   public int getParasiteIDRegister() {
      return 37;
   }

   protected void func_184651_r() {
      this.field_70715_bh.func_75776_a(1, new EntityAIHurtByTarget(this, true, new Class[0]));
      this.field_70714_bg.func_75776_a(3, new EntityAIAttackMeleeStatusAOE(this, 1.3, false, (double)0.0F, (double)3.5F, true));
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(UP, false);
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(SRPAttributes.WYMO_HEALTH);
      this.func_110148_a(SharedMonsterAttributes.field_188791_g).func_111128_a(SRPAttributes.WYMO_ARMOR);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.26);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a(SRPAttributes.WYMO_KD_RESISTANCE);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(SRPAttributes.WYMO_ATTACK_DAMAGE);
      this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(SRPConfig.primitiveFollow);
   }

   public void func_70636_d() {
      if (this.func_175446_cd()) {
         this.setParasiteStatus(3);
         this.setBurrowed(true);
         this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.0F);
         this.buriedC = 80;
         if (this.buriedC > 0) {
            --this.buriedC;
         }

         if (this.up) {
            this.attackTimer = (float)((double)this.attackTimer + 0.2);
            if (this.attackTimer > 1.0F) {
               this.up = false;
            }
         } else {
            this.attackTimer = (float)((double)this.attackTimer - 0.1);
         }

         this.checkBurrowed();
      } else {
         super.func_70636_d();
         if (this.buriedC > 0) {
            --this.buriedC;
         }

         if (this.up) {
            this.attackTimer = (float)((double)this.attackTimer + 0.2);
            if (this.attackTimer > 1.0F) {
               this.up = false;
            }
         } else {
            this.attackTimer = (float)((double)this.attackTimer - 0.1);
         }

         this.checkBurrowed();
         this.checkSpeed();
         this.teleportByGround();
         if (!this.getBurrowed() && (this.field_70165_t != this.field_70169_q || this.field_70161_v != this.field_70166_s)) {
            this.spawnGroundParticles();
         }

      }
   }

   private void checkBurrowed() {
      if (this.getBurrowed()) {
         if (this.field_70131_O < 3.0F) {
            this.func_70105_a(0.9F, this.field_70131_O + 0.13F);
         }

         if (this.buried >= 0.0F) {
            this.buried -= 0.18F;
            this.spawnGroundParticles();
            this.open = false;
         } else {
            this.open = true;
         }
      } else {
         if (this.field_70131_O > 0.25F) {
            this.func_70105_a(0.9F, this.field_70131_O - 0.15F);
         }

         if (this.buried < 4.6F) {
            this.buried += 0.18F;
            this.spawnGroundParticles();
            this.open = false;
         }
      }

   }

   private void checkSpeed() {
      if (!this.field_70170_p.field_72995_K) {
         if (this.func_70638_az() != null) {
            if (this.func_70068_e(this.func_70638_az()) <= (double)1.0F) {
               this.setParasiteStatus(3);
               this.setBurrowed(true);
               this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.0F);
               this.buriedC = 40;
            } else if (this.buriedC <= 0) {
               this.setParasiteStatus(0);
               this.setBurrowed(false);
               this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.26);
            }
         } else if (this.getBurrowed() && this.buriedC <= 0) {
            this.setParasiteStatus(0);
            this.setBurrowed(false);
            this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.26);
         }
      }

   }

   private void spawnGroundParticles() {
      IBlockState state = this.field_70170_p.func_180495_p(this.func_180425_c().func_177977_b());
      if (state.func_177230_c() != Blocks.field_150350_a) {
         int id = Block.func_176210_f(state);

         for(int i = 0; i < 15; ++i) {
            this.field_70170_p.func_175688_a(EnumParticleTypes.BLOCK_CRACK, this.field_70165_t + (double)(this.field_70146_Z.nextFloat() * this.field_70130_N * 3.0F) - (double)this.field_70130_N, this.field_70163_u, this.field_70161_v + (double)(this.field_70146_Z.nextFloat() * this.field_70130_N * 3.0F) - (double)this.field_70130_N, this.field_70146_Z.nextGaussian() * 0.02, this.field_70146_Z.nextGaussian() * 0.02, this.field_70146_Z.nextGaussian() * 0.02, new int[]{id});
         }
      }

   }

   private void teleportByGround() {
      if (this.srpTicks == 10) {
         if (!this.getBurrowed() && this.field_70146_Z.nextInt(3) == 0 && this.field_70131_O <= 0.25F) {
            EntityLivingBase target = this.func_70638_az();
            if (target != null && target.func_70068_e(this) > (double)49.0F && ParasiteEventEntity.teleportDigging(this, 10.0F, target.func_180425_c(), 4, 1)) {
               this.func_70690_d(new PotionEffect(MobEffects.field_76421_d, 10, 30, false, false));
            }
         }

      }
   }

   public void func_70024_g(double x, double y, double z) {
      if (this.getBurrowed()) {
         super.func_70024_g(x, y, z);
      }

   }

   public boolean func_70097_a(DamageSource source, float amount) {
      if (this.field_70170_p.field_72995_K) {
         return false;
      } else if (source == DamageSource.field_76368_d) {
         return false;
      } else if (source == DamageSource.field_76380_i) {
         return super.func_70097_a(source, amount);
      } else if (!this.getBurrowed() && this.field_70131_O < 1.0F) {
         if (source == DamageSource.field_76369_e) {
            return false;
         } else {
            return source.func_76346_g() == null ? super.func_70097_a(source, amount) : false;
         }
      } else {
         return super.func_70097_a(source, amount);
      }
   }

   public boolean func_70652_k(Entity entityIn) {
      if (this.getBurrowed() && !(this.field_70131_O < 1.0F)) {
         boolean flag = super.func_70652_k(entityIn);
         if (flag) {
            this.buriedC += 40;
         }

         return flag;
      } else if (entityIn == null) {
         return false;
      } else if (this.func_70068_e(entityIn) > (double)4.0F) {
         return false;
      } else {
         this.setParasiteStatus(3);
         this.setBurrowed(true);
         this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a((double)0.0F);
         this.buriedC = 40;
         return false;
      }
   }

   public boolean attackEntityAsMobAOE(Entity entityIn) {
      if (this.borderOrb != 0) {
         return false;
      } else {
         this.up = true;
         this.attackTimer = 0.0F;
         boolean flag = false;
         this.func_184185_a(SRPSounds.SWIPE, 2.0F, 1.0F);
         AxisAlignedBB axisalignedbb = (new AxisAlignedBB(entityIn.field_70165_t, entityIn.field_70163_u, entityIn.field_70161_v, entityIn.field_70165_t + (double)1.0F, entityIn.field_70163_u + (double)1.0F, entityIn.field_70161_v + (double)1.0F)).func_186662_g((double)1.5F);

         for(EntityLivingBase mob : this.field_70170_p.func_72872_a(EntityLivingBase.class, axisalignedbb)) {
            if (mob instanceof EntityParasiteBase) {
               if (this.func_70638_az() == mob) {
                  this.func_70624_b((EntityLivingBase)null);
                  return false;
               }
            } else if (mob != this && this.func_70685_l(mob) && this.func_70652_k(mob)) {
               flag = true;
            }
         }

         return flag;
      }
   }

   public boolean func_96092_aw() {
      return super.func_96092_aw();
   }

   public boolean func_70687_e(PotionEffect potioneffectIn) {
      return super.func_70687_e(potioneffectIn);
   }

   public void func_70074_a(EntityLivingBase entityLivingIn) {
      super.func_70074_a(entityLivingIn);
      this.particleStatus((byte)5);
   }

   public float func_70047_e() {
      return this.field_70131_O;
   }

   public boolean getBurrowed() {
      return (Boolean)this.field_70180_af.func_187225_a(UP);
   }

   public void setBurrowed(boolean in) {
      this.field_70180_af.func_187227_b(UP, in);
   }

   public static void registerFixesBano(DataFixer fixer) {
      EntityLiving.func_189752_a(fixer, EntityWymo.class);
   }

   protected SoundEvent func_184639_G() {
      return this.getParasiteStatus() != 0 ? SRPSounds.MOBSILENCE : SRPSounds.MOBSILENCE;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return this.field_70146_Z.nextBoolean() && this.getHitStatus() > 0 ? SRPSounds.MOBSILENCE : SRPSounds.MOBSILENCE;
   }

   protected SoundEvent func_184615_bR() {
      return SRPSounds.MOBSILENCE;
   }

   @SideOnly(Side.CLIENT)
   public float getBurrowTimer() {
      return this.buried;
   }

   @SideOnly(Side.CLIENT)
   public boolean getOpen() {
      return this.open;
   }

   @SideOnly(Side.CLIENT)
   public float getAttackTimer() {
      return this.attackTimer;
   }

   static {
      UP = EntityDataManager.func_187226_a(EntityWymo.class, DataSerializers.field_187198_h);
   }
}
