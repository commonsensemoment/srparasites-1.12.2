package com.dhanantry.scapeandrunparasites.entity.projectile;

import com.dhanantry.scapeandrunparasites.init.SRPSounds;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;

public class EntityProjectileKirinSlash extends Entity {
   private EntityLivingBase owner;
   private static final DataParameter<Float> SYNC_YAW;
   private static final DataParameter<Float> SYNC_PITCH;
   private static final DataParameter<Float> SYNC_ROLL;
   private static final DataParameter<Float> SYNC_LENGTH;
   private static final DataParameter<Integer> SYNC_DELAY;
   private static final DataParameter<Integer> SYNC_GROW_TICKS;
   private static final DataParameter<Integer> SYNC_LIFE;
   private static final DataParameter<Boolean> SYNC_FADING;
   private static final DataParameter<Boolean> SYNC_HIT_POP;
   private static final DataParameter<Integer> SYNC_HIT_POP_AGE;
   private int age;
   private int delayTicks;
   private int growTicks;
   private int life;
   private float damage;
   private float maxLength;
   private int targetEntityId;
   private double dirX;
   private double dirZ;
   private double beforeTarget;
   private double sideOffset;
   private double verticalOffset;
   private boolean startPositionFixed;
   private double startX;
   private double startY;
   private double startZ;
   private boolean fading;
   private int fadeAge;
   private int fadeTicks;
   private boolean hitPop;
   private int hitPopAge;
   private int hitPopTicks;
   private final Set<Integer> hitEntities;

   public EntityProjectileKirinSlash(World worldIn) {
      super(worldIn);
      this.delayTicks = 0;
      this.growTicks = 5;
      this.life = 60;
      this.damage = 12.0F;
      this.maxLength = 80.0F;
      this.targetEntityId = -1;
      this.startPositionFixed = false;
      this.fading = false;
      this.fadeAge = 0;
      this.fadeTicks = 10;
      this.hitPop = false;
      this.hitPopAge = 0;
      this.hitPopTicks = 6;
      this.hitEntities = new HashSet();
      this.func_70105_a(0.25F, 0.25F);
      this.field_70145_X = true;
      this.field_70158_ak = true;
   }

   public EntityProjectileKirinSlash(World worldIn, EntityLivingBase ownerIn, double x, double y, double z, float yaw, float pitch, float roll, float length, float damageIn) {
      this(worldIn, ownerIn, x, y, z, yaw, pitch, roll, length, damageIn, 0, 5, 60);
   }

   public EntityProjectileKirinSlash(World worldIn, EntityLivingBase ownerIn, double x, double y, double z, float yaw, float pitch, float roll, float length, float damageIn, int delayTicksIn, int growTicksIn, int lifeIn) {
      this(worldIn);
      this.owner = ownerIn;
      this.damage = damageIn;
      this.maxLength = length;
      this.delayTicks = Math.max(0, delayTicksIn);
      this.growTicks = Math.max(1, growTicksIn);
      this.life = Math.max(10, lifeIn);
      this.startX = x;
      this.startY = y;
      this.startZ = z;
      this.startPositionFixed = true;
      this.func_70107_b(x, y, z);
      this.field_70180_af.func_187227_b(SYNC_YAW, yaw);
      this.field_70180_af.func_187227_b(SYNC_PITCH, pitch);
      this.field_70180_af.func_187227_b(SYNC_ROLL, roll);
      this.field_70180_af.func_187227_b(SYNC_LENGTH, length);
      this.field_70180_af.func_187227_b(SYNC_DELAY, this.delayTicks);
      this.field_70180_af.func_187227_b(SYNC_GROW_TICKS, this.growTicks);
      this.field_70180_af.func_187227_b(SYNC_LIFE, this.life);
      this.field_70180_af.func_187227_b(SYNC_FADING, false);
      this.field_70180_af.func_187227_b(SYNC_HIT_POP, false);
      this.field_70180_af.func_187227_b(SYNC_HIT_POP_AGE, 0);
   }

   public EntityProjectileKirinSlash(World worldIn, EntityLivingBase ownerIn, EntityLivingBase targetIn, double dirXIn, double dirZIn, double beforeTargetIn, double sideOffsetIn, double verticalOffsetIn, float yaw, float pitch, float roll, float length, float damageIn, int delayTicksIn, int growTicksIn, int lifeIn) {
      this(worldIn);
      this.owner = ownerIn;
      if (targetIn != null) {
         this.targetEntityId = targetIn.func_145782_y();
      }

      this.dirX = dirXIn;
      this.dirZ = dirZIn;
      this.beforeTarget = beforeTargetIn;
      this.sideOffset = sideOffsetIn;
      this.verticalOffset = verticalOffsetIn;
      this.damage = damageIn;
      this.maxLength = length;
      this.delayTicks = Math.max(0, delayTicksIn);
      this.growTicks = Math.max(1, growTicksIn);
      this.life = Math.max(10, lifeIn);
      this.updateStartFromTarget(true);
      this.field_70180_af.func_187227_b(SYNC_YAW, yaw);
      this.field_70180_af.func_187227_b(SYNC_PITCH, pitch);
      this.field_70180_af.func_187227_b(SYNC_ROLL, roll);
      this.field_70180_af.func_187227_b(SYNC_LENGTH, length);
      this.field_70180_af.func_187227_b(SYNC_DELAY, this.delayTicks);
      this.field_70180_af.func_187227_b(SYNC_GROW_TICKS, this.growTicks);
      this.field_70180_af.func_187227_b(SYNC_LIFE, this.life);
      this.field_70180_af.func_187227_b(SYNC_FADING, false);
      this.field_70180_af.func_187227_b(SYNC_HIT_POP, false);
      this.field_70180_af.func_187227_b(SYNC_HIT_POP_AGE, 0);
   }

   protected void func_70088_a() {
      this.field_70180_af.func_187214_a(SYNC_YAW, 0.0F);
      this.field_70180_af.func_187214_a(SYNC_PITCH, 0.0F);
      this.field_70180_af.func_187214_a(SYNC_ROLL, 0.0F);
      this.field_70180_af.func_187214_a(SYNC_LENGTH, 80.0F);
      this.field_70180_af.func_187214_a(SYNC_DELAY, 0);
      this.field_70180_af.func_187214_a(SYNC_GROW_TICKS, 5);
      this.field_70180_af.func_187214_a(SYNC_LIFE, 60);
      this.field_70180_af.func_187214_a(SYNC_FADING, false);
      this.field_70180_af.func_187214_a(SYNC_HIT_POP, false);
      this.field_70180_af.func_187214_a(SYNC_HIT_POP_AGE, 0);
   }

   public void func_70071_h_() {
      super.func_70071_h_();
      this.field_70169_q = this.field_70165_t;
      this.field_70167_r = this.field_70163_u;
      this.field_70166_s = this.field_70161_v;
      ++this.age;
      if (this.getVisibleAge() < 0 && this.targetEntityId != -1) {
         this.updateStartFromTarget(false);
      } else if (!this.startPositionFixed) {
         this.startX = this.field_70165_t;
         this.startY = this.field_70163_u;
         this.startZ = this.field_70161_v;
         this.startPositionFixed = true;
      }

      this.func_70107_b(this.startX, this.startY, this.startZ);
      if (this.hitPop) {
         ++this.hitPopAge;
         if (!this.field_70170_p.field_72995_K) {
            this.field_70180_af.func_187227_b(SYNC_HIT_POP, true);
            this.field_70180_af.func_187227_b(SYNC_HIT_POP_AGE, this.hitPopAge);
         }

         if (this.hitPopAge >= this.hitPopTicks) {
            this.func_70106_y();
            return;
         }
      }

      if (this.fading) {
         ++this.fadeAge;
         if (!this.field_70170_p.field_72995_K) {
            this.field_70180_af.func_187227_b(SYNC_FADING, true);
         }

         if (this.fadeAge >= this.fadeTicks) {
            this.func_70106_y();
            return;
         }
      }

      if (!this.field_70170_p.field_72995_K) {
         if (this.owner == null || this.owner.field_70128_L) {
            this.func_70106_y();
            return;
         }

         if (!this.fading && !this.hitPop && this.getVisibleAge() > this.life) {
            this.func_70106_y();
            return;
         }

         if (!this.fading && !this.hitPop && this.getVisibleAge() >= 0) {
            this.checkEntityImpact();
         }
      }

   }

   private void updateStartFromTarget(boolean forcePosition) {
      Entity entity = this.field_70170_p.func_73045_a(this.targetEntityId);
      if (entity instanceof EntityLivingBase) {
         EntityLivingBase target = (EntityLivingBase)entity;
         double cx = target.field_70165_t;
         double var10001 = (double)target.field_70131_O;
         double cy = target.func_174813_aQ().field_72338_b + var10001 * 0.55;
         double cz = target.field_70161_v;
         double sideX = -this.dirZ;
         double sideZ = this.dirX;
         this.startX = cx - this.dirX * this.beforeTarget + sideX * this.sideOffset;
         this.startY = cy + this.verticalOffset;
         this.startZ = cz - this.dirZ * this.beforeTarget + sideZ * this.sideOffset;
         this.startPositionFixed = true;
         if (forcePosition) {
            this.func_70107_b(this.startX, this.startY, this.startZ);
         }

      }
   }

   private int getVisibleAge() {
      return this.age - this.delayTicks;
   }

   public float getGrowth(float partialTicks) {
      float visibleAge = (float)this.field_70173_aa + partialTicks - (float)this.getDelayTicks();
      if (visibleAge <= 0.0F) {
         return 0.0F;
      } else {
         float raw = MathHelper.func_76131_a(visibleAge / (float)this.getGrowTicks(), 0.0F, 1.0F);
         return 1.0F - (1.0F - raw) * (1.0F - raw);
      }
   }

   private float getServerGrowth() {
      int visibleAge = this.getVisibleAge();
      if (visibleAge <= 0) {
         return 0.0F;
      } else {
         float raw = MathHelper.func_76131_a((float)visibleAge / (float)this.growTicks, 0.0F, 1.0F);
         return 1.0F - (1.0F - raw) * (1.0F - raw);
      }
   }

   private void checkEntityImpact() {
      float growth = this.getServerGrowth();
      if (!(growth <= 0.0F)) {
         float currentLength = Math.max(1.0F, this.maxLength * growth);
         AxisAlignedBB searchBox = this.func_174813_aQ().func_72314_b((double)currentLength, Math.max((double)4.0F, (double)currentLength * (double)0.25F), (double)currentLength);
         List<EntityLivingBase> list = this.field_70170_p.func_72872_a(EntityLivingBase.class, searchBox);
         Vec3d start = new Vec3d(this.startX, this.startY, this.startZ);
         Vec3d dir = this.getSlashDirection();
         Vec3d a = start;
         Vec3d b = start.func_178787_e(dir.func_186678_a((double)currentLength));
         Iterator var9 = list.iterator();

         while(true) {
            EntityLivingBase living;
            while(true) {
               if (!var9.hasNext()) {
                  return;
               }

               living = (EntityLivingBase)var9.next();
               if (living != null && !living.field_70128_L && living != this.owner && !this.hitEntities.contains(living.func_145782_y()) && !isSRParasitesMob(living)) {
                  if (!(living instanceof EntityPlayer)) {
                     break;
                  }

                  EntityPlayer player = (EntityPlayer)living;
                  if (!player.func_175149_v()) {
                     break;
                  }
               }
            }

            AxisAlignedBB hitBox = living.func_174813_aQ().func_72314_b(0.35, (double)0.25F, 0.35);
            if (hitBox.func_72327_a(a, b) != null || hitBox.func_72318_a(a) || hitBox.func_72318_a(b)) {
               this.onSliceTouched(living);
               return;
            }
         }
      }
   }

   private void onSliceTouched(EntityLivingBase living) {
      if (living != null && !living.field_70128_L) {
         if (!this.hitEntities.contains(living.func_145782_y())) {
            if (living instanceof EntityPlayer) {
               EntityPlayer player = (EntityPlayer)living;
               if (player.func_175149_v()) {
                  return;
               }
            }

            this.hitEntities.add(living.func_145782_y());
            this.spawnContactSmoke(living);
            this.field_70170_p.func_184148_a((EntityPlayer)null, living.field_70165_t, living.field_70163_u + (double)living.field_70131_O * (double)0.5F, living.field_70161_v, SRPSounds.KIRIN_PROJECTILE_IMPACT, SoundCategory.HOSTILE, 0.45F, 0.92F + this.field_70146_Z.nextFloat() * 0.16F);
            if (living instanceof EntityPlayer) {
               EntityPlayer player = (EntityPlayer)living;
               if (!player.func_184812_l_()) {
                  this.forceExactHealthDamage(player, 2.0F);
               }
            } else {
               living.func_70097_a(new DamageSourceKirinSlash(this, this.owner), this.damage);
            }

            this.beginHitPop();
         }
      }
   }

   private void forceExactHealthDamage(EntityLivingBase living, float amount) {
      if (living != null && !living.field_70128_L && !(amount <= 0.0F)) {
         float newHealth = Math.max(0.0F, living.func_110143_aJ() - amount);
         living.func_70606_j(newHealth);
         if (newHealth <= 0.0F) {
            living.func_70645_a(new DamageSourceKirinSlash(this, this.owner));
         }

      }
   }

   private void spawnContactSmoke(EntityLivingBase living) {
      if (!this.field_70170_p.field_72995_K && this.field_70170_p instanceof WorldServer && living != null) {
         WorldServer worldServer = (WorldServer)this.field_70170_p;
         double x = living.field_70165_t;
         double y = living.func_174813_aQ().field_72338_b + 0.05;
         double z = living.field_70161_v;
         worldServer.func_180505_a(EnumParticleTypes.SMOKE_NORMAL, true, x, y, z, 4, (double)0.25F, 0.05, (double)0.25F, 0.012, new int[0]);
         worldServer.func_180505_a(EnumParticleTypes.CLOUD, true, x, y, z, 2, 0.18, 0.03, 0.18, 0.006, new int[0]);
      }
   }

   private void beginHitPop() {
      if (!this.hitPop) {
         this.hitPop = true;
         this.hitPopAge = 0;
         this.fading = false;
         if (!this.field_70170_p.field_72995_K) {
            this.field_70180_af.func_187227_b(SYNC_HIT_POP, true);
            this.field_70180_af.func_187227_b(SYNC_HIT_POP_AGE, 0);
            this.field_70180_af.func_187227_b(SYNC_FADING, false);
         }

      }
   }

   private Vec3d getSlashDirection() {
      float yawRad = this.getSlashYaw() * ((float)Math.PI / 180F);
      float pitchRad = this.getSlashPitch() * ((float)Math.PI / 180F);
      double x = (double)(MathHelper.func_76126_a(yawRad) * MathHelper.func_76134_b(pitchRad));
      double y = (double)(-MathHelper.func_76126_a(pitchRad));
      double z = (double)(MathHelper.func_76134_b(yawRad) * MathHelper.func_76134_b(pitchRad));
      Vec3d dir = new Vec3d(x, y, z);
      return dir.func_72433_c() < 1.0E-4 ? new Vec3d((double)0.0F, (double)0.0F, (double)1.0F) : dir.func_72432_b();
   }

   private static double distancePointToSegmentSq(Vec3d p, Vec3d a, Vec3d b) {
      Vec3d ab = b.func_178788_d(a);
      double abLenSq = ab.func_72430_b(ab);
      if (abLenSq <= 1.0E-4) {
         return p.func_72436_e(a);
      } else {
         double t = p.func_178788_d(a).func_72430_b(ab) / abLenSq;
         t = MathHelper.func_151237_a(t, (double)0.0F, (double)1.0F);
         Vec3d closest = a.func_178787_e(ab.func_186678_a(t));
         return p.func_72436_e(closest);
      }
   }

   private static boolean isSRParasitesMob(EntityLivingBase living) {
      String className = living.getClass().getName();
      return className.startsWith("com.dhanantry.scapeandrunparasites.entity.monster.");
   }

   public float getSlashYaw() {
      return (Float)this.field_70180_af.func_187225_a(SYNC_YAW);
   }

   public float getSlashPitch() {
      return (Float)this.field_70180_af.func_187225_a(SYNC_PITCH);
   }

   public float getSlashRoll() {
      return (Float)this.field_70180_af.func_187225_a(SYNC_ROLL);
   }

   public float getSlashLength() {
      return (Float)this.field_70180_af.func_187225_a(SYNC_LENGTH);
   }

   public int getDelayTicks() {
      return (Integer)this.field_70180_af.func_187225_a(SYNC_DELAY);
   }

   public int getGrowTicks() {
      return Math.max(1, (Integer)this.field_70180_af.func_187225_a(SYNC_GROW_TICKS));
   }

   public int getLife() {
      return Math.max(1, (Integer)this.field_70180_af.func_187225_a(SYNC_LIFE));
   }

   public boolean isFading() {
      return (Boolean)this.field_70180_af.func_187225_a(SYNC_FADING);
   }

   public boolean isHitPopping() {
      return (Boolean)this.field_70180_af.func_187225_a(SYNC_HIT_POP);
   }

   public int getHitPopAge() {
      return (Integer)this.field_70180_af.func_187225_a(SYNC_HIT_POP_AGE);
   }

   public int getHitPopTicks() {
      return this.hitPopTicks;
   }

   protected void func_70037_a(NBTTagCompound compound) {
      this.age = compound.func_74762_e("Age");
      this.life = compound.func_74762_e("Life");
      this.damage = compound.func_74760_g("Damage");
      this.maxLength = compound.func_74760_g("SlashLength");
      this.growTicks = compound.func_74762_e("GrowTicks");
      this.delayTicks = compound.func_74762_e("DelayTicks");
      this.startX = compound.func_74769_h("StartX");
      this.startY = compound.func_74769_h("StartY");
      this.startZ = compound.func_74769_h("StartZ");
      this.startPositionFixed = true;
      this.targetEntityId = compound.func_74762_e("TargetEntityId");
      this.dirX = compound.func_74769_h("DirX");
      this.dirZ = compound.func_74769_h("DirZ");
      this.beforeTarget = compound.func_74769_h("BeforeTarget");
      this.sideOffset = compound.func_74769_h("SideOffset");
      this.verticalOffset = compound.func_74769_h("VerticalOffset");
      this.fading = compound.func_74767_n("Fading");
      this.fadeAge = compound.func_74762_e("FadeAge");
      this.hitPop = compound.func_74767_n("HitPop");
      this.hitPopAge = compound.func_74762_e("HitPopAge");
      if (this.life <= 0) {
         this.life = 60;
      }

      if (this.growTicks <= 0) {
         this.growTicks = 5;
      }

      if (this.maxLength <= 0.0F) {
         this.maxLength = 80.0F;
      }

      this.field_70180_af.func_187227_b(SYNC_YAW, compound.func_74760_g("SlashYaw"));
      this.field_70180_af.func_187227_b(SYNC_PITCH, compound.func_74760_g("SlashPitch"));
      this.field_70180_af.func_187227_b(SYNC_ROLL, compound.func_74760_g("SlashRoll"));
      this.field_70180_af.func_187227_b(SYNC_LENGTH, this.maxLength);
      this.field_70180_af.func_187227_b(SYNC_DELAY, this.delayTicks);
      this.field_70180_af.func_187227_b(SYNC_GROW_TICKS, this.growTicks);
      this.field_70180_af.func_187227_b(SYNC_LIFE, this.life);
      this.field_70180_af.func_187227_b(SYNC_FADING, this.fading);
      this.field_70180_af.func_187227_b(SYNC_HIT_POP, this.hitPop);
      this.field_70180_af.func_187227_b(SYNC_HIT_POP_AGE, this.hitPopAge);
   }

   protected void func_70014_b(NBTTagCompound compound) {
      compound.func_74768_a("Age", this.age);
      compound.func_74768_a("Life", this.life);
      compound.func_74776_a("Damage", this.damage);
      compound.func_74776_a("SlashLength", this.maxLength);
      compound.func_74768_a("GrowTicks", this.growTicks);
      compound.func_74768_a("DelayTicks", this.delayTicks);
      compound.func_74780_a("StartX", this.startX);
      compound.func_74780_a("StartY", this.startY);
      compound.func_74780_a("StartZ", this.startZ);
      compound.func_74768_a("TargetEntityId", this.targetEntityId);
      compound.func_74780_a("DirX", this.dirX);
      compound.func_74780_a("DirZ", this.dirZ);
      compound.func_74780_a("BeforeTarget", this.beforeTarget);
      compound.func_74780_a("SideOffset", this.sideOffset);
      compound.func_74780_a("VerticalOffset", this.verticalOffset);
      compound.func_74757_a("Fading", this.fading);
      compound.func_74768_a("FadeAge", this.fadeAge);
      compound.func_74757_a("HitPop", this.hitPop);
      compound.func_74768_a("HitPopAge", this.hitPopAge);
      compound.func_74776_a("SlashYaw", this.getSlashYaw());
      compound.func_74776_a("SlashPitch", this.getSlashPitch());
      compound.func_74776_a("SlashRoll", this.getSlashRoll());
   }

   public boolean func_70067_L() {
      return false;
   }

   public boolean func_70075_an() {
      return false;
   }

   static {
      SYNC_YAW = EntityDataManager.func_187226_a(EntityProjectileKirinSlash.class, DataSerializers.field_187193_c);
      SYNC_PITCH = EntityDataManager.func_187226_a(EntityProjectileKirinSlash.class, DataSerializers.field_187193_c);
      SYNC_ROLL = EntityDataManager.func_187226_a(EntityProjectileKirinSlash.class, DataSerializers.field_187193_c);
      SYNC_LENGTH = EntityDataManager.func_187226_a(EntityProjectileKirinSlash.class, DataSerializers.field_187193_c);
      SYNC_DELAY = EntityDataManager.func_187226_a(EntityProjectileKirinSlash.class, DataSerializers.field_187192_b);
      SYNC_GROW_TICKS = EntityDataManager.func_187226_a(EntityProjectileKirinSlash.class, DataSerializers.field_187192_b);
      SYNC_LIFE = EntityDataManager.func_187226_a(EntityProjectileKirinSlash.class, DataSerializers.field_187192_b);
      SYNC_FADING = EntityDataManager.func_187226_a(EntityProjectileKirinSlash.class, DataSerializers.field_187198_h);
      SYNC_HIT_POP = EntityDataManager.func_187226_a(EntityProjectileKirinSlash.class, DataSerializers.field_187198_h);
      SYNC_HIT_POP_AGE = EntityDataManager.func_187226_a(EntityProjectileKirinSlash.class, DataSerializers.field_187192_b);
   }

   public static class DamageSourceKirinSlash extends DamageSource {
      private final Entity slash;
      private final Entity owner;

      public DamageSourceKirinSlash(Entity slashIn, Entity ownerIn) {
         super("kirinSlash");
         this.slash = slashIn;
         this.owner = ownerIn;
         this.func_82726_p();
      }

      public Entity func_76364_f() {
         return this.slash;
      }

      public Entity func_76346_g() {
         return this.owner;
      }
   }
}
