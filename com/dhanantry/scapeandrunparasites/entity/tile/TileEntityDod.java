package com.dhanantry.scapeandrunparasites.entity.tile;

import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityPStationaryArchitect;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityParasiteBase;
import com.dhanantry.scapeandrunparasites.entity.monster.deterrent.nexus.EntityDod;
import com.dhanantry.scapeandrunparasites.entity.monster.deterrent.nexus.EntityDodSII;
import com.dhanantry.scapeandrunparasites.entity.monster.deterrent.nexus.EntityDodSIII;
import com.dhanantry.scapeandrunparasites.entity.monster.deterrent.nexus.EntityDodSIV;
import com.dhanantry.scapeandrunparasites.init.SRPSounds;
import com.dhanantry.scapeandrunparasites.util.ParasiteEventEntity;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfig;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigSystems;
import com.dhanantry.scapeandrunparasites.world.SRPSaveData;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ITickable;
import net.minecraft.util.math.AxisAlignedBB;

public class TileEntityDod extends TileEntity implements ITickable {
   private int ticksSinceSync;
   private int killC;

   public void func_145839_a(NBTTagCompound compound) {
      super.func_145839_a(compound);
      if (compound.func_150297_b("parasitekillc", 3)) {
         this.killC = compound.func_74762_e("parasitekillc");
      }

   }

   public NBTTagCompound func_189515_b(NBTTagCompound compound) {
      super.func_189515_b(compound);
      compound.func_74768_a("parasitekillc", this.killC);
      return compound;
   }

   public void func_73660_a() {
      if (!this.field_145850_b.field_72995_K) {
         ++this.ticksSinceSync;
         if (this.ticksSinceSync % 20 != 0) {
            return;
         }

         double coll = (double)0.0F;
         AxisAlignedBB axisalignedbb = (new AxisAlignedBB((double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), (double)(this.field_174879_c.func_177958_n() + 1), (double)(this.field_174879_c.func_177956_o() + 1), (double)(this.field_174879_c.func_177952_p() + 1))).func_186662_g((double)16.0F);

         for(EntityParasiteBase mob : this.field_145850_b.func_72872_a(EntityParasiteBase.class, axisalignedbb)) {
            if (mob.getKillC() > (double)1.0F) {
               coll += mob.getKillC();
               mob.setKillC((double)0.0F);
            }
         }

         if (coll != (double)0.0F) {
            this.killC += (int)coll;
         }

         if (this.killC > SRPConfig.reinforcerNidusValue) {
            assert Blocks.field_150350_a != null;

            int ccc = 0;
            axisalignedbb = (new AxisAlignedBB((double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), (double)(this.field_174879_c.func_177958_n() + 1), (double)(this.field_174879_c.func_177956_o() + 1), (double)(this.field_174879_c.func_177952_p() + 1))).func_186662_g(SRPConfig.turretFollow);

            for(EntityParasiteBase mob : this.field_145850_b.func_72872_a(EntityPStationaryArchitect.class, axisalignedbb)) {
               if (mob instanceof EntityDod || mob instanceof EntityDodSII || mob instanceof EntityDodSIII || mob instanceof EntityDodSIV) {
                  ++ccc;
               }
            }

            if (ccc == 0) {
               if (ParasiteEventEntity.entityChunkCount(this.field_145850_b, this.field_174879_c, EntityPStationaryArchitect.class) == 0) {
                  if (SRPConfigSystems.useEvolution) {
                     SRPSaveData data = SRPSaveData.get(this.field_145850_b);
                     if (this.getRSChance(data.getEvolutionPhase(this.field_145850_b.field_73011_w.getDimension())) == (double)0.0F) {
                        data.setTotalKills(this.field_145850_b.field_73011_w.getDimension(), this.killC * SRPConfig.reinforcerNidusMult, true, this.field_145850_b, true);
                        this.field_145850_b.func_175656_a(this.func_174877_v(), Blocks.field_150350_a.func_176223_P());
                        return;
                     }
                  }

                  EntityDod dod = new EntityDod(this.field_145850_b);
                  dod.func_70107_b((double)this.field_174879_c.func_177958_n() + (double)0.5F, (double)(this.field_174879_c.func_177956_o() + 1), (double)this.field_174879_c.func_177952_p() + (double)0.5F);
                  if (!dod.field_70170_p.func_184144_a(dod, dod.func_174813_aQ()).isEmpty()) {
                     dod.func_70106_y();
                  } else {
                     this.field_145850_b.func_72838_d(dod);
                     dod.particleStatus((byte)7);
                     if (SRPConfigSystems.rsSounds) {
                        dod.func_184185_a(SRPSounds.DODSI, 4.0F, 1.0F);
                     }
                  }
               } else if (SRPConfigSystems.useEvolution) {
                  SRPSaveData data = SRPSaveData.get(this.field_145850_b);
                  data.setTotalKills(this.field_145850_b.field_73011_w.getDimension(), this.killC * SRPConfig.reinforcerNidusMult, true, this.field_145850_b, true);
               }
            }

            this.field_145850_b.func_175656_a(this.func_174877_v(), Blocks.field_150350_a.func_176223_P());
         }
      }

   }

   public double getRSChance(byte in) {
      switch (in) {
         case 1:
            return SRPConfigSystems.reinforcementSystemChanceOne;
         case 2:
            return SRPConfigSystems.reinforcementSystemChanceTwo;
         case 3:
            return SRPConfigSystems.reinforcementSystemChanceThree;
         case 4:
            return SRPConfigSystems.reinforcementSystemChanceFour;
         case 5:
            return SRPConfigSystems.reinforcementSystemChanceFive;
         case 6:
            return SRPConfigSystems.reinforcementSystemChanceSix;
         case 7:
            return SRPConfigSystems.reinforcementSystemChanceSeven;
         case 8:
            return SRPConfigSystems.reinforcementSystemChanceEight;
         default:
            return (double)0.0F;
      }
   }
}
