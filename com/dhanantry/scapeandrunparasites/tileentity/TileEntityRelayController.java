package com.dhanantry.scapeandrunparasites.tileentity;

import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityCanHaveBodies;
import com.dhanantry.scapeandrunparasites.entity.ai.misc.EntityParasiteBase;
import com.dhanantry.scapeandrunparasites.init.SRPBlocks;
import com.dhanantry.scapeandrunparasites.init.SRPItems;
import com.dhanantry.scapeandrunparasites.init.SRPPotions;
import com.dhanantry.scapeandrunparasites.init.SRPSounds;
import com.dhanantry.scapeandrunparasites.item.ItemDislodgementReport;
import com.dhanantry.scapeandrunparasites.item.ItemModule;
import com.dhanantry.scapeandrunparasites.item.ItemPhaseReport;
import com.dhanantry.scapeandrunparasites.item.ItemVectorMapReport;
import com.dhanantry.scapeandrunparasites.network.SRPCommandEvolution;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfig;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigSystems;
import com.dhanantry.scapeandrunparasites.util.config.SRPConfigWorld;
import com.dhanantry.scapeandrunparasites.world.SRPSaveData;
import com.dhanantry.scapeandrunparasites.world.SRPWorldData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.function.Function;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Items;
import net.minecraft.init.MobEffects;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.potion.PotionEffect;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.translation.I18n;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.ItemStackHandler;

public class TileEntityRelayController extends TileEntity implements ITickable {
   public boolean formed = false;
   private long nextScanTick = 0L;
   private static final String NBT_NEXT_SCAN = "NextScanTick";
   private boolean scanPending = false;
   private int scanTicks = 0;
   private UUID scanPlayer = null;
   private ItemModule.Kind scanKind = null;
   private final List<BlockPos> childPositions = new ArrayList();
   private boolean dismantling = false;
   private static final int SCAN_RADIUS = 8;
   private final ItemStackHandler itemHandler = new ItemStackHandler(1) {
      public boolean isItemValid(int slot, ItemStack stack) {
         return stack != null && !stack.func_190926_b() && stack.func_77973_b() instanceof ItemModule;
      }

      protected void onContentsChanged(int slot) {
         TileEntityRelayController.this.func_70296_d();
      }
   };
   private boolean capsInvalidated = false;

   public void setChildPositions(List<BlockPos> positions) {
      this.childPositions.clear();
      if (positions != null) {
         this.childPositions.addAll(positions);
      }

      this.func_70296_d();
   }

   private int scannerCooldownTicks() {
      return SRPConfigSystems.getScannerCooldownTicks();
   }

   public boolean canScan() {
      return this.field_145850_b == null || this.field_145850_b.func_82737_E() >= this.nextScanTick;
   }

   public int getCooldownRemainingTicks() {
      if (this.field_145850_b == null) {
         return 0;
      } else {
         long t = this.nextScanTick - this.field_145850_b.func_82737_E();
         return t > 0L ? (int)t : 0;
      }
   }

   public int getCooldownTotalTicks() {
      return this.scannerCooldownTicks();
   }

   public void startCooldown() {
      if (this.field_145850_b != null) {
         this.nextScanTick = this.field_145850_b.func_82737_E() + (long)this.scannerCooldownTicks();
         this.func_70296_d();
         if (!this.field_145850_b.field_72995_K) {
            IBlockState s = this.field_145850_b.func_180495_p(this.func_174877_v());
            this.field_145850_b.func_184138_a(this.func_174877_v(), s, s, 3);
         }

      }
   }

   public void addChild(BlockPos p) {
      if (p != null && !this.childPositions.contains(p)) {
         this.childPositions.add(p);
         this.func_70296_d();
      }

   }

   public ItemStackHandler getHandler() {
      return this.itemHandler;
   }

   public void dropContents() {
      if (this.field_145850_b != null && !this.field_145850_b.field_72995_K) {
         ItemStack stack = this.itemHandler.getStackInSlot(0);
         if (!stack.func_190926_b()) {
            InventoryHelper.func_180173_a(this.field_145850_b, (double)this.func_174877_v().func_177958_n() + (double)0.5F, (double)this.func_174877_v().func_177956_o() + (double)0.5F, (double)this.func_174877_v().func_177952_p() + (double)0.5F, stack.func_77946_l());
            this.itemHandler.setStackInSlot(0, ItemStack.field_190927_a);
            this.func_70296_d();
         }

      }
   }

   public void setFormed(boolean val) {
      if (this.formed != val) {
         this.formed = val;
         this.func_70296_d();
         if (this.field_145850_b != null && !this.field_145850_b.field_72995_K) {
            IBlockState s = this.field_145850_b.func_180495_p(this.field_174879_c);
            this.field_145850_b.func_184138_a(this.field_174879_c, s, s, 3);
            this.field_145850_b.func_175704_b(this.field_174879_c, this.field_174879_c);
         }

      }
   }

   public void func_73660_a() {
      if (this.field_145850_b != null && !this.field_145850_b.field_72995_K) {
         if (this.scanPending) {
            if (--this.scanTicks <= 0) {
               this.scanPending = false;
               EntityPlayerMP player = this.field_145850_b.func_73046_m().func_184103_al().func_177451_a(this.scanPlayer);
               if (player == null) {
                  this.func_70296_d();
               } else {
                  if (SRPConfigSystems.relayScannerDebugGlow) {
                     this.debugGlowParasites();
                  }

                  if (this.scanKind == ItemModule.Kind.VECTORS) {
                     this.giveVectorPaper(player);
                  } else if (this.scanKind == ItemModule.Kind.PHASE) {
                     this.givePhasePaper(player);
                  } else if (this.scanKind == ItemModule.Kind.DISLODGEMENT) {
                     this.giveDislodgementPaper(player);
                  } else {
                     this.giveScanPaper(player, this.scanKind);
                  }

                  this.field_145850_b.func_184133_a((EntityPlayer)null, this.field_174879_c, SRPSounds.RELAY_PAPER, SoundCategory.BLOCKS, 1.0F, 1.0F);
                  this.func_70296_d();
               }
            }
         }
      }
   }

   private void debugGlowParasites() {
      if (this.field_145850_b != null && !this.field_145850_b.field_72995_K) {
         for(EntityLivingBase e : this.field_145850_b.func_175644_a(EntityLivingBase.class, (ex) -> true)) {
            ResourceLocation key = EntityList.func_191301_a(e);
            if (key != null && "srparasites".equals(key.func_110624_b())) {
               e.func_70690_d(new PotionEffect(MobEffects.field_188423_x, 200, 0, false, false));
            }
         }

      }
   }

   private void giveScanPaper(EntityPlayerMP player, ItemModule.Kind kind) {
      if (this.field_145850_b != null && !this.field_145850_b.field_72995_K) {
         ScanRegistry.ModuleProfile profile = TileEntityRelayController.ScanRegistry.getProfileFor(kind);
         if (profile != null) {
            List<EntityLivingBase> all = this.field_145850_b.func_175644_a(EntityLivingBase.class, (ex) -> true);
            Map<ScanRegistry.Tier, Integer> tierCounts = new LinkedHashMap();
            int parasitesTotal = 0;

            for(ScanRegistry.Tier t : profile.tiers) {
               int c = 0;

               for(EntityLivingBase e : all) {
                  if (e instanceof EntityLiving && t.matches(e)) {
                     ++c;
                  }
               }

               tierCounts.put(t, c);
               parasitesTotal += c;
            }

            int mobTotal = 0;

            for(EntityLivingBase e : all) {
               if (e instanceof EntityLiving) {
                  ++mobTotal;
               }
            }

            int nonParasites = Math.max(0, mobTotal - parasitesTotal);
            String percent = mobTotal == 0 ? "0.0%" : String.format(Locale.ROOT, "%.1f%%", (double)100.0F * (double)parasitesTotal / (double)Math.max(1, mobTotal));
            String ratio;
            if (parasitesTotal == 0 && nonParasites == 0) {
               ratio = "0:0";
            } else {
               int g = gcd(parasitesTotal, nonParasites);
               if (g == 0) {
                  g = 1;
               }

               ratio = parasitesTotal / g + ":" + nonParasites / g;
            }

            int dim = this.field_145850_b.field_73011_w.getDimension();
            ItemStack paper = new ItemStack(Items.field_151121_aF);
            paper.func_151001_c(I18n.func_74838_a("item.srparasites.scan_report.name"));
            List<String> lore = new ArrayList();
            lore.add(TextFormatting.DARK_PURPLE.toString() + I18n.func_74838_a("item.srparasites.scan_report.header"));
            lore.add(" ");
            lore.add(TextFormatting.GRAY.toString() + I18n.func_74837_a("item.srparasites.scan_report.dimension", new Object[]{TextFormatting.GOLD.toString() + dim + TextFormatting.GRAY.toString()}));
            lore.add(TextFormatting.GRAY.toString() + I18n.func_74837_a("item.srparasites.scan_report.total_mobs", new Object[]{TextFormatting.WHITE.toString() + mobTotal + TextFormatting.GRAY.toString()}));
            lore.add(TextFormatting.GRAY.toString() + I18n.func_74837_a("item.srparasites.scan_report.total_parasites", new Object[]{TextFormatting.RED.toString() + parasitesTotal + TextFormatting.GRAY.toString()}));
            lore.add(TextFormatting.GRAY.toString() + I18n.func_74837_a("item.srparasites.scan_report.percent", new Object[]{TextFormatting.YELLOW.toString() + percent + TextFormatting.GRAY.toString()}));
            lore.add(TextFormatting.GRAY.toString() + I18n.func_74837_a("item.srparasites.scan_report.ratio", new Object[]{TextFormatting.AQUA.toString() + ratio + TextFormatting.GRAY.toString()}));
            lore.add(" ");
            lore.add(TextFormatting.DARK_GRAY.toString() + I18n.func_74838_a("item.srparasites.scan_report.tiers"));

            for(Map.Entry<ScanRegistry.Tier, Integer> e : tierCounts.entrySet()) {
               ScanRegistry.Tier t = (ScanRegistry.Tier)e.getKey();
               int c = (Integer)e.getValue();
               String tierId = t.id == null ? "" : t.id.toLowerCase(Locale.ROOT);
               TextFormatting color = TextFormatting.WHITE;
               switch (tierId) {
                  case "inborn":
                     color = TextFormatting.GREEN;
                     break;
                  case "assimilated":
                     color = TextFormatting.AQUA;
                     break;
                  case "assimara":
                     color = TextFormatting.DARK_AQUA;
                     break;
                  case "hijacked":
                     color = TextFormatting.DARK_RED;
                     break;
                  case "feral":
                     color = TextFormatting.RED;
                     break;
                  case "crude":
                     color = TextFormatting.DARK_GRAY;
                     break;
                  case "primitive":
                     color = TextFormatting.GRAY;
                     break;
                  case "adapted":
                     color = TextFormatting.GOLD;
                     break;
                  case "nexus":
                     color = TextFormatting.LIGHT_PURPLE;
                     break;
                  case "deterrent":
                     color = TextFormatting.DARK_PURPLE;
                     break;
                  case "pure":
                     color = TextFormatting.BLUE;
                     break;
                  case "preeminent":
                     color = TextFormatting.DARK_GREEN;
                     break;
                  case "ancient":
                     color = TextFormatting.DARK_PURPLE;
                     break;
                  case "derived":
                     color = TextFormatting.DARK_BLUE;
                     break;
                  default:
                     color = TextFormatting.WHITE;
               }

               String tierDisplay = t.getDisplayName();
               String line = color.toString() + tierDisplay + TextFormatting.GRAY.toString() + " : " + TextFormatting.WHITE.toString() + c;
               lore.add(line);
            }

            NBTTagCompound tag = paper.func_77978_p();
            if (tag == null) {
               tag = new NBTTagCompound();
            }

            NBTTagCompound display = tag.func_74775_l("display");
            NBTTagList loreTag = new NBTTagList();

            for(String line : lore) {
               loreTag.func_74742_a(new NBTTagString(line));
            }

            display.func_74782_a("Lore", loreTag);
            tag.func_74782_a("display", display);
            paper.func_77982_d(tag);
            if (!player.field_71071_by.func_70441_a(paper)) {
               player.func_71019_a(paper, false);
            }

         }
      }
   }

   public boolean hasCapability(Capability<?> capability, @Nullable EnumFacing facing) {
      return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY ? true : super.hasCapability(capability, facing);
   }

   @Nullable
   public <T> T getCapability(Capability<T> capability, @Nullable EnumFacing facing) {
      return (T)(capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY ? CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast(this.itemHandler) : super.getCapability(capability, facing));
   }

   public void func_145843_s() {
      super.func_145843_s();
      this.capsInvalidated = true;
   }

   public void onChunkUnload() {
      super.onChunkUnload();
      this.capsInvalidated = true;
   }

   public void func_145829_t() {
      super.func_145829_t();
   }

   public NBTTagCompound func_189515_b(NBTTagCompound nbt) {
      super.func_189515_b(nbt);
      nbt.func_74757_a("Formed", this.formed);
      nbt.func_74772_a("NextScanTick", this.nextScanTick);
      NBTTagList list = new NBTTagList();

      for(BlockPos p : this.childPositions) {
         if (p != null) {
            list.func_74742_a(NBTUtil.func_186859_a(p));
         }
      }

      nbt.func_74782_a("Children", list);
      nbt.func_74782_a("Inv", this.itemHandler.serializeNBT());
      return nbt;
   }

   public void func_145839_a(NBTTagCompound nbt) {
      super.func_145839_a(nbt);
      this.nextScanTick = nbt.func_74763_f("NextScanTick");
      this.formed = nbt.func_74767_n("Formed");
      this.childPositions.clear();
      if (nbt.func_150297_b("Children", 9)) {
         NBTTagList list = nbt.func_150295_c("Children", 10);

         for(int i = 0; i < list.func_74745_c(); ++i) {
            this.childPositions.add(NBTUtil.func_186861_c(list.func_150305_b(i)));
         }
      }

      if (nbt.func_150297_b("Inv", 10)) {
         this.itemHandler.deserializeNBT(nbt.func_74775_l("Inv"));
      }

   }

   public void onLoad() {
      if (this.field_145850_b != null) {
         if (!this.field_145850_b.field_72995_K) {
            this.relinkChildrenToMe();
            if (this.nextScanTick < 0L) {
               this.nextScanTick = 0L;
               this.func_70296_d();
            }

            IBlockState s = this.field_145850_b.func_180495_p(this.field_174879_c);
            this.field_145850_b.func_184138_a(this.field_174879_c, s, s, 3);
         }

      }
   }

   public NBTTagCompound func_189517_E_() {
      return this.func_189515_b(new NBTTagCompound());
   }

   public SPacketUpdateTileEntity func_189518_D_() {
      NBTTagCompound tag = new NBTTagCompound();
      this.func_189515_b(tag);
      return new SPacketUpdateTileEntity(this.func_174877_v(), 0, tag);
   }

   public void onDataPacket(NetworkManager net, SPacketUpdateTileEntity pkt) {
      this.func_145839_a(pkt.func_148857_g());
      if (this.field_145850_b != null) {
         this.field_145850_b.func_175704_b(this.field_174879_c, this.field_174879_c);
      }

   }

   public void dismantle() {
      if (this.field_145850_b != null && !this.field_145850_b.field_72995_K) {
         if (!this.dismantling) {
            this.dismantling = true;

            try {
               List<BlockPos> targets = new ArrayList(this.childPositions);
               if (targets.isEmpty()) {
                  targets = this.findChildrenByScan();
               }

               this.formed = false;
               this.dropContents();

               for(BlockPos p : targets) {
                  if (p != null && this.field_145850_b.func_175667_e(p) && this.field_145850_b.func_180495_p(p).func_177230_c() == SRPBlocks.NODE_RELAY) {
                     this.field_145850_b.func_175698_g(p);
                  }
               }

               this.childPositions.clear();
               this.func_70296_d();
               if (this.field_145850_b.func_175667_e(this.func_174877_v()) && this.field_145850_b.func_180495_p(this.func_174877_v()).func_177230_c() == SRPBlocks.RELAY_CONTROLLER) {
                  this.field_145850_b.func_175655_b(this.func_174877_v(), true);
               }
            } finally {
               this.dismantling = false;
            }

         }
      }
   }

   private void relinkChildrenToMe() {
      if (this.field_145850_b != null && !this.field_145850_b.field_72995_K) {
         for(BlockPos p : this.childPositions) {
            if (p != null && this.field_145850_b.func_175667_e(p)) {
               TileEntity te = this.field_145850_b.func_175625_s(p);
               if (te instanceof TileEntityNodeRelay) {
                  ((TileEntityNodeRelay)te).setControllerPos(this.func_174877_v());
               }
            }
         }

      }
   }

   private List<BlockPos> findChildrenByScan() {
      List<BlockPos> found = new ArrayList();
      if (this.field_145850_b == null) {
         return found;
      } else {
         BlockPos origin = this.func_174877_v();

         for(int dx = -8; dx <= 8; ++dx) {
            for(int dy = -8; dy <= 8; ++dy) {
               for(int dz = -8; dz <= 8; ++dz) {
                  BlockPos p = origin.func_177982_a(dx, dy, dz);
                  if (!p.equals(origin) && this.field_145850_b.func_175667_e(p) && this.field_145850_b.func_180495_p(p).func_177230_c() == SRPBlocks.NODE_RELAY) {
                     found.add(p);
                  }
               }
            }
         }

         return found;
      }
   }

   public boolean performScan(EntityPlayerMP player) {
      if (this.field_145850_b != null && !this.field_145850_b.field_72995_K) {
         if (!this.formed) {
            player.func_145747_a(new TextComponentTranslation("chat.srparasites.relay.not_formed", new Object[0]));
            return false;
         } else {
            ItemStack stack = this.itemHandler.getStackInSlot(0);
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemModule) {
               ItemModule.Kind kind = ((ItemModule)stack.func_77973_b()).getKind(stack);
               if (kind == ItemModule.Kind.VECTORS) {
                  if (!SRPConfigWorld.originActivated) {
                     player.func_145747_a(new TextComponentTranslation("chat.srparasites.vectors.not_activated", new Object[0]));
                     return false;
                  }
               } else if (kind != ItemModule.Kind.PHASE && kind != ItemModule.Kind.DISLODGEMENT) {
                  ScanRegistry.ModuleProfile profile = TileEntityRelayController.ScanRegistry.getProfileFor(kind);
                  if (profile == null || profile.tiers.isEmpty()) {
                     player.func_145747_a(new TextComponentTranslation("chat.srparasites.relay.no_profile", new Object[]{kind.name()}));
                     return false;
                  }
               }

               if (this.scanPending) {
                  player.func_145747_a(new TextComponentTranslation("chat.srparasites.relay.scan_busy", new Object[0]));
                  return false;
               } else {
                  this.scanPending = true;
                  this.scanTicks = 110;
                  this.scanPlayer = player.func_110124_au();
                  this.scanKind = kind;
                  this.field_145850_b.func_184133_a((EntityPlayer)null, this.field_174879_c, SRPSounds.RELAY_ACTIVATE, SoundCategory.BLOCKS, 1.0F, 1.0F);
                  player.func_145747_a(new TextComponentTranslation("chat.srparasites.relay.scan_started", new Object[0]));
                  this.startCooldown();
                  this.func_70296_d();
                  return true;
               }
            } else {
               player.func_145747_a(new TextComponentTranslation("chat.srparasites.relay.insert_module", new Object[0]));
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private void giveVectorPaper(EntityPlayerMP player) {
      if (this.field_145850_b != null && !this.field_145850_b.field_72995_K) {
         if (!SRPConfigWorld.originActivated) {
            player.func_145747_a(new TextComponentTranslation("chat.srparasites.vectors.disabled", new Object[0]));
         } else {
            SRPWorldData data = SRPWorldData.get(this.field_145850_b);
            if (data != null) {
               ArrayList<Integer> xs = data.getorigins("x");
               ArrayList<Integer> ys = data.getorigins("y");
               ArrayList<Integer> zs = data.getorigins("z");
               ArrayList<Integer> rs = data.getorigins("a");
               ArrayList<Integer> hs = data.getorigins("h");
               int n = Integer.MAX_VALUE;
               if (xs != null) {
                  n = Math.min(n, xs.size());
               }

               if (ys != null) {
                  n = Math.min(n, ys.size());
               }

               if (zs != null) {
                  n = Math.min(n, zs.size());
               }

               if (rs != null) {
                  n = Math.min(n, rs.size());
               }

               if (hs != null) {
                  n = Math.min(n, hs.size());
               }

               if (n == Integer.MAX_VALUE) {
                  n = 0;
               }

               int day = (int)(this.field_145850_b.func_72820_D() / 24000L);
               int cx = player.func_180425_c().func_177958_n();
               int cz = player.func_180425_c().func_177952_p();
               int total = n <= 0 ? 1 : n;
               if (n <= 0) {
                  ItemStack mapPaper = new ItemStack(SRPItems.VECTOR_MAP);
                  NBTTagCompound t = ItemVectorMapReport.getOrCreate(mapPaper);
                  int printDay = (int)(this.field_145850_b.func_72820_D() / 24000L);
                  int printTime = (int)(this.field_145850_b.func_72820_D() % 24000L);
                  t.func_74768_a("PrintDay", printDay);
                  t.func_74768_a("PrintTime", printTime);
                  t.func_74768_a("CenterX", cx);
                  t.func_74768_a("CenterZ", cz);
                  t.func_74768_a("VectorX", cx);
                  t.func_74768_a("VectorZ", cz);
                  t.func_74768_a("Radius", 0);
                  t.func_74768_a("Day", day);
                  t.func_74768_a("Index", 1);
                  t.func_74768_a("Total", total);
                  if (!player.field_71071_by.func_70441_a(mapPaper)) {
                     player.func_71019_a(mapPaper, false);
                  }
               } else {
                  for(int i = 0; i < n; ++i) {
                     ItemStack mapPaper = new ItemStack(SRPItems.VECTOR_MAP);
                     NBTTagCompound t = ItemVectorMapReport.getOrCreate(mapPaper);
                     int printDay = (int)(this.field_145850_b.func_72820_D() / 24000L);
                     int printTime = (int)(this.field_145850_b.func_72820_D() % 24000L);
                     t.func_74768_a("PrintDay", printDay);
                     t.func_74768_a("PrintTime", printTime);
                     t.func_74768_a("CenterX", cx);
                     t.func_74768_a("CenterZ", cz);
                     t.func_74768_a("VectorX", (Integer)xs.get(i));
                     t.func_74768_a("VectorZ", (Integer)zs.get(i));
                     t.func_74768_a("Radius", (Integer)rs.get(i));
                     t.func_74768_a("Day", day);
                     t.func_74768_a("Index", i + 1);
                     t.func_74768_a("Total", total);
                     if (!player.field_71071_by.func_70441_a(mapPaper)) {
                        player.func_71019_a(mapPaper, false);
                     }
                  }
               }

            }
         }
      }
   }

   private void givePhasePaper(EntityPlayerMP player) {
      if (this.field_145850_b != null && !this.field_145850_b.field_72995_K) {
         List<Entity> serverList = this.field_145850_b.field_72996_f;
         int parasiteCount = 0;
         int cothCount = 0;
         int totalMobCount = 0;

         for(int i = 0; i < serverList.size(); ++i) {
            Entity ent = (Entity)serverList.get(i);
            if (ent instanceof EntityLivingBase && !(ent instanceof EntityPlayer)) {
               ++totalMobCount;
            }

            if (ent instanceof EntityParasiteBase) {
               if (ent instanceof EntityCanHaveBodies) {
                  EntityCanHaveBodies bodies = (EntityCanHaveBodies)ent;
                  if (bodies.getBodyNumber() == 0) {
                     ++parasiteCount;
                  }
               } else {
                  ++parasiteCount;
               }
            }
         }

         for(int i = 0; i < serverList.size(); ++i) {
            Entity ent = (Entity)serverList.get(i);
            if (ent instanceof EntityLivingBase && !(ent instanceof EntityParasiteBase) && ((EntityLivingBase)ent).func_70644_a(SRPPotions.COTH_E)) {
               ++cothCount;
            }
         }

         int dim = this.field_145850_b.field_73011_w.getDimension();
         SRPSaveData data = SRPSaveData.get(this.field_145850_b, 59);
         int players = this.field_145850_b.field_73010_i.size();
         players *= SRPConfig.worldMobCapPlusPlayer;
         int phase = data.getEvolutionPhase(dim);
         int totalPoints = data.getTotalKills(dim);
         int nextPoints = SRPCommandEvolution.getNeededPoints((byte)(phase + 1));
         double progress = nextPoints <= 0 ? (double)0.0F : (double)totalPoints / (double)nextPoints * (double)100.0F;
         String progStr = String.format(Locale.ROOT, "%.1f", progress);
         ItemStack report = new ItemStack(SRPItems.phase_report);
         NBTTagCompound tag = ItemPhaseReport.getOrCreate(report);
         long worldTime = this.field_145850_b.func_72820_D();
         int day = (int)(worldTime / 24000L);
         int time = (int)(worldTime % 24000L);
         tag.func_74768_a("PrintDay", day);
         tag.func_74768_a("PrintTime", time);
         tag.func_74768_a("PhaseDimension", dim);
         tag.func_74768_a("PhaseValue", phase);
         tag.func_74768_a("PhaseTotalPoints", totalPoints);
         tag.func_74768_a("PhasePointsNext", nextPoints);
         tag.func_74778_a("PhaseProgress", progStr);
         tag.func_74768_a("PhaseCooldown", data.getCooldown(this.field_145850_b, dim));
         tag.func_74757_a("PhaseCanGain", data.getCanGain(dim));
         tag.func_74757_a("PhaseCanLoss", data.getCanLoss(dim));
         tag.func_74768_a("PhaseMobcap", SRPConfig.worldMobCap + players);
         tag.func_74768_a("PhaseGeneration", data.getGeneration(dim));
         tag.func_74768_a("PhaseGenTicks", data.getGenerationNeededTime(this.field_145850_b, dim));
         tag.func_74768_a("PhaseParasiteCount", parasiteCount);
         tag.func_74768_a("PhaseCothCount", cothCount);
         tag.func_74768_a("PhaseTotalMobs", totalMobCount);
         report.func_77982_d(tag);
         if (!player.field_71071_by.func_70441_a(report)) {
            player.func_71019_a(report, false);
         }

      }
   }

   private static int gcd(int a, int b) {
      a = Math.abs(a);

      int t;
      for(int var4 = Math.abs(b); var4 != 0; var4 = t) {
         t = a % var4;
         a = var4;
      }

      return a == 0 ? 1 : a;
   }

   private void giveDislodgementPaper(EntityPlayerMP player) {
      if (this.field_145850_b != null && !this.field_145850_b.field_72995_K) {
         int dim = this.field_145850_b.field_73011_w.getDimension();
         SRPSaveData data = SRPSaveData.get(this.field_145850_b, 59);
         String raw = data.getCurrentCodeU(dim);
         String code = "";
         if (raw != null && !raw.trim().isEmpty()) {
            String[] vals = raw.split(";");
            StringBuilder sb = new StringBuilder();

            for(int i = 0; i < vals.length; ++i) {
               int v = 0;

               try {
                  v = Integer.parseInt(vals[i].trim());
               } catch (Throwable var11) {
                  v = 0;
               }

               if (v != 0) {
                  int timeSec = data.getCurrentCodeDuration(dim, i);
                  if (sb.length() > 0) {
                     sb.append(";");
                  }

                  sb.append(dim).append(";").append(i).append(";").append(v).append(";").append(timeSec);
               }
            }

            code = sb.toString();
         }

         ItemStack report = new ItemStack(SRPItems.DISLODGEMENT_REPORT);
         NBTTagCompound t = ItemDislodgementReport.getOrCreate(report);
         t.func_74778_a("DislodgementCode", code);
         int day = (int)(this.field_145850_b.func_72820_D() / 24000L);
         int time = (int)(this.field_145850_b.func_72820_D() % 24000L);
         t.func_74768_a("PrintDay", day);
         t.func_74768_a("PrintTime", time);
         if (!player.field_71071_by.func_70441_a(report)) {
            player.func_71019_a(report, false);
         }

      }
   }

   public static final class ScanRegistry {
      private static boolean INIT = false;
      private static final Map<String, Tier> TIERS = new LinkedHashMap();
      private static final Map<ItemModule.Kind, ModuleProfile> MODULES = new EnumMap(ItemModule.Kind.class);

      static void ensureInit() {
         if (!INIT) {
            INIT = true;
            Tier INBORN = tier("INBORN");
            Tier ASSIMILATED = tier("ASSIMILATED");
            Tier HIJACKED = tier("HIJACKED");
            Tier FERAL = tier("FERAL");
            Tier CRUDE = tier("CRUDE");
            Tier PRIMITIVE = tier("PRIMITIVE");
            Tier ADAPTED = tier("ADAPTED");
            Tier NEXUS = tier("NEXUS");
            Tier DETERRENT = tier("DETERRENT");
            Tier PURE = tier("PURE");
            Tier PREEMINENT = tier("PREEMINENT");
            Tier ANCIENT = tier("ANCIENT");
            Tier ASSIMARA = tier("ASSIMARA");
            Tier DERIVED = tier("DERIVED");
            String MOD = "srparasites";
            Function<String, ResourceLocation> rl = (path) -> new ResourceLocation("srparasites", path);
            ASSIMILATED.addIds((ResourceLocation)rl.apply("sim_bigspider"), (ResourceLocation)rl.apply("sim_squid"), (ResourceLocation)rl.apply("sim_human"), (ResourceLocation)rl.apply("sim_cow"), (ResourceLocation)rl.apply("sim_sheep"), (ResourceLocation)rl.apply("sim_wolf"), (ResourceLocation)rl.apply("sim_pig"), (ResourceLocation)rl.apply("sim_villager"), (ResourceLocation)rl.apply("sim_adventurer"), (ResourceLocation)rl.apply("sim_horse"), (ResourceLocation)rl.apply("sim_bear"), (ResourceLocation)rl.apply("sim_enderman"), (ResourceLocation)rl.apply("sim_dragone"), (ResourceLocation)rl.apply("sim_sheephead"), (ResourceLocation)rl.apply("sim_wolfhead"), (ResourceLocation)rl.apply("sim_cowhead"), (ResourceLocation)rl.apply("sim_pighead"), (ResourceLocation)rl.apply("sim_villagerhead"), (ResourceLocation)rl.apply("sim_horsehead"), (ResourceLocation)rl.apply("sim_humanhead"), (ResourceLocation)rl.apply("sim_endermanhead"), (ResourceLocation)rl.apply("sim_dragonehead"), (ResourceLocation)rl.apply("sim_adventurerhead"));
            ASSIMARA.addIds((ResourceLocation)rl.apply("mar_enderman"), (ResourceLocation)rl.apply("mar_cow"), (ResourceLocation)rl.apply("mar_villager"), (ResourceLocation)rl.apply("mar_human"), (ResourceLocation)rl.apply("mar_sheep"), (ResourceLocation)rl.apply("mar_bear"));
            DERIVED.addIds((ResourceLocation)rl.apply("draconite"), (ResourceLocation)rl.apply("kirin"));
            FERAL.addIds((ResourceLocation)rl.apply("fer_bear"), (ResourceLocation)rl.apply("fer_cow"), (ResourceLocation)rl.apply("fer_enderman"), (ResourceLocation)rl.apply("fer_horse"), (ResourceLocation)rl.apply("fer_human"), (ResourceLocation)rl.apply("fer_pig"), (ResourceLocation)rl.apply("fer_sheep"), (ResourceLocation)rl.apply("fer_villager"), (ResourceLocation)rl.apply("fer_wolf"));
            HIJACKED.addIds((ResourceLocation)rl.apply("hi_blaze"), (ResourceLocation)rl.apply("hi_golem"), (ResourceLocation)rl.apply("hi_skeleton"));
            INBORN.addIds((ResourceLocation)rl.apply("carrier_heavy"), (ResourceLocation)rl.apply("carrier_light"), (ResourceLocation)rl.apply("buglin"), (ResourceLocation)rl.apply("carrier_flying"), (ResourceLocation)rl.apply("rupter"), (ResourceLocation)rl.apply("movingflesh"), (ResourceLocation)rl.apply("worker"), (ResourceLocation)rl.apply("mangler"), (ResourceLocation)rl.apply("gnat"), (ResourceLocation)rl.apply("lice"));
            DETERRENT.addIds((ResourceLocation)rl.apply("kyphosis"), (ResourceLocation)rl.apply("sentry"), (ResourceLocation)rl.apply("seizer"), (ResourceLocation)rl.apply("worm"));
            NEXUS.addIds((ResourceLocation)rl.apply("beckon_si"), (ResourceLocation)rl.apply("beckon_sii"), (ResourceLocation)rl.apply("beckon_siii"), (ResourceLocation)rl.apply("beckon_siv"), (ResourceLocation)rl.apply("dispatcherten"), (ResourceLocation)rl.apply("dispatcher_si"), (ResourceLocation)rl.apply("dispatcher_sii"), (ResourceLocation)rl.apply("dispatcher_siii"), (ResourceLocation)rl.apply("dispatcher_siv"), (ResourceLocation)rl.apply("rooterball"), (ResourceLocation)rl.apply("rooter_si"), (ResourceLocation)rl.apply("rooter_sii"), (ResourceLocation)rl.apply("rooter_siii"), (ResourceLocation)rl.apply("rooter_siv"));
            CRUDE.addIds((ResourceLocation)rl.apply("incompleteform_small"), (ResourceLocation)rl.apply("incompleteform_medium"), (ResourceLocation)rl.apply("host"), (ResourceLocation)rl.apply("hostii"), (ResourceLocation)rl.apply("heed"), (ResourceLocation)rl.apply("crux"), (ResourceLocation)rl.apply("crux_incomplete"), (ResourceLocation)rl.apply("thrall"), (ResourceLocation)rl.apply("dredge"), (ResourceLocation)rl.apply("airscrew"), (ResourceLocation)rl.apply("carrier_worm"));
            PRIMITIVE.addIds((ResourceLocation)rl.apply("pri_longarms"), (ResourceLocation)rl.apply("pri_manducater"), (ResourceLocation)rl.apply("pri_reeker"), (ResourceLocation)rl.apply("pri_yelloweye"), (ResourceLocation)rl.apply("pri_summoner"), (ResourceLocation)rl.apply("pri_bolster"), (ResourceLocation)rl.apply("pri_tozoon"), (ResourceLocation)rl.apply("pri_arachnida"), (ResourceLocation)rl.apply("pri_devourer"), (ResourceLocation)rl.apply("pri_vermin"), (ResourceLocation)rl.apply("pri_viscera"), (ResourceLocation)rl.apply("pri_burrower"));
            ADAPTED.addIds((ResourceLocation)rl.apply("ada_longarms"), (ResourceLocation)rl.apply("ada_manducater"), (ResourceLocation)rl.apply("ada_reeker"), (ResourceLocation)rl.apply("ada_yelloweye"), (ResourceLocation)rl.apply("ada_summoner"), (ResourceLocation)rl.apply("ada_bolster"), (ResourceLocation)rl.apply("ada_tozoon"), (ResourceLocation)rl.apply("ada_arachnida"), (ResourceLocation)rl.apply("ada_devourer"), (ResourceLocation)rl.apply("ada_vermin"), (ResourceLocation)rl.apply("ada_viscera"), (ResourceLocation)rl.apply("ada_burrower"));
            PURE.addIds((ResourceLocation)rl.apply("overseer"), (ResourceLocation)rl.apply("vigilante"), (ResourceLocation)rl.apply("warden"), (ResourceLocation)rl.apply("bomber_light"), (ResourceLocation)rl.apply("marauder"), (ResourceLocation)rl.apply("monarch"), (ResourceLocation)rl.apply("grunt"));
            PREEMINENT.addIds((ResourceLocation)rl.apply("bomber_heavy"), (ResourceLocation)rl.apply("wraith"), (ResourceLocation)rl.apply("bogle"), (ResourceLocation)rl.apply("haunter"), (ResourceLocation)rl.apply("carrier_colony"), (ResourceLocation)rl.apply("succor"), (ResourceLocation)rl.apply("seeker"), (ResourceLocation)rl.apply("architect"));
            ANCIENT.addIds((ResourceLocation)rl.apply("anc_dreadnaut"), (ResourceLocation)rl.apply("anc_overlord"), (ResourceLocation)rl.apply("anc_pod"), (ResourceLocation)rl.apply("anc_dreadnaut_ten"));
            map(ItemModule.Kind.INBORN, profile("Inborn").add(INBORN));
            map(ItemModule.Kind.ASSIMILATED, profile("Assimilated").add(ASSIMILATED));
            map(ItemModule.Kind.HIJACKED, profile("Hijacked").add(HIJACKED));
            map(ItemModule.Kind.FERAL, profile("Feral").add(FERAL));
            map(ItemModule.Kind.CRUDE, profile("Crude").add(CRUDE));
            map(ItemModule.Kind.PRIMITIVE, profile("Primitive").add(PRIMITIVE));
            map(ItemModule.Kind.ADAPTED, profile("Adapted").add(ADAPTED));
            map(ItemModule.Kind.NEXUS, profile("Nexus").add(NEXUS));
            map(ItemModule.Kind.DETERRENT, profile("Deterrent").add(DETERRENT));
            map(ItemModule.Kind.PURE, profile("Pure").add(PURE));
            map(ItemModule.Kind.PREEMINENT, profile("Preeminent").add(PREEMINENT));
            map(ItemModule.Kind.ANCIENT, profile("Ancient").add(ANCIENT));
            map(ItemModule.Kind.ASSIMARA, profile("Assimara").add(ASSIMARA));
            map(ItemModule.Kind.DERIVED, profile("Derived").add(DERIVED));
            map(ItemModule.Kind.DESMOID, profile("Desmoid").add(INBORN, ASSIMARA, ASSIMILATED, HIJACKED));
            map(ItemModule.Kind.ESCHAR, profile("Eschar").add(FERAL, CRUDE, PRIMITIVE));
            map(ItemModule.Kind.RESISTANCE, profile("Resistance").add(ADAPTED, NEXUS, DETERRENT));
            map(ItemModule.Kind.IDEAL, profile("Ideal").add(PURE, PREEMINENT, DERIVED, ANCIENT));
            map(ItemModule.Kind.ORIGIN, profile("Origin").add(INBORN, ASSIMARA, ASSIMILATED, HIJACKED, FERAL, CRUDE, PRIMITIVE, ADAPTED, NEXUS, DETERRENT, PURE, PREEMINENT, DERIVED, ANCIENT));
         }
      }

      private static Tier tier(String id) {
         Tier t = new Tier(id);
         TIERS.put(id, t);
         return t;
      }

      private static ModuleProfile profile(String name) {
         return new ModuleProfile(name);
      }

      private static void map(ItemModule.Kind kind, ModuleProfile mp) {
         MODULES.put(kind, mp);
      }

      @Nullable
      public static ModuleProfile getProfileFor(ItemModule.Kind kind) {
         ensureInit();
         return (ModuleProfile)MODULES.get(kind);
      }

      public static Collection<Tier> getAllTiers() {
         ensureInit();
         return Collections.unmodifiableCollection(TIERS.values());
      }

      public static final class Tier {
         public final String id;
         private final Set<ResourceLocation> entityIds = new LinkedHashSet();
         final String langKey;
         final Set<ResourceLocation> ids = new LinkedHashSet();

         Tier(String id) {
            this.id = id;
            this.langKey = "tier.srparasites." + id.toLowerCase(Locale.ROOT);
         }

         public String getDisplayName() {
            return I18n.func_74838_a(this.langKey);
         }

         void addIds(ResourceLocation... rs) {
            Collections.addAll(this.ids, rs);
            Collections.addAll(this.entityIds, rs);
         }

         boolean matches(EntityLivingBase e) {
            ResourceLocation key = EntityList.func_191301_a(e);
            return key != null && this.ids.contains(key);
         }

         public Set<ResourceLocation> getEntityIds() {
            return Collections.unmodifiableSet(this.entityIds);
         }

         public String getIdLower() {
            return this.id == null ? "" : this.id.toLowerCase(Locale.ROOT);
         }
      }

      public static final class ModuleProfile {
         public final String name;
         public final LinkedHashSet<Tier> tiers = new LinkedHashSet();

         ModuleProfile(String name) {
            this.name = name;
         }

         ModuleProfile add(Tier... ts) {
            Collections.addAll(this.tiers, ts);
            return this;
         }
      }
   }
}
