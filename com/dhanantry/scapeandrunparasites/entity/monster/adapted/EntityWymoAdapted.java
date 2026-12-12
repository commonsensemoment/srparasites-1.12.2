package com.dhanantry.scapeandrunparasites.entity.monster.adapted;

import com.dhanantry.scapeandrunparasites.client.particle.SRPEnumParticle;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAIAttackMeleeStatusAOE;
import com.dhanantry.scapeandrunparasites.entity.ai.EntityAIFollowBodies;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityCanHaveBodies;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityCutomAttack;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityPAdapted;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityParasiteBase;
import com.dhanantry.scapeandrunparasites.init.SRPSounds;
import com.dhanantry.scapeandrunparasites.util.SRPAttributes;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfig;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.pathfinding.PathNodeType;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class EntityWymoAdapted extends EntityPAdapted implements EntityCanHaveBodies, EntityCutomAttack {
   private UUID following;
   private boolean canF;
   private BlockPos digTarget;
   public float diggingModel;
   public final float heightTwo = 2.4F;
   private int bodiesT;
   private int bodiesTOut;
   private float attackTimer;
   private boolean up;
   private static final DataParameter<Byte> PART;
   private static final DataParameter<Boolean> TAIL;
   private static final DataParameter<Boolean> DIG;

   public EntityWymoAdapted(World worldIn) {
      super(worldIn);
      this.func_70105_a(1.321F, 1.2F);
      this.field_70158_ak = true;
      this.field_70138_W = 1.0F;
      this.canModRender = 1;
      this.borderOrb = -1;
      this.field_70714_bg.func_85156_a(this.folow);
      this.func_184644_a(PathNodeType.WATER, -1.0F);
      this.diggingModel = 0.0F;
      this.canF = true;
      this.bodiesT = 0;
   }

   public int getParasiteIDRegister() {
      return 57;
   }

   protected void func_70088_a() {
      super.func_70088_a();
      this.field_70180_af.func_187214_a(PART, (byte)0);
      this.field_70180_af.func_187214_a(TAIL, false);
      this.field_70180_af.func_187214_a(DIG, false);
   }

   protected void func_184651_r() {
      this.field_70714_bg.func_75776_a(1, new EntityAIFollowBodies(this, (double)1.9F, 0.32, 5, (double)10000.0F, 140));
      this.field_70715_bh.func_75776_a(2, new EntityAIHurtByTarget(this, true, new Class[0]));
      this.field_70714_bg.func_75776_a(0, new EntityAISwimming(this));
      this.field_70714_bg.func_75776_a(3, new EntityAIAttackMeleeStatusAOE(this, 1.3, false, (double)0.0F, (double)4.0F));
   }

   protected void func_110147_ax() {
      super.func_110147_ax();
      this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(SRPAttributes.WYMO_HEALTH + SRPAttributes.WYMO_A_HEALTH);
      this.func_110148_a(SharedMonsterAttributes.field_188791_g).func_111128_a(SRPAttributes.WYMO_ARMOR + SRPAttributes.WYMO_A_ARMOR);
      this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.32);
      this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a((double)1.0F);
      this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(SRPAttributes.WYMO_ATTACK_DAMAGE + SRPAttributes.WYMO_A_ATTACK_DAMAGE);
      this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(SRPConfig.adaptedFollow);
   }

   public void func_70636_d() {
      super.func_70636_d();
      this.handleDigging();
      if (this.up) {
         this.attackTimer = (float)((double)this.attackTimer + 0.3);
         if ((double)this.attackTimer > (double)1.5F) {
            this.up = false;
         }
      } else {
         this.attackTimer = (float)((double)this.attackTimer - 0.2);
      }

   }

   public boolean func_70692_ba() {
      return super.func_70692_ba() && this.following == null;
   }

   public boolean func_70652_k(@Nonnull Entity entityIn) {
      if (this.getDigging()) {
         return false;
      } else {
         boolean flag = super.func_70652_k(entityIn);
         if (flag) {
         }

         return flag;
      }
   }

   public boolean attackEntityAsMobAOE(Entity entityIn) {
      this.up = true;
      this.attackTimer = 0.0F;
      this.field_70170_p.func_72960_a(this, (byte)12);
      boolean flag = false;
      this.func_184185_a(SRPSounds.SWIPE, 2.0F, 1.0F);
      AxisAlignedBB axisalignedbb = (new AxisAlignedBB(entityIn.field_70165_t, entityIn.field_70163_u, entityIn.field_70161_v, entityIn.field_70165_t + (double)1.0F, entityIn.field_70163_u + (double)1.0F, entityIn.field_70161_v + (double)1.0F)).func_186662_g((double)1.5F);

      for(EntityLivingBase mob : this.field_70170_p.func_72872_a(EntityLivingBase.class, axisalignedbb)) {
         if (!(mob instanceof EntityParasiteBase) && this.func_70685_l(mob) && this.func_70652_k(mob)) {
            flag = true;
         }
      }

      return flag;
   }

   public boolean func_70097_a(@Nonnull DamageSource source, float amount) {
      this.madeRng = 0;
      if (source == DamageSource.field_76368_d) {
         return false;
      } else if (this.bodiesT - 1 >= this.getBodyNumber()) {
         return false;
      } else {
         boolean flag = super.func_70097_a(source, amount);
         if (flag && this.following != null) {
            Entity follo = this.getFather(this.following);
            if (follo == null) {
               this.following = null;
               return flag;
            }

            if (!follo.func_70089_S()) {
               this.following = null;
               return flag;
            }

            follo.func_70097_a(source, amount * 0.5F);
         }

         return flag;
      }
   }

   protected void attackEntityFromCap(int go) {
      if (this.getBodyNumber() == 0) {
         super.attackEntityFromCap(go);
      }
   }

   public void func_70108_f(Entity entityIn) {
      if (!this.getDigging()) {
         super.func_70108_f(entityIn);
      }
   }

   public float func_70047_e() {
      return 1.0F;
   }

   protected SoundEvent func_184639_G() {
      return this.getParasiteStatus() != 0 ? SRPSounds.MOBSILENCE : SRPSounds.AWYMO_GROWL;
   }

   protected SoundEvent func_184601_bQ(DamageSource damageSourceIn) {
      return this.field_70146_Z.nextBoolean() && this.getHitStatus() > 0 ? SRPSounds.MOBSILENCE : SRPSounds.AWYMO_HURT;
   }

   protected SoundEvent func_184615_bR() {
      return SRPSounds.AWYMO_DEATH;
   }

   protected void func_180429_a(BlockPos pos, Block blockIn) {
      this.func_184185_a(SRPSounds.MOBSILENCE, 0.15F, 1.0F);
   }

   public IEntityLivingData func_180482_a(DifficultyInstance difficulty, IEntityLivingData livingdata) {
      IEntityLivingData floo = super.func_180482_a(difficulty, livingdata);
      return floo;
   }

   @SideOnly(Side.CLIENT)
   public void spawnEffectsGore() {
      for(int i = 0; i <= 60; ++i) {
         if (i % 4 == 0) {
            this.spawnParticles(SRPEnumParticle.GCLOUD, 150, 0, 0);
         }

         if (i % 5 == 0) {
            this.spawnParticles(SRPEnumParticle.GSPLASH, 2, -1, -1);
         }
      }

   }

   public void func_70014_b(NBTTagCompound compound) {
      super.func_70014_b(compound);
      if (this.following != null) {
         compound.func_186854_a("wormhead", this.following);
      }

      compound.func_74757_a("wormcanf", this.canF);
      compound.func_74774_a("wormpart", this.getBodyNumber());
      compound.func_74757_a("wormtail", this.getBodyTail());
   }

   public void func_70037_a(NBTTagCompound compound) {
      super.func_70037_a(compound);
      if (compound.func_186855_b("wormhead")) {
         this.following = compound.func_186857_a("wormhead");
      }

      if (compound.func_150297_b("wormcanf", 99)) {
         this.canF = compound.func_74767_n("wormcanf");
      }

      if (compound.func_150297_b("wormpart", 99)) {
         this.setBodyNumber(compound.func_74771_c("wormpart"));
      }

      if (compound.func_150297_b("wormtail", 99)) {
         this.setBodyTail(compound.func_74767_n("wormtail"));
      }

   }

   public void skillBreakBlocks() {
      if (this.getBodyNumber() == 0) {
         super.skillBreakBlocks();
      }

   }

   public void func_70074_a(EntityLivingBase entityLivingIn) {
      if (this.getBodyNumber() == 0) {
         super.func_70074_a(entityLivingIn);
      } else {
         EntityParasiteBase head = this.getHead();
         if (head != null) {
            head.setKillC((double)1.0F);
         }

      }
   }

   @SideOnly(Side.CLIENT)
   public float getAttackTimer() {
      return this.attackTimer;
   }

   @SideOnly(Side.CLIENT)
   public void func_70103_a(byte id) {
      if (id == 12) {
         this.up = true;
         this.attackTimer = 0.0F;
      } else {
         super.func_70103_a(id);
      }

   }

   public void func_70624_b(EntityLivingBase entitylivingbaseIn) {
      if (this.getBodyNumber() == 0) {
         super.func_70624_b(entitylivingbaseIn);
      }

   }

   public void setTargetPos(BlockPos in) {
      this.digTarget = in;
   }

   public BlockPos getTargetPos() {
      return this.digTarget;
   }

   public boolean getDigging() {
      return (Boolean)this.field_70180_af.func_187225_a(DIG);
   }

   public void setDigging(boolean in) {
      if (in) {
         this.func_184185_a(SRPSounds.AWYMO_DIG, 2.0F, this.func_70647_i());
      }

      this.field_70180_af.func_187227_b(DIG, in);
   }

   public float getDigModel() {
      return this.diggingModel;
   }

   public int getBodiesT() {
      return this.bodiesT;
   }

   public void setBodiesT(int in) {
      this.bodiesT = in;
   }

   public byte getBodyNumber() {
      return (Byte)this.field_70180_af.func_187225_a(PART);
   }

   public void setBodyNumber(int texture) {
      this.field_70180_af.func_187227_b(PART, (byte)texture);
   }

   public boolean getBodyTail() {
      return (Boolean)this.field_70180_af.func_187225_a(TAIL);
   }

   public void setBodyTail(boolean in) {
      this.field_70180_af.func_187227_b(TAIL, in);
   }

   public void setFollowing(EntityCanHaveBodies in) {
      if (in != null) {
         this.following = in.getEntity().func_110124_au();
      }
   }

   public UUID getFollowing() {
      return this.following;
   }

   public int getBodyLength() {
      return 4;
   }

   public EntityCanHaveBodies getAnotherBody(World in) {
      return new EntityWymoAdapted(in);
   }

   public void copyCopy(EntityCanHaveBodies in) {
      this.func_82149_j(in.getEntity());
      this.field_70163_u += (double)0.5F;
   }

   public Entity getEntity() {
      return this;
   }

   public void onSpawn(DifficultyInstance difficulty, IEntityLivingData livingdata) {
      this.func_180482_a(difficulty, livingdata);
   }

   public void setCanF(boolean in) {
      this.canF = in;
   }

   public boolean getCanF() {
      return this.canF;
   }

   public void bodyPartEffect() {
      if (!this.getDigging()) {
         if (this.getBodyNumber() >= 1 && this.getBodyNumber() <= 3) {
            AxisAlignedBB axisalignedbb = (new AxisAlignedBB(this.func_180425_c())).func_186662_g((double)5.0F);

            for(EntityLivingBase mob : this.field_70170_p.func_72872_a(EntityLivingBase.class, axisalignedbb)) {
               if (!(mob instanceof EntityParasiteBase)) {
                  if (mob instanceof EntityPlayer) {
                     EntityPlayer player = (EntityPlayer)mob;
                     if (player.func_184812_l_()) {
                        continue;
                     }
                  }

                  if (this.attackEntityAsMobAOE(mob)) {
                     return;
                  }
               }
            }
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

   public double getKillPoints() {
      return this.killcount;
   }

   public EntityParasiteBase getEvolution(World in) {
      return null;
   }

   public EntityParasiteBase getHead() {
      if (this.following != null) {
         EntityCanHaveBodies follo = (EntityCanHaveBodies)this.getFather(this.following);
         if (follo == null) {
            return null;
         } else {
            return !follo.getEntity().func_70089_S() ? null : follo.getHead();
         }
      } else {
         return this;
      }
   }

   public Entity getFather(UUID uuid) {
      List<Entity> serverList = this.field_70170_p.field_72996_f;

      for(int x = 0; x < serverList.size(); ++x) {
         if (uuid.equals(((Entity)serverList.get(x)).func_110124_au())) {
            return (Entity)serverList.get(x);
         }
      }

      return null;
   }

   public void handleDigging() {
      if (this.getDigging()) {
         this.bodiesTOut = 0;
         if (this.getBodyNumber() == 0) {
            this.spawnGroundParticles();
            if (this.field_70131_O > 0.25F) {
               this.func_70105_a(this.field_70130_N, this.field_70131_O - 0.15F);
            }

            if (this.diggingModel < 2.4F) {
               this.diggingModel += 0.08F;
            }
         } else {
            if (this.srpTicks == 10) {
               ++this.bodiesT;
            }

            if (this.bodiesT >= this.getBodyNumber()) {
               this.spawnGroundParticles();
               if (this.field_70131_O > 0.25F) {
                  this.func_70105_a(this.field_70130_N, this.field_70131_O - 0.15F);
               }

               if (this.diggingModel < 2.4F) {
                  this.diggingModel += 0.08F;
               }
            }
         }
      } else {
         this.bodiesT = 0;
         if (this.getBodyNumber() == 0) {
            if (this.field_70131_O < 1.2F) {
               this.func_70105_a(this.field_70130_N, this.field_70131_O + 0.13F);
               this.spawnGroundParticles();
            }

            if (this.diggingModel >= 0.0F) {
               this.diggingModel -= 0.08F;
            }
         } else if (this.field_70165_t != this.field_70169_q && this.field_70161_v != this.field_70166_s) {
            if (this.field_70131_O < 1.2F) {
               this.func_70105_a(this.field_70130_N, this.field_70131_O + 0.13F);
               this.spawnGroundParticles();
            }

            if (this.diggingModel >= 0.0F) {
               this.diggingModel -= 0.08F;
            }
         }
      }

   }

   static {
      PART = EntityDataManager.func_187226_a(EntityWymoAdapted.class, DataSerializers.field_187191_a);
      TAIL = EntityDataManager.func_187226_a(EntityWymoAdapted.class, DataSerializers.field_187198_h);
      DIG = EntityDataManager.func_187226_a(EntityWymoAdapted.class, DataSerializers.field_187198_h);
   }
}
