package com.dhanantry.scapeandrunparasites.util.config;

import com.dhanantry.scapeandrunparasites.SRPMain;
import com.dhanantry.scapeandrunparasites.proxy.CommonProxy;
import java.io.File;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.Level;

public class SRPConfigSystems {
   private static final String CATEGORY_GENERAL_SISTEMS = "configuration_systems";
   private static final String REINFORCEMENT_CATEGORY = "reinforcement_system";
   public static double hijackedArmorFireMult = (double)5.5F;
   public static int relayScannerCooldownSeconds = 20;
   public static boolean relayScannerDebugGlow = false;
   public static boolean debugSpawner = false;
   public static boolean debugEvolutionPointsCsv = false;
   public static boolean debugEvolutionPointsConsole = true;
   public static boolean debugEvolutionPointsCallerTrace = false;
   public static boolean guiDistortionEnabled = true;
   public static boolean guiDistortionAffectsWorldText = false;
   public static boolean guiDistortionAffectsItemTooltips = true;
   public static boolean guiDistortionAffectsChat = true;
   public static boolean guiDistortionAffectsSigns = true;
   public static boolean guiDistortionAffectsPotionHud = true;
   public static boolean guiDistortionAffectsItemHighlight = true;
   public static boolean guiDistortionAffectsSubtitles = true;
   public static int guiDistortionRange = 100;
   public static String[] guiDistortionMobList = new String[]{"srparasites:kirin", "srparasites:draconite"};
   public static boolean rsEnabled = true;
   public static boolean rsSounds = true;
   public static float rschance = 0.07F;
   public static boolean rsBlockI = true;
   public static float rsBlockIMaxH = 4.5F;
   public static boolean rsPlayer = false;
   public static int rsBlockLight = 16;
   public static int rsCooldown = 2;
   public static int rsVenkrolChance = 5000;
   public static boolean rsIgnoreCooldownAtSpawn = true;
   public static String optionalBlockDirt = "minecraft:gravel:0";
   public static String optionalBlockRubble = "minecraft:mossy_cobblestone:0";
   public static String[] blockBList = new String[0];
   public static boolean blockBListWhite = false;
   public static float rsBlockParticleS = 0.05F;
   public static float rsBlockParticleF = 0.05F;
   public static String[] maximumStageList = new String[]{"1;3"};
   public static boolean rsSky = false;
   public static boolean rsSkyResidue = false;
   public static int rsResidueY = 0;
   public static double rsVenkrolEmpty = 0.05;
   public static int rsBlockRevertStage = 1;
   private static final String MERGE_CATEGORY = "merge_System";
   public static boolean mergeRandom = true;
   public static double mergeHealth = (double)0.5F;
   public static String[] mergeMobTable = new String[]{"srparasites:pri_summoner;0", "srparasites:pri_longarms;0", "srparasites:pri_reeker;0", "srparasites:pri_manducater;0", "srparasites:pri_bolster;0", "srparasites:pri_yelloweye;0", "srparasites:pri_arachnida;0", "srparasites:pri_vermin;0", "srparasites:pri_tozoon;0"};
   public static String[] mergeInfValues = new String[]{"srparasites:sim_human;1", "srparasites:sim_cow;1", "srparasites:sim_sheep;1", "srparasites:sim_wolf;1", "srparasites:sim_pig;1", "srparasites:sim_villager;1", "srparasites:sim_enderman;1", "srparasites:sim_bear;2", "srparasites:sim_horse;1"};
   private static final String STATUSEFFECTS_CATEGORY = "status_effects";
   public static boolean fearActive = true;
   public static boolean fearUnfair = true;
   public static float fearBlockChance = 0.0F;
   public static float fearItemChance = 0.0F;
   public static float fearInvChance = 0.0F;
   public static String[] fearItemBlackList = new String[0];
   public static boolean fearItemBlackListWhite = false;
   public static float fearFallDamage = 1.5F;
   public static float fearAirDamage = 1.5F;
   public static boolean cothActive = true;
   public static boolean cothPlayer = true;
   public static boolean cothLootDisable = true;
   public static int cothAura = 3;
   public static float cothConvert = 0.3F;
   public static float cothInfected = 0.1F;
   public static float cothHijacked = 0.05F;
   public static float cothFeral = 0.2F;
   public static float cothCrude = 0.4F;
   public static float cothPrimitive = 0.5F;
   public static float cothAdapted = 0.6F;
   public static float cothPure = 0.8F;
   public static float cothUnhide = 0.3F;
   public static boolean COTHPopping = false;
   public static String[] COTHVictimParasite = new String[]{"minecraft:pig;srparasites:sim_pig", "minecraft:sheep;srparasites:sim_sheep", "minecraft:cow;srparasites:sim_cow", "minecraft:wolf;srparasites:sim_wolf", "minecraft:horse;srparasites:sim_horse", "minecraft:zombie;srparasites:sim_human", "minecraft:husk;srparasites:sim_human", "minecraft:zombie_villager;srparasites:sim_villager", "minecraft:villager;srparasites:sim_villager", "minecraft:polar_bear;srparasites:sim_bear", "minecraft:enderman;srparasites:sim_enderman", "minecraft:squid;srparasites:sim_squid", "wyrmsofnyrus:creepedhumanoid;srparasites:sim_human", "wyrmsofnyrus:creepedbiter;srparasites:sim_cow", "wyrmsofnyrus:crawler;srparasites:sim_bigspider", "wyrmsofnyrus:minos;srparasites:sim_cow", "wyrmsofnyrus:prime;srparasites:crux"};
   public static float hijackHealth = 0.5F;
   public static String[] HIJACKVictimParasite = new String[]{"minecraft:villager_golem;srparasites:hi_golem", "minecraft:blaze;srparasites:hi_blaze", "minecraft:skeleton;srparasites:hi_skeleton"};
   public static String[] COTHItemPrevent = new String[]{"minecraft:golden_apple;0.1;300", "minecraft:golden_carrot;0.03;150"};
   public static String[] COTHImmuneList = new String[]{"minecraft:villager_golem", "minecraft:vex", "minecraft:creeper", "minecraft:slime", "minecraft:blaze", "minecraft:guardian", "minecraft:elder_guardian", "minecraft:stray", "minecraft:skeleton", "minecraft:skeleton_horse", "minecraft:wither_skeleton", "minecraft:magma_cube", "minecraft:ghast", "minecraft:shulker", "minecraft:snowman", "wyrmsofnyrus", "srrevenants"};
   public static boolean COTHImmuneListWhite = false;
   public static float bleedingDamage = 0.06F;
   public static float bleedingDamageCap = 100.0F;
   public static int corroValue = 3;
   public static double corrNot = 0.1;
   public static boolean viralEnable = true;
   public static float viralAmount = 0.5F;
   public static boolean rageEnable = true;
   public static double rageDamage = 0.1;
   public static double rageSpeed = 0.1;
   public static float needlerDamage = 0.4F;
   public static int needlerTerminal = 7;
   public static float needlerMaxDamPlayer = 1.0E9F;
   public static float needlerMaxDamMonster = 1.0E9F;
   public static String[] needlerImmuneList = new String[0];
   public static boolean needlerImmuneListWhite = false;
   public static float pivotDamageRHost = 0.2375F;
   public static float pivotDamageRNotHost = 0.05F;
   public static int pivotPointMultiplier = 2;
   public static float parasiteKillingReduction = 0.15F;
   public static double adapsChance = 0.2;
   public static double parateMuch = (double)0.5F;
   public static float muscleoutDamageOut = 0.09F;
   private static final String EVOLUTION_CATEGORY = "parasite_evolution_phases";
   public static boolean useEvolution = true;
   public static boolean damageStationaryRS = true;
   public static byte evolutionNodeUnlock = 11;
   public static byte evolutionColonyUnlock = 11;
   public static boolean evolutionNoPlayerMultipler = false;
   public static int evolutionPointCap = 10;
   public static byte evolutionCothStopLoot = 2;
   public static byte evolutionSleepDenied = 6;
   public static byte evolutionAssimilatedDehiding = 9;
   public static byte evolutionMudoAttack = 4;
   public static byte evolutionBeckonIgnoreCooldown = 5;
   public static byte evolutionSpawningIgnoreSunlight = 1;
   public static byte evolutionStopFishing = 6;
   public static byte evolutionOneMind = 11;
   public static byte evolutionTotalKill = 9;
   public static byte evolutionFeralNoSim = 7;
   public static byte evolutionNests = 11;
   public static byte evolutionDislodgment = 11;
   public static byte evolutionParasiteAlwaysVariant = 11;
   public static byte evolutionHives = 11;
   public static byte evolutionNoParasiteHealing = 9;
   public static float evolutionNoParasiteHealingValue = 0.5F;
   public static byte evolutionPArasitesWithoutXP = 8;
   public static byte evolutionNoParasiteSpawnDenied = 10;
   public static byte evolutionParasiteStatIncrease = 10;
   public static float evolutionParasiteStatIncreaseValue = 0.07F;
   public static int valueKill = 1;
   public static int valueCOTH = 6;
   public static int valueBlock = 6;
   public static int valueMerge = 9;
   public static int valueEvolutionDespawn = 100;
   public static int valueLossBlockStain = 2;
   public static int valueLossBlockTrunk = 3;
   public static int valueLossBlockRubble = 4;
   public static String[] evolutionDimStart = new String[]{"-1;-1;50", "0;0;0", "1;-1;100", "270;-1;300"};
   public static boolean evolutionDimGainInverted = false;
   public static int[] evolutionDimGain = new int[0];
   public static boolean evolutionDimLossInverted = false;
   public static int[] evolutionDimLoss = new int[0];
   public static String[] evolutionParasiteLock = new String[]{"1;3;64", "-1;7;309", "1;7;67", "1;3;59", "1;4;94"};
   public static String evolutionParasiteLockMessage = "...";
   public static int[] blackListedDimensionsEPP = new int[]{0, 1, -1};
   public static int phaseOriginMinusOne = 1;
   public static boolean phaseLightlessMinusOne = true;
   public static double phaseOriginMinusOnePenalty = 0.01;
   public static int phaseVectorMultBonusMinusOne = 10;
   public static String[] phaseSpawnEntryMinusne = new String[]{"srparasites:rupter;3;6;30", "srparasites:sim_squid;1;2;15", "srparasites:sim_bigspider;3;5;25", "srparasites:sim_human;3;5;25", "srparasites:sim_cow;3;5;25", "srparasites:sim_sheep;3;5;25", "srparasites:sim_wolf;3;5;25", "srparasites:sim_pig;3;5;25", "srparasites:sim_villager;3;5;25", "srparasites:sim_adventurer;3;5;25", "srparasites:sim_horse;3;5;25", "srparasites:sim_bear;3;5;25", "srparasites:sim_enderman;1;1;1", "srparasites:host;1;2;5", "srparasites:heed;1;2;5", "srparasites:pri_devourer;1;2;1", "srparasites:pri_longarms;2;3;5", "srparasites:pri_manducater;2;3;5", "srparasites:pri_reeker;2;3;5", "srparasites:pri_yelloweye;2;3;5", "srparasites:pri_summoner;2;3;5", "srparasites:pri_bolster;2;3;5", "srparasites:pri_arachnida;2;3;5", "srparasites:thrall;3;5;25"};
   public static int phaseOriginZero = 1;
   public static int phaseVectorMultBonusZero = 1;
   public static int phaseVectorPointCapZero = 100;
   public static String phaseWarningZero = "ZERO";
   public static int sleepPenaltyZero = 3;
   public static byte phaseMaxParasiteIDZero = 5;
   public static byte phaseCancelParasiteIDZero = 0;
   public static int phaseScentBonusZero = -200;
   public static byte phaseScentReactionZero = 11;
   public static String[] phaseSpawnEntryZero = new String[]{"srparasites:buglin;2;6;30"};
   public static int phaseOriginOne = 2;
   public static double phaseOriginBonusHealthOne = 0.01;
   public static double phaseOriginBonusSizeOne = 0.005;
   public static byte[] disloPhaseOne = new byte[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25};
   public static double phaseDisloDurationOne = (double)1.0F;
   public static double phaseDisloCooldownOne = (double)4.0F;
   public static double phaseDisloPointCostOne = (double)1.0F;
   public static double phaseDisloMoreValueOne = (double)1.0F;
   public static int oneLevelDeploy = 1;
   public static int phaseVectorMultBonusOne = 3;
   public static int phaseKillsOne = 800;
   public static int phaseVectorPointCapOne = 200;
   public static byte phaseMaxParasiteIDOne = 11;
   public static byte phaseCancelParasiteIDOne = 0;
   public static double phaseKillCountPlusOne = (double)0.0F;
   public static double reinforcementSystemChanceOne = (double)0.0F;
   public static double beckonStageIGrowPenaltyOne = (double)1.0F;
   public static double beckonStageIIGrowPenaltyOne = (double)1.0F;
   public static double beckonStageIIIGrowPenaltyOne = (double)1.0F;
   public static double mobSpawningCOTHChanceOne = (double)0.0F;
   public static double cropGrowStunnedOne = (double)0.0F;
   public static int luredValueOne = 10;
   public static int luredValueOneCool = 10;
   public static String phaseWarningOne = "One";
   public static int sleepPenaltyOne = 10;
   public static int phaseScentBonusOne = 5;
   public static byte phaseScentReactionOne = 10;
   public static int phaseDelayTicksOne = 4000;
   public static int phaseResidueOne = 0;
   public static String[] phaseSpawnEntryOne = new String[]{"srparasites:buglin;2;6;30", "srparasites:rupter;3;6;30", "srparasites:carrier_light;1;1;1", "srparasites:worker;1;1;5", "srparasites:architect;1;1;5", "srparasites:bomber_heavy;1;1;1", "srparasites:wraith;1;1;1", "srparasites:bogle;1;1;1", "srparasites:haunter;1;1;1", "srparasites:carrier_colony;1;1;1", "srparasites:kirin;1;1;1", "srparasites:draconite;1;1;1"};
   public static int phaseOriginTwo = 2;
   public static double phaseOriginBonusHealthTwo = 0.02;
   public static double phaseOriginBonusSizeTwo = 0.01;
   public static byte[] disloPhaseTwo = new byte[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25};
   public static double phaseDisloDurationTwo = (double)2.0F;
   public static double phaseDisloCooldownTwo = (double)3.0F;
   public static double phaseDisloPointCostTwo = (double)3.0F;
   public static double phaseDisloMoreValueTwo = (double)2.0F;
   public static int twoLevelDeploy = 1;
   public static int phaseVectorMultBonusTwo = 5;
   public static int phaseKillsTwo = 1600;
   public static int phaseVectorPointCapTwo = 600;
   public static byte phaseMaxParasiteIDTwo = 31;
   public static byte phaseCancelParasiteIDTwo = 0;
   public static double phaseKillCountPlusTwo = (double)0.0F;
   public static double reinforcementSystemChanceTwo = (double)0.0F;
   public static double beckonStageIGrowPenaltyTwo = (double)1.0F;
   public static double beckonStageIIGrowPenaltyTwo = (double)1.0F;
   public static double beckonStageIIIGrowPenaltyTwo = (double)1.0F;
   public static double mobSpawningCOTHChanceTwo = (double)0.0F;
   public static double cropGrowStunnedTwo = (double)0.0F;
   public static int luredValueTwo = 20;
   public static int luredValueTwoCool = 20;
   public static String phaseWarningTwo = "Two";
   public static int sleepPenaltyTwo = 25;
   public static int phaseScentBonusTwo = 20;
   public static byte phaseScentReactionTwo = 9;
   public static int phaseDelayTicksTwo = 4800;
   public static int phaseResidueTwo = 0;
   public static String[] phaseSpawnEntryTwo = new String[]{"srparasites:buglin;2;6;30", "srparasites:rupter;3;6;30", "srparasites:carrier_light;1;1;2", "srparasites:carrier_heavy;1;1;1", "srparasites:sim_squid;1;2;15", "srparasites:sim_bigspider;3;5;25", "srparasites:sim_human;3;5;25", "srparasites:sim_cow;3;5;25", "srparasites:sim_sheep;3;5;25", "srparasites:sim_wolf;3;5;25", "srparasites:sim_pig;3;5;25", "srparasites:sim_villager;3;5;25", "srparasites:sim_adventurer;3;5;25", "srparasites:sim_horse;3;5;25", "srparasites:sim_bear;3;5;25", "srparasites:sim_enderman;1;1;1", "srparasites:worker;1;1;5", "srparasites:architect;1;1;5", "srparasites:bomber_heavy;1;1;1", "srparasites:wraith;1;1;1", "srparasites:bogle;1;1;1", "srparasites:haunter;1;1;1", "srparasites:carrier_colony;1;1;1", "srparasites:kirin;1;1;1", "srparasites:draconite;1;1;1"};
   public static int phaseOriginThree = 3;
   public static double phaseOriginBonusHealthThree = 0.05;
   public static double phaseOriginBonusSizeThree = 0.02;
   public static byte[] disloPhaseThree = new byte[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25};
   public static double phaseDisloDurationThree = (double)3.0F;
   public static double phaseDisloCooldownThree = (double)3.0F;
   public static double phaseDisloPointCostThree = (double)6.0F;
   public static double phaseDisloMoreValueThree = (double)3.0F;
   public static int threeLevelDeploy = 1;
   public static int phaseVectorMultBonusThree = 10;
   public static int phaseKillsThree = 5000;
   public static int phaseVectorPointCapThree = 3500;
   public static byte phaseMaxParasiteIDThree = 31;
   public static byte phaseCancelParasiteIDThree = 0;
   public static double phaseKillCountPlusThree = 0.05;
   public static double reinforcementSystemChanceThree = 0.04;
   public static double beckonStageIGrowPenaltyThree = 0.95;
   public static double beckonStageIIGrowPenaltyThree = 0.95;
   public static double beckonStageIIIGrowPenaltyThree = 0.95;
   public static double mobSpawningCOTHChanceThree = (double)0.0F;
   public static double cropGrowStunnedThree = (double)0.0F;
   public static int luredValueThree = 50;
   public static int luredValueThreeCool = 50;
   public static String phaseWarningThree = "Three";
   public static int sleepPenaltyThree = 50;
   public static int phaseScentBonusThree = 50;
   public static byte phaseScentReactionThree = 9;
   public static int phaseDelayTicksThree = 4700;
   public static int phaseResidueThree = 5500;
   public static String[] phaseSpawnEntryThree = new String[]{"srparasites:rupter;3;6;30", "srparasites:lice;1;4;20", "srparasites:carrier_flying;1;2;15", "srparasites:carrier_light;1;2;5", "srparasites:carrier_heavy;1;1;2", "srparasites:sim_squid;1;2;15", "srparasites:sim_bigspider;3;5;25", "srparasites:sim_human;3;5;25", "srparasites:sim_cow;3;5;25", "srparasites:sim_sheep;3;5;25", "srparasites:sim_wolf;3;5;25", "srparasites:sim_pig;3;5;25", "srparasites:sim_villager;3;5;25", "srparasites:sim_adventurer;3;5;25", "srparasites:sim_horse;3;5;25", "srparasites:sim_bear;3;5;25", "srparasites:sim_enderman;1;1;1", "srparasites:host;1;2;5", "srparasites:worker;1;1;5", "srparasites:architect;1;1;5", "srparasites:bomber_heavy;1;1;1", "srparasites:wraith;1;1;1", "srparasites:bogle;1;1;1", "srparasites:haunter;1;1;1", "srparasites:carrier_colony;1;1;1", "srparasites:kirin;1;1;1", "srparasites:draconite;1;1;1"};
   public static int phaseOriginFour = 3;
   public static double phaseOriginBonusHealthFour = 0.1;
   public static double phaseOriginBonusSizeFour = 0.05;
   public static byte[] disloPhaseFour = new byte[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25};
   public static double phaseDisloDurationFour = (double)4.0F;
   public static double phaseDisloCooldownFour = (double)4.0F;
   public static double phaseDisloPointCostFour = (double)8.0F;
   public static double phaseDisloMoreValueFour = (double)4.0F;
   public static int fourLevelDeploy = 2;
   public static int phaseVectorMultBonusFour = 40;
   public static int phaseKillsFour = 30000;
   public static int phaseVectorPointCapFour = 25000;
   public static byte phaseMaxParasiteIDFour = 41;
   public static byte phaseCancelParasiteIDFour = 4;
   public static double phaseKillCountPlusFour = 0.075;
   public static double reinforcementSystemChanceFour = 0.06;
   public static double beckonStageIGrowPenaltyFour = (double)0.0F;
   public static double beckonStageIIGrowPenaltyFour = 0.95;
   public static double beckonStageIIIGrowPenaltyFour = 0.95;
   public static double mobSpawningCOTHChanceFour = (double)0.0F;
   public static double cropGrowStunnedFour = (double)0.0F;
   public static int luredValueFour = 250;
   public static int luredValueFourCool = 500;
   public static String phaseWarningFour = "Four";
   public static int sleepPenaltyFour = 100;
   public static int phaseScentBonusFour = 90;
   public static byte phaseScentReactionFour = 8;
   public static int phaseDelayTicksFour = 4500;
   public static int phaseResidueFour = 4000;
   public static String[] phaseSpawnEntryFour = new String[]{"srparasites:rupter;3;6;30", "srparasites:lice;1;4;20", "srparasites:carrier_flying;1;2;15", "srparasites:carrier_light;1;2;5", "srparasites:carrier_heavy;1;1;2", "srparasites:sim_squid;1;2;15", "srparasites:sim_bigspider;3;5;25", "srparasites:sim_human;3;5;25", "srparasites:sim_cow;3;5;25", "srparasites:sim_sheep;3;5;25", "srparasites:sim_wolf;3;5;25", "srparasites:sim_pig;3;5;25", "srparasites:sim_villager;3;5;25", "srparasites:sim_adventurer;3;5;25", "srparasites:sim_horse;3;5;25", "srparasites:sim_bear;3;5;25", "srparasites:sim_enderman;1;1;1", "srparasites:host;1;2;5", "srparasites:heed;1;2;5", "srparasites:mar_human;1;1;1", "srparasites:mar_cow;1;1;1", "srparasites:mar_sheep;1;1;1", "srparasites:mar_villager;1;1;1", "srparasites:mar_bear;1;1;1", "srparasites:mar_enderman;1;1;1", "srparasites:worker;1;1;5", "srparasites:architect;1;1;5", "srparasites:bomber_heavy;1;1;1", "srparasites:wraith;1;1;1", "srparasites:bogle;1;1;1", "srparasites:haunter;1;1;1", "srparasites:carrier_colony;1;1;1", "srparasites:kirin;1;1;1", "srparasites:draconite;1;1;1"};
   public static int phaseOriginFive = 4;
   public static double phaseOriginBonusHealthFive = 0.2;
   public static double phaseOriginBonusSizeFive = 0.1;
   public static byte[] disloPhaseFive = new byte[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25};
   public static double phaseDisloDurationFive = (double)5.0F;
   public static double phaseDisloCooldownFive = (double)5.0F;
   public static double phaseDisloPointCostFive = (double)10.0F;
   public static double phaseDisloMoreValueFive = (double)5.0F;
   public static int fiveLevelDeploy = 3;
   public static int phaseVectorMultBonusFive = 100;
   public static int phaseKillsFive = 200000;
   public static int phaseVectorPointCapFive = 500000;
   public static byte phaseMaxParasiteIDFive = 41;
   public static byte phaseCancelParasiteIDFive = 4;
   public static double phaseKillCountPlusFive = 0.1;
   public static double reinforcementSystemChanceFive = 0.08;
   public static double beckonStageIGrowPenaltyFive = (double)0.0F;
   public static double beckonStageIIGrowPenaltyFive = (double)0.0F;
   public static double beckonStageIIIGrowPenaltyFive = 0.95;
   public static double mobSpawningCOTHChanceFive = (double)0.0F;
   public static double cropGrowStunnedFive = (double)0.0F;
   public static int luredValueFive = 300;
   public static int luredValueFiveCool = 4000;
   public static String phaseWarningFive = "Five";
   public static int sleepPenaltyFive = 2500;
   public static int phaseScentBonusFive = 150;
   public static byte phaseScentReactionFive = 6;
   public static int phaseDelayTicksFive = 4200;
   public static int phaseResidueFive = 1000;
   public static String[] phaseSpawnEntryFive = new String[]{"srparasites:rupter;3;6;30", "srparasites:lice;1;4;20", "srparasites:sim_squid;1;2;15", "srparasites:sim_bigspider;3;5;25", "srparasites:sim_human;3;5;25", "srparasites:sim_cow;3;5;25", "srparasites:sim_sheep;3;5;25", "srparasites:sim_wolf;3;5;25", "srparasites:sim_pig;3;5;25", "srparasites:sim_villager;3;5;25", "srparasites:sim_adventurer;3;5;25", "srparasites:sim_horse;3;5;25", "srparasites:sim_bear;3;5;25", "srparasites:sim_enderman;1;1;1", "srparasites:host;1;2;5", "srparasites:heed;1;2;5", "srparasites:crux;1;2;5", "srparasites:dredge;1;2;5", "srparasites:mar_human;1;1;1", "srparasites:mar_cow;1;1;1", "srparasites:mar_sheep;1;1;1", "srparasites:mar_villager;1;1;1", "srparasites:mar_bear;1;1;1", "srparasites:mar_enderman;1;1;1", "srparasites:worker;1;1;5", "srparasites:architect;1;1;5", "srparasites:bomber_heavy;1;1;1", "srparasites:wraith;1;1;1", "srparasites:bogle;1;1;1", "srparasites:haunter;1;1;1", "srparasites:carrier_colony;1;1;1", "srparasites:kirin;1;1;1", "srparasites:draconite;1;1;1"};
   public static int phaseOriginSix = 4;
   public static double phaseOriginBonusHealthSix = 0.3;
   public static double phaseOriginBonusSizeSix = 0.2;
   public static byte[] disloPhaseSix = new byte[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25};
   public static double phaseDisloDurationSix = (double)6.0F;
   public static double phaseDisloCooldownSix = (double)6.0F;
   public static double phaseDisloPointCostSix = (double)13.0F;
   public static double phaseDisloMoreValueSix = (double)6.0F;
   public static int sixLevelDeploy = 4;
   public static int phaseVectorMultBonusSix = 350;
   public static int phaseKillsSix = 5000000;
   public static int phaseVectorPointCapSix = 3000000;
   public static byte phaseMaxParasiteIDSix = 51;
   public static byte phaseCancelParasiteIDSix = 30;
   public static double phaseKillCountPlusSix = 0.15;
   public static double reinforcementSystemChanceSix = 0.1;
   public static double beckonStageIGrowPenaltySix = (double)0.0F;
   public static double beckonStageIIGrowPenaltySix = (double)0.0F;
   public static double beckonStageIIIGrowPenaltySix = (double)0.0F;
   public static double mobSpawningCOTHChanceSix = 0.2;
   public static double cropGrowStunnedSix = 0.1;
   public static int luredValueSix = 600;
   public static int luredValueSixCool = 80000;
   public static String phaseWarningSix = "Six";
   public static int sleepPenaltySix = 8500;
   public static int phaseScentBonusSix = 240;
   public static byte phaseScentReactionSix = 5;
   public static int phaseDelayTicksSix = 3800;
   public static int phaseResidueSix = 500;
   public static String[] phaseSpawnEntrySix = new String[]{"srparasites:rupter;3;6;30", "srparasites:lice;1;4;20", "srparasites:sim_squid;1;2;15", "srparasites:sim_bigspider;3;5;25", "srparasites:sim_human;3;5;25", "srparasites:sim_cow;3;5;25", "srparasites:sim_sheep;3;5;25", "srparasites:sim_wolf;3;5;25", "srparasites:sim_pig;3;5;25", "srparasites:sim_villager;3;5;25", "srparasites:sim_adventurer;3;5;25", "srparasites:sim_horse;3;5;25", "srparasites:sim_bear;3;5;25", "srparasites:sim_enderman;1;1;1", "srparasites:host;1;2;5", "srparasites:heed;1;2;5", "srparasites:crux;1;2;5", "srparasites:dredge;1;2;5", "srparasites:mar_human;1;1;1", "srparasites:mar_cow;1;1;1", "srparasites:mar_sheep;1;1;1", "srparasites:mar_villager;1;1;1", "srparasites:mar_bear;1;1;1", "srparasites:mar_enderman;1;1;1", "srparasites:abo_bodies;1;2;5", "srparasites:mangler;3;6;30", "srparasites:worker;1;1;5", "srparasites:architect;1;1;5", "srparasites:bomber_heavy;1;1;1", "srparasites:wraith;1;1;1", "srparasites:bogle;1;1;1", "srparasites:haunter;1;1;1", "srparasites:carrier_colony;1;1;1", "srparasites:kirin;1;1;1", "srparasites:draconite;1;1;1"};
   public static int phaseOriginSeven = 4;
   public static double phaseOriginBonusHealthSeven = 0.4;
   public static double phaseOriginBonusSizeSeven = 0.3;
   public static byte[] disloPhaseSeven = new byte[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25};
   public static double phaseDisloDurationSeven = (double)7.0F;
   public static double phaseDisloCooldownSeven = (double)7.0F;
   public static double phaseDisloPointCostSeven = (double)17.0F;
   public static double phaseDisloMoreValueSeven = (double)7.0F;
   public static int sevenLevelDeploy = 5;
   public static int phaseVectorMultBonusSeven = 900;
   public static int phaseKillsSeven = 25000000;
   public static int phaseVectorPointCapSeven = 50000000;
   public static byte phaseMaxParasiteIDSeven = 61;
   public static byte phaseCancelParasiteIDSeven = 40;
   public static double phaseKillCountPlusSeven = (double)0.25F;
   public static double reinforcementSystemChanceSeven = 0.14;
   public static double beckonStageIGrowPenaltySeven = (double)0.0F;
   public static double beckonStageIIGrowPenaltySeven = (double)0.0F;
   public static double beckonStageIIIGrowPenaltySeven = (double)0.0F;
   public static double mobSpawningCOTHChanceSeven = 0.4;
   public static double cropGrowStunnedSeven = 0.3;
   public static int luredValueSeven = 600;
   public static int luredValueSevenCool = 350000;
   public static String phaseWarningSeven = "Seven";
   public static int sleepPenaltySeven = 12500;
   public static int phaseScentBonusSeven = 360;
   public static byte phaseScentReactionSeven = 4;
   public static int phaseDelayTicksSeven = 3700;
   public static int phaseResidueSeven = 400;
   public static String[] phaseSpawnEntrySeven = new String[]{"srparasites:rupter;3;6;30", "srparasites:lice;1;4;20", "srparasites:sim_squid;1;2;15", "srparasites:sim_bigspider;3;5;25", "srparasites:sim_human;3;5;25", "srparasites:sim_cow;3;5;25", "srparasites:sim_sheep;3;5;25", "srparasites:sim_wolf;3;5;25", "srparasites:sim_pig;3;5;25", "srparasites:sim_villager;3;5;25", "srparasites:sim_adventurer;3;5;25", "srparasites:sim_horse;3;5;25", "srparasites:sim_bear;3;5;25", "srparasites:sim_enderman;1;1;1", "srparasites:host;1;2;5", "srparasites:hostii;1;2;5", "srparasites:heed;1;2;5", "srparasites:crux;1;2;5", "srparasites:dredge;1;2;5", "srparasites:airscrew;1;2;5", "srparasites:mar_human;1;1;1", "srparasites:mar_cow;1;1;1", "srparasites:mar_sheep;1;1;1", "srparasites:mar_villager;1;1;1", "srparasites:mar_bear;1;1;1", "srparasites:mar_enderman;1;1;1", "srparasites:abo_bodies;1;2;5", "srparasites:mangler;3;6;30", "srparasites:worker;1;1;5", "srparasites:architect;1;1;5", "srparasites:bomber_heavy;1;1;1", "srparasites:wraith;1;1;1", "srparasites:bogle;1;1;1", "srparasites:haunter;1;1;1", "srparasites:carrier_colony;1;1;1", "srparasites:kirin;1;1;1", "srparasites:draconite;1;1;1"};
   public static int phaseOriginEight = 5;
   public static double phaseOriginBonusHealthEight = (double)0.5F;
   public static double phaseOriginBonusSizeEight = 0.4;
   public static byte[] disloPhaseEight = new byte[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25};
   public static double phaseDisloDurationEight = (double)8.0F;
   public static double phaseDisloCooldownEight = (double)8.0F;
   public static double phaseDisloPointCostEight = (double)20.0F;
   public static double phaseDisloMoreValueEight = (double)8.0F;
   public static int eightLevelDeploy = 6;
   public static int phaseVectorMultBonusEight = 1300;
   public static int phaseKillsEight = 500000000;
   public static int phaseVectorPointCapEight = 100000000;
   public static byte phaseMaxParasiteIDEight = 64;
   public static byte phaseCancelParasiteIDEight = 40;
   public static double phaseKillCountPlusEight = 0.35;
   public static double reinforcementSystemChanceEight = 0.16;
   public static double beckonStageIGrowPenaltyEight = (double)0.0F;
   public static double beckonStageIIGrowPenaltyEight = (double)0.0F;
   public static double beckonStageIIIGrowPenaltyEight = (double)0.0F;
   public static double mobSpawningCOTHChanceEight = 0.8;
   public static double cropGrowStunnedEight = 0.6;
   public static int luredValueEight = 1200;
   public static int luredValueEightCool = 6250000;
   public static String phaseWarningEight = "Eight";
   public static int sleepPenaltyEight = 15000;
   public static int phaseScentBonusEight = 500;
   public static byte phaseScentReactionEight = 2;
   public static int phaseDelayTicksEight = 3700;
   public static int phaseResidueEight = 300;
   public static String[] phaseSpawnEntryEight = new String[]{"srparasites:lice;1;4;20", "srparasites:fer_human;4;5;25", "srparasites:fer_cow;3;6;25", "srparasites:fer_sheep;4;5;25", "srparasites:fer_wolf;3;6;25", "srparasites:fer_pig;3;5;25", "srparasites:fer_villager;3;5;25", "srparasites:fer_horse;3;5;25", "srparasites:fer_enderman;3;5;25", "srparasites:hostii;1;2;5", "srparasites:heed;1;2;5", "srparasites:crux;1;2;5", "srparasites:dredge;1;2;5", "srparasites:airscrew;1;2;5", "srparasites:mar_human;1;1;1", "srparasites:mar_cow;1;1;1", "srparasites:mar_sheep;1;1;1", "srparasites:mar_villager;1;1;1", "srparasites:mar_bear;1;1;1", "srparasites:mar_enderman;1;1;1", "srparasites:abo_bodies;1;2;5", "srparasites:mangler;3;6;30", "srparasites:bomber_light;1;1;5", "srparasites:worker;1;1;5", "srparasites:architect;1;1;5", "srparasites:bomber_heavy;1;1;1", "srparasites:wraith;1;1;1", "srparasites:bogle;1;1;1", "srparasites:haunter;1;1;1", "srparasites:carrier_colony;1;1;1", "srparasites:kirin;1;1;1", "srparasites:draconite;1;1;1"};
   public static int phaseOriginNine = 5;
   public static double phaseOriginBonusHealthNine = 0.6;
   public static double phaseOriginBonusSizeNine = (double)0.5F;
   public static byte[] disloPhaseNine = new byte[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25};
   public static double phaseDisloDurationNine = (double)9.0F;
   public static double phaseDisloCooldownNine = (double)9.0F;
   public static double phaseDisloPointCostNine = (double)25.0F;
   public static double phaseDisloMoreValueNine = (double)9.0F;
   public static int nineLevelDeploy = 7;
   public static int phaseVectorMultBonusNine = 2700;
   public static int phaseKillsNine = 1000000000;
   public static int phaseVectorPointCapNine = 150000000;
   public static byte phaseMaxParasiteIDNine = 68;
   public static byte phaseCancelParasiteIDNine = 40;
   public static double phaseKillCountPlusNine = 0.45;
   public static double reinforcementSystemChanceNine = 0.18;
   public static double beckonStageIGrowPenaltyNine = (double)0.0F;
   public static double beckonStageIIGrowPenaltyNine = (double)0.0F;
   public static double beckonStageIIIGrowPenaltyNine = (double)0.0F;
   public static double mobSpawningCOTHChanceNine = 0.9;
   public static double cropGrowStunnedNine = (double)1.0F;
   public static int luredValueNine = 1200;
   public static int luredValueNineCool = 50000000;
   public static String phaseWarningNine = "Nine";
   public static int sleepPenaltyNine = 18000;
   public static int phaseScentBonusNine = 600;
   public static byte phaseScentReactionNine = 2;
   public static int phaseDelayTicksNine = 3800;
   public static int phaseResidueNine = 250;
   public static String[] phaseSpawnEntryNine = new String[]{"srparasites:lice;1;4;20", "srparasites:sim_dragone;1;1;1", "srparasites:fer_human;4;5;25", "srparasites:fer_cow;3;6;25", "srparasites:fer_sheep;4;5;25", "srparasites:fer_wolf;3;6;25", "srparasites:fer_pig;3;5;25", "srparasites:fer_villager;3;5;25", "srparasites:fer_horse;3;5;25", "srparasites:fer_enderman;3;5;25", "srparasites:hostii;1;2;5", "srparasites:heed;1;2;5", "srparasites:crux;1;2;5", "srparasites:dredge;1;2;5", "srparasites:airscrew;1;2;5", "srparasites:mar_human;1;1;1", "srparasites:mar_cow;1;1;1", "srparasites:mar_sheep;1;1;1", "srparasites:mar_villager;1;1;1", "srparasites:mar_bear;1;1;1", "srparasites:mar_enderman;1;1;1", "srparasites:abo_bodies;1;2;5", "srparasites:mangler;3;6;30", "srparasites:bomber_light;1;1;5", "srparasites:worker;1;1;5", "srparasites:architect;1;1;5", "srparasites:bomber_heavy;1;2;5", "srparasites:wraith;1;2;5", "srparasites:bogle;1;2;5", "srparasites:haunter;1;2;5", "srparasites:carrier_colony;1;2;5", "srparasites:kirin;1;1;1", "srparasites:draconite;1;1;1"};
   public static int phaseOriginTen = 5;
   public static double phaseOriginBonusHealthTen = 0.7;
   public static double phaseOriginBonusSizeTen = 0.65;
   public static byte[] disloPhaseTen = new byte[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25};
   public static double phaseDisloDurationTen = (double)10.0F;
   public static double phaseDisloCooldownTen = (double)10.0F;
   public static double phaseDisloPointCostTen = (double)30.0F;
   public static double phaseDisloMoreValueTen = (double)10.0F;
   public static int tenLevelDeploy = 8;
   public static int phaseVectorMultBonusTen = 5500;
   public static int phaseKillsTen = 1800000000;
   public static byte phaseMaxParasiteIDTen = 72;
   public static byte phaseCancelParasiteIDTen = 40;
   public static double phaseKillCountPlusTen = 0.55;
   public static double reinforcementSystemChanceTen = 0.2;
   public static double beckonStageIGrowPenaltyTen = (double)0.0F;
   public static double beckonStageIIGrowPenaltyTen = (double)0.0F;
   public static double beckonStageIIIGrowPenaltyTen = (double)0.0F;
   public static double mobSpawningCOTHChanceTen = (double)1.0F;
   public static double cropGrowStunnedTen = (double)1.0F;
   public static int luredValueTen = 1200;
   public static int luredValueTenCool = 72000000;
   public static String phaseWarningTen = "Ten";
   public static int sleepPenaltyTen = 1;
   public static int phaseScentBonusTen = 800;
   public static byte phaseScentReactionTen = 2;
   public static int phaseDelayTicksTen = 6000;
   public static int phaseResidueTen = 150;
   public static int phaseTenTotalPoints = 2100000000;
   public static String[] phaseSpawnEntryTen = new String[]{"srparasites:lice;1;4;20", "srparasites:sim_dragone;1;1;1", "srparasites:fer_human;4;5;25", "srparasites:fer_cow;3;6;25", "srparasites:fer_sheep;4;5;25", "srparasites:fer_wolf;3;6;25", "srparasites:fer_pig;3;5;25", "srparasites:fer_villager;3;5;25", "srparasites:fer_horse;3;5;25", "srparasites:fer_enderman;3;5;25", "srparasites:hostii;1;2;5", "srparasites:heed;1;2;5", "srparasites:crux;1;2;5", "srparasites:dredge;1;2;5", "srparasites:airscrew;1;2;5", "srparasites:mar_human;1;1;1", "srparasites:mar_cow;1;1;1", "srparasites:mar_sheep;1;1;1", "srparasites:mar_villager;1;1;1", "srparasites:mar_bear;1;1;1", "srparasites:mar_enderman;1;1;1", "srparasites:abo_bodies;1;2;5", "srparasites:mangler;3;6;30", "srparasites:bomber_light;1;1;5", "srparasites:worker;1;1;5", "srparasites:bomber_heavy;1;1;1", "srparasites:wraith;1;1;1", "srparasites:bogle;1;1;1", "srparasites:haunter;1;1;1", "srparasites:carrier_colony;1;1;1", "srparasites:kirin;1;1;1", "srparasites:draconite;1;1;1"};
   public static byte defaultEvoPhase = -1;
   public static int defaultEvoPoints = -300;
   public static boolean phaseCustomSpawner = true;
   private static final String EVOLUTION_CATEGORYM1 = "parasite_evolution_phases_-1";
   private static final String EVOLUTION_CATEGORY0 = "parasite_evolution_phases_0";
   private static final String EVOLUTION_CATEGORY1 = "parasite_evolution_phases_1";
   private static final String EVOLUTION_CATEGORY2 = "parasite_evolution_phases_2";
   private static final String EVOLUTION_CATEGORY3 = "parasite_evolution_phases_3";
   private static final String EVOLUTION_CATEGORY4 = "parasite_evolution_phases_4";
   private static final String EVOLUTION_CATEGORY5 = "parasite_evolution_phases_5";
   private static final String EVOLUTION_CATEGORY6 = "parasite_evolution_phases_6";
   private static final String EVOLUTION_CATEGORY7 = "parasite_evolution_phases_7";
   private static final String EVOLUTION_CATEGORY8 = "parasite_evolution_phases_8";
   private static final String EVOLUTION_CATEGORY9 = "parasite_evolution_phases_9";
   private static final String EVOLUTION_CATEGORY10 = "parasite_evolution_phases_10";
   private static final String HIVEMIND_CATEGORY = "parasite_collective_consciousness";
   public static boolean useOneMind = true;
   public static int oneMinRangeCap = 32;
   public static boolean oneMindPlayer = false;
   public static boolean oneMindDebug = false;
   public static boolean useScent = true;
   public static boolean deleteifnoCC = true;
   public static boolean scentPlayer = false;
   public static int scentCap = 2;
   public static int scentSpacing = 40;
   public static double scentDeathSpawning = 0.07;
   public static double minAttriHealth = (double)20.0F;
   public static double minAttriArmor = (double)0.0F;
   public static double minAttriDamage = (double)4.0F;
   public static int minAttriFailCount = 2;
   public static byte scentGoActive = 5;
   public static int scentSpawnWaves = 12;
   public static int scentMiniDis = 7;
   public static int scentMaxDis = 16;
   public static int scentLifeDeath = 5;
   public static int scentLifeObserver = 60;
   public static int scentLifeTactical = 300;
   public static String[] scentLevelZero = new String[]{"srparasites:rupter"};
   public static int scentWaveMinMobWaveZero = 3;
   public static int scentWaveMaxMobWaveZero = 4;
   public static int scentWaveMinimumZero = 1;
   public static int scentWaveMaximumZero = 2;
   public static String[] scentLevelOne = new String[]{"srparasites:rupter"};
   public static int scentLevelPointsOne = 10;
   public static int scentWaveMinMobWaveOne = 4;
   public static int scentWaveMaxMobWaveOne = 6;
   public static int scentWaveMinimumOne = 1;
   public static int scentWaveMaximumOne = 3;
   public static String[] scentLevelTwo = new String[]{"srparasites:rupter", "srparasites:sim_adventurerhead", "srparasites:sim_endermanhead", "srparasites:sim_humanhead", "srparasites:sim_horsehead", "srparasites:sim_villagerhead", "srparasites:sim_pighead", "srparasites:sim_cowhead", "srparasites:sim_wolfhead", "srparasites:sim_sheephead", "srparasites:srparasites:heed"};
   public static int scentLevelPointsTwo = 25;
   public static int scentWaveMinMobWaveTwo = 4;
   public static int scentWaveMaxMobWaveTwo = 6;
   public static int scentWaveMinimumTwo = 2;
   public static int scentWaveMaximumTwo = 4;
   public static String[] scentLevelThree = new String[]{"srparasites:rupter", "srparasites:sim_adventurerhead", "srparasites:sim_endermanhead", "srparasites:sim_humanhead", "srparasites:sim_horsehead", "srparasites:sim_villagerhead", "srparasites:sim_pighead", "srparasites:sim_cowhead", "srparasites:sim_wolfhead", "srparasites:sim_sheephead", "srparasites:sim_adventurer", "srparasites:sim_enderman", "srparasites:sim_human", "srparasites:sim_horse", "srparasites:sim_villager", "srparasites:sim_pig", "srparasites:sim_cow", "srparasites:sim_wolf", "srparasites:sim_sheep", "srparasites:heed"};
   public static int scentLevelPointsThree = 75;
   public static int scentWaveMinMobWaveThree = 3;
   public static int scentWaveMaxMobWaveThree = 4;
   public static int scentWaveMinimumThree = 3;
   public static int scentWaveMaximumThree = 6;
   public static String[] scentLevelFour = new String[]{"srparasites:sim_adventurer", "srparasites:sim_enderman", "srparasites:sim_human", "srparasites:sim_horse", "srparasites:sim_villager", "srparasites:sim_pig", "srparasites:sim_cow", "srparasites:sim_wolf", "srparasites:sim_sheep", "srparasites:pri_longarms", "srparasites:pri_manducater", "srparasites:pri_reeker", "srparasites:pri_yelloweye", "srparasites:pri_summoner", "srparasites:pri_bolster", "srparasites:pri_arachnida", "srparasites:pri_vermin", "srparasites:heed", "srparasites:crux"};
   public static int scentLevelPointsFour = 150;
   public static int scentWaveMinMobWaveFour = 3;
   public static int scentWaveMaxMobWaveFour = 6;
   public static int scentWaveMinimumFour = 3;
   public static int scentWaveMaximumFour = 4;
   public static String[] scentLevelFive = new String[]{"srparasites:sim_adventurer", "srparasites:sim_enderman", "srparasites:sim_human", "srparasites:sim_horse", "srparasites:sim_villager", "srparasites:sim_pig", "srparasites:sim_cow", "srparasites:sim_wolf", "srparasites:sim_sheep", "srparasites:pri_longarms", "srparasites:pri_manducater", "srparasites:pri_reeker", "srparasites:pri_yelloweye", "srparasites:pri_summoner", "srparasites:pri_bolster", "srparasites:pri_arachnida", "srparasites:pri_vermin", "srparasites:heed", "srparasites:crux"};
   public static int scentLevelPointsFive = 150;
   public static int scentWaveMinMobWaveFive = 4;
   public static int scentWaveMaxMobWaveFive = 6;
   public static int scentWaveMinimumFive = 3;
   public static int scentWaveMaximumFive = 4;
   public static String[] scentLevelSix = new String[]{"srparasites:sim_adventurer", "srparasites:sim_enderman", "srparasites:sim_human", "srparasites:sim_horse", "srparasites:sim_villager", "srparasites:sim_pig", "srparasites:sim_cow", "srparasites:sim_wolf", "srparasites:sim_sheep", "srparasites:pri_longarms", "srparasites:pri_manducater", "srparasites:pri_reeker", "srparasites:pri_yelloweye", "srparasites:pri_summoner", "srparasites:pri_bolster", "srparasites:pri_arachnida", "srparasites:pri_vermin", "srparasites:heed", "srparasites:crux"};
   public static int scentLevelPointsSix = 240;
   public static int scentWaveMinMobWaveSix = 2;
   public static int scentWaveMaxMobWaveSix = 5;
   public static int scentWaveMinimumSix = 2;
   public static int scentWaveMaximumSix = 5;
   public static String[] scentLevelSeven = new String[]{"srparasites:sim_adventurer", "srparasites:sim_enderman", "srparasites:sim_human", "srparasites:sim_horse", "srparasites:sim_villager", "srparasites:sim_pig", "srparasites:sim_cow", "srparasites:sim_wolf", "srparasites:sim_sheep", "srparasites:pri_longarms", "srparasites:pri_manducater", "srparasites:pri_reeker", "srparasites:pri_yelloweye", "srparasites:pri_summoner", "srparasites:pri_bolster", "srparasites:pri_arachnida", "srparasites:pri_vermin", "srparasites:heed", "srparasites:crux"};
   public static int scentLevelPointsSeven = 360;
   public static int scentWaveMinMobWaveSeven = 2;
   public static int scentWaveMaxMobWaveSeven = 5;
   public static int scentWaveMinimumSeven = 2;
   public static int scentWaveMaximumSeven = 5;
   public static String[] scentLevelEight = new String[]{"srparasites:sim_adventurer", "srparasites:sim_enderman", "srparasites:sim_human", "srparasites:sim_horse", "srparasites:sim_villager", "srparasites:sim_pig", "srparasites:sim_cow", "srparasites:sim_wolf", "srparasites:sim_sheep", "srparasites:pri_longarms", "srparasites:pri_manducater", "srparasites:pri_reeker", "srparasites:pri_yelloweye", "srparasites:pri_summoner", "srparasites:pri_bolster", "srparasites:pri_arachnida", "srparasites:pri_vermin", "srparasites:heed", "srparasites:crux"};
   public static int scentLevelPointsEight = 500;
   public static int scentWaveMinMobWaveEight = 2;
   public static int scentWaveMaxMobWaveEight = 5;
   public static int scentWaveMinimumEight = 2;
   public static int scentWaveMaximumEight = 5;
   private static final String HIVEMIND_CATEGORY0 = "parasite_collective_consciousness_scent_lvl_0";
   private static final String HIVEMIND_CATEGORY1 = "parasite_collective_consciousness_scent_lvl_1";
   private static final String HIVEMIND_CATEGORY2 = "parasite_collective_consciousness_scent_lvl_2";
   private static final String HIVEMIND_CATEGORY3 = "parasite_collective_consciousness_scent_lvl_3";
   private static final String HIVEMIND_CATEGORY4 = "parasite_collective_consciousness_scent_lvl_4";
   private static final String HIVEMIND_CATEGORY5 = "parasite_collective_consciousness_scent_lvl_5";
   private static final String HIVEMIND_CATEGORY6 = "parasite_collective_consciousness_scent_lvl_6";
   private static final String HIVEMIND_CATEGORY7 = "parasite_collective_consciousness_scent_lvl_7";
   private static final String HIVEMIND_CATEGORY8 = "parasite_collective_consciousness_scent_lvl_8";
   private static final String TOTALDEVELOPMENT_CATEGORY = "parasite_ubiquitous_development";
   public static double deveMobChance = (double)0.5F;
   public static int deveDisloUse = 1;
   public static int deveMergeUse = 1;
   public static int deveOnemindUse = 2;
   public static int deveScentUse = 2;
   public static int deveOriginlessUse = 2;
   public static int deveColoniesUse = 4;
   public static int deveNodesUse = 4;
   public static int deveHivesUse = 4;
   public static int deveNestsUse = 3;
   public static int deveAlwaysVariantUse = 3;
   private static final String TOTALDEVELOPMENT_CATEGORY1 = "parasite_ubiquitous_development_1";
   public static int deveMiniDimsOne = 1;
   public static int devePointsOne = 4;
   public static String[] deveSpawnEntryUDOne = new String[0];
   private static final String TOTALDEVELOPMENT_CATEGORY2 = "parasite_ubiquitous_development_2";
   public static int deveMiniDimsTwo = 2;
   public static int devePointsTwo = 7;
   public static String[] deveSpawnEntryUDTwo = new String[]{"srparasites:pri_devourer;1;2;5", "srparasites:pri_longarms;2;3;15", "srparasites:pri_manducater;2;3;15", "srparasites:pri_reeker;2;3;15", "srparasites:pri_yelloweye;2;3;10", "srparasites:pri_summoner;2;3;15", "srparasites:pri_bolster;2;3;15", "srparasites:pri_arachnida;2;3;15", "srparasites:thrall;3;5;25"};
   private static final String TOTALDEVELOPMENT_CATEGORY3 = "parasite_ubiquitous_development_3";
   public static int deveMiniDimsThree = 2;
   public static int devePointsThree = 10;
   public static String[] deveSpawnEntryUDThree = new String[]{"srparasites:pri_devourer;1;2;5", "srparasites:pri_longarms;2;3;15", "srparasites:pri_manducater;2;3;15", "srparasites:pri_reeker;2;3;15", "srparasites:pri_yelloweye;2;3;10", "srparasites:pri_summoner;2;3;15", "srparasites:pri_bolster;2;3;15", "srparasites:pri_arachnida;2;3;15", "srparasites:thrall;3;5;25", "srparasites:ada_devourer;1;2;10", "srparasites:ada_longarms;2;3;20", "srparasites:ada_manducater;2;3;20", "srparasites:ada_reeker;2;3;20", "srparasites:ada_yelloweye;2;3;15", "srparasites:ada_summoner;2;3;20", "srparasites:ada_bolster;2;3;20", "srparasites:ada_arachnida;2;3;20"};
   private static final String TOTALDEVELOPMENT_CATEGORY4 = "parasite_ubiquitous_development_4";
   public static int deveMiniDimsFour = 2;
   public static int devePointsFour = 14;
   public static String[] deveSpawnEntryUDFour = new String[]{"srparasites:ada_devourer;1;2;10", "srparasites:ada_longarms;2;3;20", "srparasites:ada_manducater;2;3;20", "srparasites:ada_reeker;2;3;20", "srparasites:ada_yelloweye;2;3;15", "srparasites:ada_summoner;2;3;20", "srparasites:ada_bolster;2;3;20", "srparasites:ada_arachnida;2;3;20", "srparasites:grunt;3;6;30", "srparasites:monarch;1;2;10", "srparasites:warden;1;2;10", "srparasites:overseer;1;2;10", "srparasites:vigilante;1;2;10", "srparasites:marauder;1;2;10", "srparasites:grunt;6;10;40"};
   private static final String TOTALDEVELOPMENT_CATEGORY5 = "parasite_ubiquitous_development_5";
   public static int deveMiniDimsFive = 3;
   public static int devePointsFive = 18;
   public static String[] deveSpawnEntryUDFive = new String[]{"srparasites:grunt;3;6;30", "srparasites:monarch;1;2;10", "srparasites:warden;1;2;10", "srparasites:overseer;1;2;10", "srparasites:vigilante;1;2;10", "srparasites:marauder;1;2;10", "srparasites:grunt;6;10;40"};
   private static final String DISLO_CATEGORY = "parasite_dislodgment";
   public static int disloSeconds = 2;
   public static int disloGlobalCooldown = 200;
   public static int disloCOTHSpy = 4;
   public static byte[] disloCOTHIgnoreAmpEH = new byte[]{1, 10, 14, 16};
   public static byte[] disloCOTHTiersEH = new byte[]{12, 13, 14, 15, 16};
   public static byte[] disloSummonByDeathEH = new byte[]{10, 15, 16};
   public static byte[] disloPotiEffEH = new byte[]{4, 13, 14, 15, 16};
   public static byte[] dislostatsEH = new byte[]{14, 15, 17, 18};
   public static byte[] disloDeathRaidEH = new byte[]{0, 1, 2, 3, 4, 5, 10, 11, 12, 13, 14, 15, 16, 17, 18};
   public static byte[] disloItemDuraEH = new byte[]{4, 12, 13, 16};
   public static byte[] disloHealingDeathEH = new byte[]{1, 3, 10, 12, 16};
   public static byte[] disloDamageDeathEH = new byte[]{0, 5, 13, 16};
   public static byte[] disloFoodDeathEH = new byte[]{3, 12, 13, 16};
   public static byte[] disloDeathHighVerionsEH = new byte[]{0, 1, 2, 3, 4, 5, 10, 11, 12, 13, 14, 15, 16, 17, 18};
   public static byte[] disloParasiteNoPotionEH = new byte[]{3, 4, 16};
   public static byte[] disloHealthDrainingEH = new byte[]{14, 15, 17, 18};
   public static byte[] disloFoodDrainingEH = new byte[]{12, 13, 14, 15, 17, 18};
   public static byte[] disloNextPhaseLEH = new byte[]{15, 16, 17, 18};
   public static byte[] disloGrowlNoiseEH = new byte[]{0, 4, 10, 11};
   public static byte[] disloWalkNoiseEH = new byte[]{0, 5, 10, 11};
   public static byte[] disloShieldFoodEH = new byte[]{0, 1, 2, 3, 4, 5, 10, 11, 12, 13, 14, 15, 16, 17, 18};
   public static byte[] disloLootXpCancEH = new byte[]{2, 10, 16};
   public static byte[] disloKillcountIncEH = new byte[]{1, 10, 16};
   public static byte[] disloGiveBodiesEH = new byte[]{0, 1, 2, 3, 4, 5, 10, 11, 12, 13, 14, 15, 16, 17, 18};
   public static byte[] disloPhasePobyteEH = new byte[]{0, 1, 2, 3, 4, 5, 10, 11, 12, 13, 14, 15, 16, 17, 18};
   public static byte[] disloNodeColoNoLimitEH = new byte[]{0, 1, 2, 3, 4, 5, 10, 11, 12, 13, 14, 15, 16, 17, 18};
   public static byte[] disloColonyNoLimitEH = new byte[]{0, 1, 2, 3, 4, 5, 10, 11, 12, 13, 14, 15, 16, 17, 18};
   public static byte[] disloNexusGrowthEH = new byte[]{0, 1, 2, 3, 4, 5, 10, 11, 12, 13, 14, 15, 16, 17, 18};
   public static byte[] disloParasiteBlockEH = new byte[]{0, 1, 2, 3, 4, 5, 10, 11, 12, 13, 14, 15, 16, 17, 18};
   public static double chanceEventRightClickB = 0.01;
   public static double chanceEventXPPickUp = 0.03;
   public static double chanceEventItemPickUp = 0.03;
   public static double chanceEventHealing = 0.001;
   public static double chanceEventUsteItem = 0.01;
   public static double chanceEventMEnuClose = 0.001;
   public static double chanceEventParaDeath = 0.001;
   public static double chanceEventParaBlockB = 0.1;
   public static double chanceEventParaNexusID = 0.05;
   public static double chanceEventParaNexusIID = 0.06;
   public static double chanceEventParaNexusIIID = 0.07;
   public static double chanceEventParaNexusIVD = 0.1;
   public static double chanceEventParaPurifier = 0.1;
   public static double chanceEventParaNodeC = (double)1.0F;
   public static double chanceEventParaColonyC = (double)1.0F;
   private static final String DISLO_CATEGORY0 = "parasite_dislodgment_000";
   public static boolean disloCOTHIgnoreAmp = true;
   public static int disloCOTHIgnoreAmpPrice = 100;
   public static int disloCOTHIgnoreAmpDuration = 60;
   public static int disloCOTHIgnoreAmpCooldown = 240;
   public static String disloCOTHIgnoreAmpStartMess = "";
   public static String disloCOTHIgnoreAmpEndMess = "";
   private static final String DISLO_CATEGORY1 = "parasite_dislodgment_001";
   public static boolean disloCOTHTiers = true;
   public static int disloCOTHTiersPrice = 200;
   public static int disloCOTHTiersValue = 1;
   public static int disloCOTHTiersDuration = 40;
   public static int disloCOTHTiersCooldown = 240;
   public static String disloCOTHTiersStartMess = "";
   public static String disloCOTHTiersEndMess = "";
   public static int disloCOTHTiersValue1 = 9;
   public static int disloCOTHTiersValue2 = 15;
   public static int disloCOTHTiersValue3 = 21;
   private static final String DISLO_CATEGORY2 = "parasite_dislodgment_002";
   public static boolean disloSummonByDeath = false;
   public static int disloSummonByDeathPrice = 200;
   public static int disloSummonByDeathValue = 1;
   public static int disloSummonByDeathDuration = 60;
   public static int disloSummonByDeathCooldown = 200;
   public static int disloSummonByDeathKilling = 5;
   public static String disloSummonByDeathStartMess = "";
   public static String disloSummonByDeathEndMess = "";
   public static String[] disloSummonByDeathMobs = new String[]{"1;srparasites:sim_enderman", "50;srparasites:fer_enderman", "100;srparasites:warden"};
   private static final String DISLO_CATEGORY3 = "parasite_dislodgment_003";
   public static boolean disloPotiEff = true;
   public static int disloPotiEffPrice = 200;
   public static int disloPotiEffValue = 1;
   public static int disloPotiEffDuration = 120;
   public static int disloPotiEffCooldown = 300;
   public static String disloPotiEffStartMess = "";
   public static String disloPotiEffEndMess = "";
   public static String[] disloPotiEffEffects = new String[]{"minecraft:speed", "minecraft:fire_resistance", "minecraft:invisibility"};
   private static final String DISLO_CATEGORY4 = "parasite_dislodgment_004";
   public static boolean dislostats = true;
   public static int dislostatsPrice = 1000;
   public static int dislostatsValue = 2;
   public static int dislostatsDuration = 60;
   public static int dislostatsCooldown = 300;
   public static String disloStatsStartMess = "";
   public static String disloStatsEndMess = "";
   private static final String DISLO_CATEGORY5 = "parasite_dislodgment_005";
   public static boolean disloDeathRaid = true;
   public static int disloDeathRaidPrice = 10;
   public static int disloDeathRaidValue = 10;
   public static int disloDeathRaidDuration = 10;
   public static int disloDeathRaidCooldown = 10;
   public static String disloDeathRaidS = "";
   public static String disloDeathRaidE = "";
   private static final String DISLO_CATEGORY6 = "parasite_dislodgment_006";
   public static boolean disloItemDura = true;
   public static int disloItemDuraPrice = 100;
   public static int disloItemDuraValue = 2;
   public static int disloItemDuraDuration = 120;
   public static int disloItemDuraCooldown = 240;
   public static String disloItemDuraS = "";
   public static String disloItemDuraE = "";
   private static final String DISLO_CATEGORY7 = "parasite_dislodgment_007";
   public static boolean disloHealingDeath = true;
   public static int disloHealingDeathPrice = 500;
   public static int disloHealingDeathValue = 100;
   public static int disloHealingDeathDuration = 40;
   public static int disloHealingDeathCooldown = 240;
   public static String disloHealingDeathS = "";
   public static String disloHealingDeathE = "";
   private static final String DISLO_CATEGORY8 = "parasite_dislodgment_008";
   public static boolean disloDamageDeath = true;
   public static int disloDamageDeathPrice = 500;
   public static int disloDamageDeathValue = 10;
   public static int disloDamageDeathDuration = 60;
   public static int disloDamageDeathCooldown = 300;
   public static String disloDamageDeathS = "";
   public static String disloDamageDeathE = "";
   private static final String DISLO_CATEGORY9 = "parasite_dislodgment_009";
   public static boolean disloFoodDeath = true;
   public static int disloFoodDeathPrice = 500;
   public static int disloFoodDeathValue = 100;
   public static int disloFoodDeathDuration = 60;
   public static int disloFoodDeathCooldown = 240;
   public static String disloFoodDeathS = "";
   public static String disloFoodDeathE = "";
   private static final String DISLO_CATEGORY10 = "parasite_dislodgment_010";
   public static boolean disloDeathHighVerions = true;
   public static int disloDeathHighVerionsPrice = 300;
   public static int disloDeathHighVerionsValue = 1;
   public static int disloDeathHighVerionsValue1 = 12;
   public static int disloDeathHighVerionsValue2 = 21;
   public static int disloDeathHighVerionsDuration = 120;
   public static int disloDeathHighVerionsCooldown = 360;
   public static double disloDeathHighVerionsChance = (double)0.5F;
   public static String disloDeathHighVerionsS = "";
   public static String disloDeathHighVerionsE = "";
   private static final String DISLO_CATEGORY11 = "parasite_dislodgment_011";
   public static boolean disloParasiteNoPotion = true;
   public static int disloParasiteNoPotionPrice = 100;
   public static int disloParasiteNoPotionDuration = 60;
   public static int disloParasiteNoPotionCooldown = 240;
   public static String disloParasiteNoPotionS = "";
   public static String disloParasiteNoPotionE = "";
   private static final String DISLO_CATEGORY12 = "parasite_dislodgment_012";
   public static boolean disloHealthDraining = true;
   public static int disloHealthDrainingPrice = 50000;
   public static int disloHealthDrainingValue = 10;
   public static int disloHealthDrainingDuration = 3;
   public static int disloHealthDrainingCooldown = 300;
   public static String disloHealthDrainingS = "";
   public static String disloHealthDrainingE = "";
   private static final String DISLO_CATEGORY13 = "parasite_dislodgment_013";
   public static boolean disloFoodDraining = true;
   public static int disloFoodDrainingPrice = 500;
   public static int disloFoodDrainingValue = 200;
   public static int disloFoodDrainingDuration = 3;
   public static int disloFoodDrainingCooldown = 300;
   public static String disloFoodDrainingS = "";
   public static String disloFoodDrainingE = "";
   private static final String DISLO_CATEGORY14 = "parasite_dislodgment_014";
   public static boolean disloNextPhaseL = true;
   public static int disloNextPhaseLPrice = 50000;
   public static int disloNextPhaseLValue = 1;
   public static int disloNextPhaseLDuration = 30;
   public static int disloNextPhaseLCooldown = 240;
   public static String disloNextPhaseLS = "";
   public static String disloNextPhaseLE = "";
   private static final String DISLO_CATEGORY15 = "parasite_dislodgment_015";
   public static boolean disloGrowlNoise = true;
   public static int disloGrowlNoisePrice = 100;
   public static int disloGrowlNoiseDuration = 60;
   public static int disloGrowlNoiseCooldown = 240;
   public static String disloGrowlNoiseS = "";
   public static String disloGrowlNoiseE = "";
   private static final String DISLO_CATEGORY16 = "parasite_dislodgment_016";
   public static boolean disloWalkNoise = true;
   public static int disloWalkNoisePrice = 100;
   public static int disloWalkNoiseDuration = 60;
   public static int disloWalkNoiseCooldown = 240;
   public static String disloWalkNoiseS = "";
   public static String disloWalkNoiseE = "";
   private static final String DISLO_CATEGORY17 = "parasite_dislodgment_017";
   public static boolean disloShieldFood = true;
   public static int disloShieldFoodPrice = 180;
   public static int disloShieldFoodDuration = 400;
   public static int disloShieldFoodCooldown = 550;
   public static String disloShieldFoodS = "";
   public static String disloShieldFoodE = "";
   private static final String DISLO_CATEGORY18 = "parasite_dislodgment_018";
   public static boolean disloLootXpCanc = true;
   public static int disloLootXpCancPrice = 100;
   public static int disloLootXpCancDuration = 60;
   public static int disloLootXpCancCooldown = 240;
   public static String disloLootXpCancS = "";
   public static String disloLootXpCancE = "";
   private static final String DISLO_CATEGORY19 = "parasite_dislodgment_019";
   public static boolean disloKillcountInc = true;
   public static int disloKillcountIncPrice = 100;
   public static int disloKillcountIncValue = 10;
   public static int disloKillcountIncDuration = 60;
   public static int disloKillcountIncCooldown = 240;
   public static String disloKillcountIncS = "";
   public static String disloKillcountIncE = "";
   private static final String DISLO_CATEGORY20 = "parasite_dislodgment_020";
   public static boolean disloGiveBodies = true;
   public static int disloGiveBodiesPrice = 150;
   public static int disloGiveBodiesDuration = 300;
   public static int disloGiveBodiesCooldown = 150;
   public static String disloGiveBodiesS = "";
   public static String disloGiveBodiesE = "";
   private static final String DISLO_CATEGORY21 = "parasite_dislodgment_021";
   public static boolean disloBurningDeath = true;
   public static int disloBurningDeathPrice = 50000;
   public static int disloBurningDeathDuration = 60;
   public static int disloBurningDeathCooldown = 180;
   public static String disloBurningDeathS = "";
   public static String disloBurningDeathE = "";
   private static final String DISLO_CATEGORY22 = "parasite_dislodgment_022";
   public static boolean disloSameVersionDyeing = true;
   public static int disloSameVersionDyeingPrice = 100;
   public static int disloSameVersionDyeingValue = 1;
   public static int disloSameVersionDyeingDuration = 300;
   public static int disloSameVersionDyeingCooldown = 60;
   public static String disloSameVersionDyeingS = "";
   public static String disloSameVersionDyeingE = "";
   private static final String DISLO_CATEGORY23 = "parasite_dislodgment_023";
   public static boolean disloColonyNoLimit = true;
   public static int disloColonyNoLimitPrice = 10;
   public static int disloColonyNoLimitValue = 10;
   public static int disloColonyNoLimitDuration = 10;
   public static int disloColonyNoLimitCooldown = 10;
   public static String disloColonyNoLimitS = "";
   public static String disloColonyNoLimitE = "";
   private static final String DISLO_CATEGORY24 = "parasite_dislodgment_024";
   public static boolean disloNexusGrowth = true;
   public static int disloNexusGrowthPrice = 10;
   public static int disloNexusGrowthValue = 10;
   public static int disloNexusGrowthDuration = 10;
   public static int disloNexusGrowthCooldown = 10;
   public static String disloNexusGrowthS = "";
   public static String disloNexusGrowthE = "";
   private static final String DISLO_CATEGORY25 = "parasite_dislodgment_025";
   public static boolean disloParasiteBlock = true;
   public static int disloParasiteBlockPrice = 10;
   public static int disloParasiteBlockValue = 1;
   public static int disloParasiteBlockValue1 = 9;
   public static int disloParasiteBlockValue2 = 15;
   public static int disloParasiteBlockValue3 = 21;
   public static int disloParasiteBlockDuration = 10;
   public static int disloParasiteBlockCooldown = 10;
   public static double disloParasiteBlockChance = 0.2;
   public static String disloParasiteBlockS = "";
   public static String disloParasiteBlockE = "";
   private static final String GEN_CATEGORY = "parasite_generation";
   public static boolean generationUse = true;
   public static byte generationDefa = 0;
   public static byte[] generationPhases1 = new byte[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
   public static byte[] generationPhases2 = new byte[]{3, 4, 5, 6, 7, 8, 9, 10};
   public static byte[] generationPhases3 = new byte[]{5, 6, 7, 8, 9, 10};
   public static byte[] generationPhases4 = new byte[]{7, 8, 9, 10};
   public static byte[] generationPhases5 = new byte[]{9, 10};
   public static float generationPhasePenalty = 1.5F;
   public static String[] generationDimStart = new String[0];
   private static final String GEN0_CATEGORY0 = "parasite_generation_00";
   public static float generationCOTH0 = 0.2F;
   public static boolean generationSpecialM0 = false;
   public static boolean generationSprinting0 = false;
   public static boolean generationLookWalls0 = false;
   public static boolean generationAdaptation0 = false;
   public static boolean generationDamageCap0 = false;
   public static boolean generationMiniDamage0 = false;
   public static boolean generationWaterLeap0 = false;
   public static boolean generationBlockSearch0 = false;
   public static boolean generationResidue0 = false;
   public static boolean generationOrbbox0 = false;
   public static float generationPoisonHeal0 = 0.0F;
   public static float generationMobHealing0 = 0.0F;
   public static float generationAttackSpeed0 = 1.0F;
   private static final String GEN0_CATEGORY1 = "parasite_generation_01";
   public static int generationTime1 = 25000;
   public static float generationCOTH1 = 0.3F;
   public static boolean generationSpecialM1 = false;
   public static boolean generationSprinting1 = false;
   public static boolean generationLookWalls1 = false;
   public static boolean generationAdaptation1 = false;
   public static boolean generationDamageCap1 = false;
   public static boolean generationMiniDamage1 = false;
   public static boolean generationWaterLeap1 = false;
   public static boolean generationBlockSearch1 = false;
   public static boolean generationResidue1 = false;
   public static boolean generationOrbbox1 = false;
   public static float generationPoisonHeal1 = 0.3F;
   public static float generationMobHealing1 = 0.0F;
   public static float generationAttackSpeed1 = 1.0F;
   private static final String GEN0_CATEGORY2 = "parasite_generation_02";
   public static int generationTime2 = 45000;
   public static float generationCOTH2 = 0.65F;
   public static boolean generationSpecialM2 = false;
   public static boolean generationSprinting2 = true;
   public static boolean generationLookWalls2 = false;
   public static boolean generationAdaptation2 = false;
   public static boolean generationDamageCap2 = false;
   public static boolean generationMiniDamage2 = true;
   public static boolean generationWaterLeap2 = false;
   public static boolean generationBlockSearch2 = false;
   public static boolean generationResidue2 = false;
   public static boolean generationOrbbox2 = false;
   public static float generationPoisonHeal2 = 1.0F;
   public static float generationMobHealing2 = 0.5F;
   public static float generationAttackSpeed2 = 1.0F;
   private static final String GEN0_CATEGORY3 = "parasite_generation_03";
   public static int generationTime3 = 72000;
   public static float generationCOTH3 = 1.0F;
   public static boolean generationSpecialM3 = false;
   public static boolean generationSprinting3 = true;
   public static boolean generationLookWalls3 = false;
   public static boolean generationAdaptation3 = true;
   public static boolean generationDamageCap3 = true;
   public static boolean generationMiniDamage3 = true;
   public static boolean generationWaterLeap3 = true;
   public static boolean generationBlockSearch3 = false;
   public static boolean generationResidue3 = false;
   public static boolean generationOrbbox3 = false;
   public static float generationPoisonHeal3 = 1.5F;
   public static float generationMobHealing3 = 1.0F;
   public static float generationAttackSpeed3 = 0.9F;
   private static final String GEN0_CATEGORY4 = "parasite_generation_04";
   public static int generationTime4 = 72000;
   public static float generationCOTH4 = 1.0F;
   public static boolean generationSpecialM4 = true;
   public static boolean generationSprinting4 = true;
   public static boolean generationLookWalls4 = true;
   public static boolean generationAdaptation4 = true;
   public static boolean generationDamageCap4 = true;
   public static boolean generationMiniDamage4 = true;
   public static boolean generationWaterLeap4 = true;
   public static boolean generationBlockSearch4 = false;
   public static boolean generationResidue4 = true;
   public static boolean generationOrbbox4 = false;
   public static float generationPoisonHeal4 = 2.0F;
   public static float generationMobHealing4 = 2.0F;
   public static float generationAttackSpeed4 = 0.7F;
   private static final String GEN0_CATEGORY5 = "parasite_generation_05";
   public static int generationTime5 = 72000;
   public static float generationCOTH5 = 1.0F;
   public static boolean generationSpecialM5 = true;
   public static boolean generationSprinting5 = true;
   public static boolean generationLookWalls5 = true;
   public static boolean generationAdaptation5 = true;
   public static boolean generationDamageCap5 = true;
   public static boolean generationMiniDamage5 = true;
   public static boolean generationWaterLeap5 = true;
   public static boolean generationBlockSearch5 = true;
   public static boolean generationResidue5 = true;
   public static boolean generationOrbbox5 = true;
   public static float generationPoisonHeal5 = 2.5F;
   public static float generationMobHealing5 = 3.0F;
   public static float generationAttackSpeed5 = 0.5F;

   private static void initGeneralSistemsConfig(Configuration cfg) {
      cfg.addCustomCategoryComment("configuration_systems", "System configuration \nVersion:1.10.9\n \nPotions IDs \nsrparasites:coth \nsrparasites:fear \nsrparasites:antimall \nsrparasites:bleed \nsrparasites:corrosive \nsrparasites:viral \nsrparasites:rage \nsrparasites:repel \nsrparasites:senses \nsrparasites:prey \nsrparasites:debar \nsrparasites:needler \nsrparasites:foster \nsrparasites:link \n ");
      String relayScanDesc = " \n Relay Scanner configuration:\n - Cooldown controls how long before the Relay can scan again.\n - Debug Glow makes srparasites mobs glow for 10 seconds after a scan. \n";
      relayScannerCooldownSeconds = cfg.getInt("Relay Scanner Cooldown", "configuration_systems", relayScannerCooldownSeconds, 0, 2147483640, "Cooldown (in seconds) before the Relay Controller can scan again." + relayScanDesc);
      relayScannerDebugGlow = cfg.getBoolean("Relay Scanner Debug Glow", "configuration_systems", relayScannerDebugGlow, "Set to true if you want the Relay scan to apply Glowing to srparasites mobs for 10 seconds (debug).");
      debugSpawner = cfg.getBoolean("Spawner Debug", "configuration_systems", debugSpawner, "Set to true to enable debug logging for the parasite spawner and for parasites to spawn glowing for one minute.");
      String evolutionPointDebugDesc = " \n Evolution point debug logging:\n - CSV logging writes point changes to srparasites_debug/evolution_points_dimX.csv inside the world save.\n - Console logging prints each point change to the server log.\n - Caller trace records the Java class/method/line that caused the point change.\n - These options are intended for testing and can affect performance on active worlds or servers. \n";
      debugEvolutionPointsCsv = cfg.getBoolean("Evolution Points CSV Debug", "configuration_systems", debugEvolutionPointsCsv, "Set to true to write evolution point changes to CSV files. Disabled by default." + evolutionPointDebugDesc);
      debugEvolutionPointsConsole = cfg.getBoolean("Evolution Points Console Debug", "configuration_systems", debugEvolutionPointsConsole, "Set to true to print evolution point changes to the console/log. Enabled by default.");
      debugEvolutionPointsCallerTrace = cfg.getBoolean("Evolution Points Caller Trace Debug", "configuration_systems", debugEvolutionPointsCallerTrace, "Set to true to record the Java caller class/method/line for each point change. Can be expensive.");
      String guiDistortionExtendedDesc = " \n Extended distortion configuration:\n - World Text controls extra non-menu text distortion hooks.\n - The options below control which additional text elements can be distorted.\n - Chat currently affects normal player chat only.\n - Potion HUD is WIP / not implemented yet. \n";
      guiDistortionAffectsWorldText = cfg.getBoolean("GUI Distortion Affects World Text", "configuration_systems", guiDistortionAffectsWorldText, "If true, nearby distortion can also affect selected non-menu text hooks." + guiDistortionExtendedDesc);
      guiDistortionAffectsItemTooltips = cfg.getBoolean("GUI Distortion Affects Item Tooltips", "configuration_systems", guiDistortionAffectsItemTooltips, "If true, nearby distortion can scramble item names and tooltip text.");
      guiDistortionAffectsChat = cfg.getBoolean("GUI Distortion Affects Chat", "configuration_systems", guiDistortionAffectsChat, "If true, nearby distortion can scramble normal player chat messages.");
      guiDistortionAffectsSigns = cfg.getBoolean("GUI Distortion Affects Signs", "configuration_systems", guiDistortionAffectsSigns, "If true, nearby distortion can scramble in-world sign text.");
      guiDistortionAffectsPotionHud = cfg.getBoolean("GUI Distortion Affects Potion HUD", "configuration_systems", guiDistortionAffectsPotionHud, "If true, nearby distortion can scramble potion effect names and timers in the inventory HUD | WIP/not implimented yet.");
      guiDistortionAffectsItemHighlight = cfg.getBoolean("GUI Distortion Affects Item Highlight", "configuration_systems", guiDistortionAffectsItemHighlight, "If true, nearby distortion can scramble the selected-item name shown above the hotbar.");
      guiDistortionAffectsSubtitles = cfg.getBoolean("GUI Distortion Affects Subtitles", "configuration_systems", guiDistortionAffectsSubtitles, "If true, nearby distortion can scramble subtitles.");
   }

   public static int getScannerCooldownTicks() {
      int s = Math.max(0, relayScannerCooldownSeconds);
      return s * 20;
   }

   private static void initreinforcementSystemConfig(Configuration cfg) {
      String RSdescription = " \n When a parasite is killed, there is a chance for it to call reinforcements, this means that\n a Beckon will spawn nearby and will help in the fight.\n \n The Beckon has different stages and that will tell how many and which parasites it will spawn.";
      String equipS = " Ex. \"head;minecraft:iron_helmet;0.1\"  Where: \n \"head\" is for the slot (head, chest, legs, feet), \n \"minecraft:iron_helmet\" is for the item, \n \"0.1\" is for the chance to ignore block damage (1 = 100%). \n";
      String growingBeckon = " Ex. \"1;3\"  Where: \n \"1\" is for the dimension, \n \"3\" is for the stage it cannot grow up. \n";
      cfg.addCustomCategoryComment("reinforcement_system", "Reinforcement System" + RSdescription);
      rsEnabled = cfg.getBoolean("Reinforcement System Enabled", "reinforcement_system", rsEnabled, "Set to false if you want to disable the Reinforcement System.");
      rschance = cfg.getFloat("Reinforcement System Chance", "reinforcement_system", rschance, 0.0F, 1.0F, "Chance (1 = 100%) to spawn a Beckon (This is ignored if Evolution Phases are enabled, it has its own option).");
      rsSounds = cfg.getBoolean("Reinforcement System Sounds", "reinforcement_system", rsSounds, "Set to false if you want to disable the Reinforcement System Sounds \n (A bell sound is played when a Beckon is summoned or when it grew up to the next stage).");
      rsBlockI = cfg.getBoolean("Reinforcement System Infestation", "reinforcement_system", rsBlockI, "Set to false if you want to disable the Reinforcement System Block Infestation.");
      rsBlockIMaxH = cfg.getFloat("Reinforcement System Hardness", "reinforcement_system", rsBlockIMaxH, 0.01F, 100.0F, "Max Hardness of the block it can infest.");
      rsPlayer = cfg.getBoolean("Reinforcement System Player Only", "reinforcement_system", rsPlayer, "Set to true if you want the Reinforcement System to only be activated by the Players.");
      blockBList = cfg.getStringList("Reinforcement System Blocks BlackList", "reinforcement_system", blockBList, "List of block that can't be infested, Ex: \"minecraft:stonebrick\" or just \"minecraft\" for a whole mod");
      blockBListWhite = cfg.getBoolean("Reinforcement System Blocks BlackList Inverted", "reinforcement_system", blockBListWhite, "Set to true if you want to use the list as a WhiteList.");
      optionalBlockDirt = cfg.getString("Reinforcement System Revert Block", "reinforcement_system", optionalBlockDirt, "What the infested block turns into when the Beckons die, meta value important");
      optionalBlockRubble = cfg.getString("Reinforcement System Revert Block 2", "reinforcement_system", optionalBlockRubble, "What the infested block 2 turns into when the Beckons die, meta value important");
      rsBlockLight = cfg.getInt("Reinforcement System Block Light Level", "reinforcement_system", rsBlockLight, 0, 16, "If the light level is higher than this, the block will not spread.");
      rsVenkrolChance = cfg.getInt("Reinforcement System Block Residue Chance", "reinforcement_system", rsVenkrolChance, 0, 2147483640, "One in X to spawn a Beckon on the Infested Block Residue (random tick) (This value is ignored if Evolution Phases are enabled, it has its own option).");
      rsBlockParticleS = cfg.getFloat("Reinforcement System Particle Spore Chance", "reinforcement_system", rsBlockParticleS, 0.0F, 1.0F, "Chance (1 = 100%) to spawn spore particle in an infested block (if available, every tick).");
      rsBlockParticleF = cfg.getFloat("Reinforcement System Particle Fog Chance", "reinforcement_system", rsBlockParticleF, 0.0F, 1.0F, "Chance (1 = 100%) to spawn fog particle in an infested block ((if available, every tick).");
      rsCooldown = cfg.getInt("Reinforcement System Cooldown", "reinforcement_system", rsCooldown, 1, 2147483640, "Cooldown (in seconds) for the Reinforcement System spawning Beckons.");
      maximumStageList = cfg.getStringList("Reinforcement System Maximum Stage", "reinforcement_system", maximumStageList, "Maximum Stage a Beckon can grow up in a Dimension." + growingBeckon);
      rsIgnoreCooldownAtSpawn = cfg.getBoolean("Reinforcement System Ignore Cooldown", "reinforcement_system", rsIgnoreCooldownAtSpawn, "Set to false if you don't want the Beckons to ignore their summoning cooldown.when spawning.");
      rsSky = cfg.getBoolean("Reinforcement System Sky", "reinforcement_system", rsSky, "Set to true if you want Beckons to only spawn if the position can see the sky (only those who are called by the death of a parasite).");
      rsSkyResidue = cfg.getBoolean("Reinforcement System Sky Residue", "reinforcement_system", rsSkyResidue, "Set to true if you want Beckons to only spawn if the position can see the sky (from residue blocks).");
      rsResidueY = cfg.getInt("Reinforcement System Block Residue Y", "reinforcement_system", rsResidueY, 0, 300, "If the y value of the block is below this, Beckons will not spawn from it.");
      rsVenkrolEmpty = (double)cfg.getFloat("Reinforcement System Infestation Spawning Beckons", "reinforcement_system", (float)rsVenkrolEmpty, 0.0F, 1.0F, "Chance (1 = 100%) to spawn a Beckon in Infested Blocks (S!=1) if no Beckon is around, to further infest the land.");
      rsBlockRevertStage = cfg.getInt("Reinforcement System Block Revert Stage", "reinforcement_system", rsBlockRevertStage, 1, 3, "If a Beckon is killed on an Infested block, the block will start a chain reaction and revert back all connected blocks if the meta of the block is less than or equal to this value AND the stage of the Beckon is greater than or equal to the meta value .");
   }

   private static void initmergeConfig(Configuration cfg) {
      String MergeDescription = " \n The Assimilated have the ability to learn from their battles and if the conditions are met, they will \n start to melt until they're some Moving Flesh \n If 2 of these things meet, they will fuse together and grow, if they get big enough they will spawn \n a mob from the Mob List.\n \n Conditions for the Assimilated to turn into Moving Flesh: \n \n -The first condition: the Assimilated needs to reach the primitive killcount. \n -The second condition: it needs to be next to 3 more Assimilated, regardless of their killcount/specie \n OR it needs to be next to a Moving Flesh. \n If the Assimilated with the killcount is next to atleast 3 more Assimilated, the four of them will start \n to melt BUT if it is next to a Moving flesh, only it will start to melt.";
      String mergeS = " Ex. \"minecraft:zombie;11\"  Where: \n \"minecraft:zombie\" is for the entity, \n \"11\" is for the value the entity has (value must be an integer). \n Each Assimilated has a value, the value then passes to the Moving Flesh and when 2 Moving Flesh merge together both values will add up\n If the value matches one in the list, the corresponding entity will spawn, else it will be a random one. \n";
      String mergeI = " Ex. \"srparasites:infhuman;22\"  Where: \n \"srparasites:infhuman\" is for the entity (only works for Assimilated versions minus Big Spider, Enderdragon), \n \"22\" is for the value the Moving Flesh will have (value must be an integer). \n";
      cfg.addCustomCategoryComment("merge_System", "Merge System" + MergeDescription);
      mergeRandom = cfg.getBoolean("Merge System Random", "merge_System", mergeRandom, "Set to false if you don't want to spawn random mobs from the Mob List (values will be used).");
      mergeHealth = (double)cfg.getFloat("Merge System Mob Health", "merge_System", (float)mergeHealth, 0.0F, 1.0F, "Amount of health (1 = 100%) the mob spawns with.");
      mergeMobTable = cfg.getStringList("Merge System Mob List", "merge_System", mergeMobTable, "Mob list used in the merge system to spawn mobs." + mergeS);
      mergeInfValues = cfg.getStringList("Merge System Assimilated Values", "merge_System", mergeInfValues, "Assimilated mob list with their values used in the merge system to spawn mobs." + mergeI);
   }

   private static void initstatuseffectsConfig(Configuration cfg) {
      String helper = " Where: \n \"minecraft:stone\" is the item, \n \"0.1\" is the chance to apply the effect (1=100%), \n \"200\" is the duration of the effect in seconds. \n Right click an entity to give it Camouflage. \n";
      String description = " \n Fear.\n \n COTH.\n \n Needler.\n \n Bleeding.\n \n Camouflage";
      cfg.addCustomCategoryComment("status_effects", "Status effects of the mod" + description);
      fearActive = cfg.getBoolean("Fear Acivated", "status_effects", fearActive, "Set to false if you dont want the Fear effect to work");
      fearUnfair = cfg.getBoolean("Fear Ground", "status_effects", fearUnfair, "Set to false if fear should work by true air state ");
      fearFallDamage = cfg.getFloat("Fear Fall Damage Multiplier", "status_effects", fearFallDamage, 0.0F, 100.0F, "Fear fall damage multiplier, multiplied by the amp.");
      fearAirDamage = cfg.getFloat("Fear Air Damage Multiplier", "status_effects", fearAirDamage, 0.0F, 100.0F, "Fear air damage multiplier, multiplied by the amp.");
      fearBlockChance = cfg.getFloat("Fear Block Fail Chance", "status_effects", fearBlockChance, 0.0F, 1.0F, "Chance (1 = 100%) to fail using a block under the Fear status effect (with an amplifier of 2 and up) - WARNING - EXPERIMENTAL.");
      fearItemChance = cfg.getFloat("Fear Item Fail Chance", "status_effects", fearItemChance, 0.0F, 1.0F, "Chance (1 = 100%) to to fail using an item under the Fear status effect (with an amplifier of 3 and up) - WARNING - EXPERIMENTAL.");
      fearInvChance = cfg.getFloat("Fear Inventory Fail Chance", "status_effects", fearInvChance, 0.0F, 1.0F, "Chance (1 = 100%) to to fail to open the inventory under the Fear status effect (with an amplifier of 4 and up) - WARNING - EXPERIMENTAL.");
      fearItemBlackList = cfg.getStringList("Fear Item BlackList", "status_effects", fearItemBlackList, "Items that wont be affected by this effect, Ex: \"minecraft:flint_and_steel\" or just \"minecraft\" for a whole mod");
      fearItemBlackListWhite = cfg.getBoolean("Fear Item BlackList Inverted", "status_effects", fearItemBlackListWhite, "Set to true if you want to use the list as a WhiteList.");
      cothActive = cfg.getBoolean("COTH Acivated", "status_effects", cothActive, "Set to false if you dont want the COTH effect to work");
      cothPlayer = cfg.getBoolean("COTH Player", "status_effects", cothPlayer, "Set to false if you dont want COTH to work on Players");
      COTHVictimParasite = cfg.getStringList("COTH Assimilated Transformation", "status_effects", COTHVictimParasite, "Table that will be used for converting mobs, the Rupter will also be using this");
      COTHImmuneList = cfg.getStringList("COTH Mob Immune Mob List", "status_effects", COTHImmuneList, "Mobs that are immune to the COTH effect, Ex: \"minecraft:zombie\" or just \"minecraft\" for a whole mod");
      COTHImmuneListWhite = cfg.getBoolean("COTH Mob Immune Mob List Inverted", "status_effects", COTHImmuneListWhite, "Set to true if you want to use the list as a WhiteList.");
      cothAura = cfg.getInt("COTH Aura", "status_effects", cothAura, 0, 10, "Set to false if you dont want the effect to spread from mob to mob");
      cothConvert = cfg.getFloat("COTH Convert At Kill", "status_effects", cothConvert, 0.0F, 1.0F, "Chance (1 = 100%) for any parasite to convert its victim when killed (only if the victim is under COTH effect).");
      cothInfected = cfg.getFloat("Version Assimilated COTH", "status_effects", cothInfected, 0.0F, 1.0F, "Chance (1 = 100%) to infect with COTH per hit.");
      cothHijacked = cfg.getFloat("Version Hijacked COTH", "status_effects", cothHijacked, 0.0F, 1.0F, "Chance (1 = 100%) to infect with COTH per hit.");
      cothFeral = cfg.getFloat("Version Feral COTH", "status_effects", cothFeral, 0.0F, 1.0F, "Chance (1 = 100%) to infect with COTH per hit.");
      cothCrude = cfg.getFloat("Version Crude COTH", "status_effects", cothCrude, 0.0F, 1.0F, "Chance (1 = 100%) to infect with COTH per hit.");
      cothPrimitive = cfg.getFloat("Version Primitive COTH", "status_effects", cothPrimitive, 0.0F, 1.0F, "Chance (1 = 100%) to infect with COTH per hit.");
      cothAdapted = cfg.getFloat("Version Adapted COTH", "status_effects", cothAdapted, 0.0F, 1.0F, "Chance (1 = 100%) to infect with COTH per hit.");
      cothPure = cfg.getFloat("Version Pure COTH", "status_effects", cothPure, 0.0F, 1.0F, "Chance (1 = 100%) to infect with COTH per hit.");
      cothUnhide = cfg.getFloat("COTH Health Threshold", "status_effects", cothUnhide, 0.0F, 1.0F, "Below this health threshold, the victim will attempt to unhide (if available).");
      cothLootDisable = cfg.getBoolean("COTH Looting", "status_effects", cothLootDisable, "Set to false if you want mobs with COTH to drop loot (This is ignored if Evolution Phases are enabled, it has its own option)");
      COTHPopping = cfg.getBoolean("The Rot Consumes", "status_effects", COTHPopping, "Dying while COTH is at amp 2 (III) causes players to infest the ground below them. Disabled by default.");
      bleedingDamage = cfg.getFloat("Bleeding Damage", "status_effects", bleedingDamage, 0.0F, 1.0F, "Damage (1 = 100%) this effect will deal (victims total health).");
      bleedingDamageCap = cfg.getFloat("Bleeding Damage Limit", "status_effects", bleedingDamageCap, 0.0F, 1000.0F, "Maximum damage that this effect will inflict.");
      corroValue = cfg.getInt("Corrosive Damage Value", "status_effects", corroValue, 0, 100000, "Amount of damage your armor will receive under this effect.");
      corrNot = (double)cfg.getFloat("Corrosive Percentage To Work", "status_effects", (float)corrNot, 0.0F, 1.0F, "If the durability of the armor is below this threshold, the effect will not work.");
      viralEnable = cfg.getBoolean("Viral Acivated", "status_effects", viralEnable, "Set to false if you dont want the viral effect");
      viralAmount = cfg.getFloat("Viral Multiplier", "status_effects", viralAmount, 0.0F, 100.0F, "This value will be multiplied by the amplifier and then multiplied by the damage which will be added to the total damage.");
      rageEnable = cfg.getBoolean("Rage Acivated", "status_effects", rageEnable, "Set to false if you dont want parasites to spawn/give the rage effect");
      rageDamage = (double)cfg.getFloat("Enraged Damage", "status_effects", (float)rageDamage, 0.0F, 100.0F, "(1 = 100%) How much this effect will increase damage.");
      rageSpeed = (double)cfg.getFloat("Enraged Speed", "status_effects", (float)rageSpeed, 0.0F, 100.0F, "(1 = 100%) How much this effect will increase speed.");
      COTHItemPrevent = cfg.getStringList("Camouflage Item List", "status_effects", COTHItemPrevent, "List of items that can prevent an entity form getting COTH. Ex. \"minecraft:stone;0.1;200\" " + helper);
      needlerDamage = cfg.getFloat("Needler Damage", "status_effects", needlerDamage, 0.0F, 1.0F, "Damage (1 = 100%) this effect will deal (victims total health) by reaching high amplifier.");
      needlerTerminal = cfg.getInt("Needler Terminal Amplifier", "status_effects", needlerTerminal, 0, 100, "Mobs reaching this amplfifier will explode.");
      needlerImmuneList = cfg.getStringList("Needler Immune Mob List", "status_effects", needlerImmuneList, "Mobs that are immune to the Needler effect, Ex: \"minecraft:zombie\" or just \"minecraft\" for a whole mod");
      needlerImmuneListWhite = cfg.getBoolean("Needler Immune Mob List Inverted", "status_effects", needlerImmuneListWhite, "Set to true if you want to use the list as a WhiteList.");
      needlerMaxDamPlayer = cfg.getFloat("Needler Maximum Damage Player", "status_effects", needlerMaxDamPlayer, 0.0F, 2.0E9F, "Maximum damage this effect will inflict to the player.");
      needlerMaxDamMonster = cfg.getFloat("Needler Maximum Damage Monster", "status_effects", needlerMaxDamMonster, 0.0F, 2.0E9F, "Maximum damage this effect will inflict to the Monster.");
      adapsChance = (double)cfg.getFloat("Link Chance", "status_effects", (float)adapsChance, 0.0F, 1.0F, "(1 = 100%) Chance to send their adaptation on death (multiplied by the amp + 1).");
      parateMuch = (double)cfg.getFloat("Parate Value", "status_effects", (float)parateMuch, 0.0F, 10.0F, "(1 = 100%) How much of the attributes the parasite will absorb from its victim's attributes by killing it, affected by amplifier by multiplying it.");
      hijackHealth = cfg.getFloat("Hijacked Health Required", "status_effects", hijackHealth, 0.0F, 1.0F, "Mobs with equal or lower percentage of health may be converted to hijacked versions.");
      HIJACKVictimParasite = cfg.getStringList("Hijacked Transformation", "status_effects", HIJACKVictimParasite, "Table that will be used for hijacking mobs.");
      pivotDamageRHost = cfg.getFloat("Pivot Damage Sent", "status_effects", pivotDamageRHost, 0.0F, 1.0F, "Amount of damage % it will be sent to the Rooter, affected by amplifier.");
      pivotDamageRNotHost = cfg.getFloat("Pivot Damage Left", "status_effects", pivotDamageRNotHost, 0.0F, 1.0F, "Amount of damage % that will not be removed by the Rooter.");
      pivotPointMultiplier = cfg.getInt("Pivot Point Gained Multiplier", "status_effects", pivotPointMultiplier, 1, 100, "Point multiplier, used in Evolution Phases, affected by amplifier.");
      parasiteKillingReduction = cfg.getFloat("Parasite Damage Reduction", "status_effects", parasiteKillingReduction, 0.0F, 1.0F, "Amount of damage % it will be reduced, affected by amplifier + 1, to potion the following potion effects: Primitive, Adapted, Pure, Feral, Crude, Nexus.");
      muscleoutDamageOut = cfg.getFloat("MuscleOut Value", "status_effects", muscleoutDamageOut, 0.0F, 1.0F, "Damage reduced % while on this effect, multiplied by amplifier.");
   }

   private static void initevolutionConfig(Configuration cfg) {
      String evolutionDescription = " \n If Evolution Phases is true, the current phase will dictate if a parasite can spawn naturally \n in the world and by reaching some phases, they will unlock some bonuses\n *Spawnrates are not affected by the Phases\n  \n -> Phase 0:\n    -Buglins spawn naturally\n    -Parasites will ignore sunlight when spawning naturally\n  \n -> Phase 1:\n    -Rupters spawn naturally, with a hit and run behavior\n    -Animals and mobs infected with COTH will not mutate unless forced to low health\n    \n -> Phase 2:\n    -Assimilated versions spawn naturally\n    -Rupters will now attack as normal\n    \n -> Phase 3:\n    -Reinforcement system is unlocked\n    -Beckons will slowly grow to Stage II and beyond\n    -The passive point gaining is now active\n \t -Mobs with COTH will stop dropping loot\n    \n -> Phase 4:\n    -Normal growth to Beckons Stage II, but will slowly grow to Stage III\n    -Passive point gaining recieves a buff to the number gaining\n    -Reinforcement system chance increased\n \t -Buglins will stop spawning naturally\n\t -No more fishing\n    \n -> Phase 5:\n    -Passive point gaining recieves a buff to the number gaining\n    -Players sleep penalty points increased\n    -Normal growth to Beckons Stage III but will slowly grow  to Stage IV\n    -Feral versions spawn naturally\n    -COTH hidden mobs are now dropping their disguise\n    -Beckons will ignore summoning cooldown when spawning\n    -Reinforcement system chance increased\n    \n -> Phase 6:\n    -Normal growth to Beckons Stage IV\n    -Passive point gaining recieves a buff to the number gaining\n    -Assimilated versions and lower tier parasites will stop spawning naturally\n    -Mobs have a chance to spawn with COTH now\n    -Crop growth is now partially stunted\n    -Reinforcement system chance increased\n    \n -> Phase 7:\n    -Chance for a mob to spawn with COTH increased\n    -Passive point gaining recieves a buff to the number gaining\n    -Crop growth is now partially stunted\n    -Reinforcement system chance increased\n    \n -> Phase 8:\n    -Passive point gaining recieves a buff to the number gaining\n    -Chance for a mob to spawn with COTH increased\n    -Crop growth is now partially stunted\n    -Reinforcement system chance increased\n    \n    \n \n To reduce their evolution phase you need to craft Lure Blocks";
      cfg.addCustomCategoryComment("parasite_evolution_phases", "Evolution Phases" + evolutionDescription);
      String exa = " Where: \n \"1\" is the dimension, \n \"8\" is the evolution phase,\n \"10\" is the number of points parasites will have, if the phase is -1 these points will be negative (Set the points above 0 if the phase is -1 or -2)\n Parasites will not spawn and can't earn points if the phase is -2";
      String exa22 = " Where: \n \"1\" is the dimension, \n \"8\" is the evolution phase,\n \"10\" is the parasite ID \n\n List of IDs:\n 1 Primitive Longarms\n 2 Assimilated Big Spider\n 3 Heavy Carrier\n 4 Primitive Yelloweye\n 5 Buglin\n 6 Assimilated Human\n 7 Primitive Manducator\n 8 Primitive Summoner\n 9 Overseer\n 10 Primitive Reeker\n 11 Flying Carrier\n 12 Rupter\n 13 Assimilated Cow\n 14 Assimilated Sheep\n 15 Assimilated Wolf\n 16 Beckon Stage I\n 17 Primitive Bolster\n 18 Beckon Stage II\n 19 Beckon Stage III\n 20 Ancient Overlord\n 21 Assimilated Wolf Head\n 22 Assimilated Sheep Head\n 23 Moving Flesh\n 24 Ancient Dreadnaut\n 25 Vigilante\n 26 Assimilated Pig\n 27 Assimilated Villager\n 28 Assimilated Cow Head\n 29 Kyphosis\n 30 Sentry\n 31 Assimilated Pig Head\n 32 Assimilated Villager Head\n 33 Warden\n 34 Ancient Drop Pod\n 35 Ancient Dreadnaut Tentacle\n 36 Worker\n 37 Primitive Tozoon\n 38 Primitive Arachnida\n 39 Incomplete Form Small\n 40 Assimilated Adventurer\n 41 Beckon Stage IV\n 42 Beckon Stage V\n 43 Incomplete Form Medium\n 44 Assimilated Horse\n 45 Assimilated Horse Head\n 46 Assimilated Human Head\n 47 Light Bomber\n 48 Host\n 49 Assimilated Bear\n 50 Marauder\n 51 Adapted Longarms\n 52 Adapted Manducator\n 53 Adapted Summoner\n 54 Adapted Reeker\n 55 Adapted Yelloweye\n 56 Adapted Bolster\n 57 Adapted Tozoon\n 58 Adapted Arachnida\n 59 Assimilated Enderman\n 60 Grunt\n 61 \n 62 Crux\n 63 Heed\n 64 Assimilated Enderdragon\n 65 Heavy Bomber\n 66 Primitive Devourer\n 67 VoidWalker\n 68 Awakaned Dreadnaut\n 69 Assimilated Enderman Head\n 70 Assimilated Enderdragon Head\n 71 Assimilated Adventurer Head\n 72 Seizer\n 73 Dispatcher Stage I\n 74 Dispatcher Tentacle\n 75 Herd\n 76 Mangler\n 77 Dispatcher Stage II\n 78 Dispatcher Stage III\n 79 Dispatcher Stage IV\n 80 Thrall\n 81 Adapted Devourer\n 82 Seeker\n 83 Focused Longarms\n 84 Monarch\n 85 Bogle\n 86 Wraith\n 87 Haunter\n 88 Colony Carrier\n 89 Succor\n 90 Architect\n 91 Gnat\n 92 Primitive Vermin\n 93 Feral Cow\n 94 Feral Enderman\n 95 Feral Horse\n 96 Feral Human\n 97 Feral Pig\n 98 Feral Sheep\n 99 Feral Villager\n 300 Feral Wolf\n 301 Hijacked Golem\n 302 Hijacked Blaze\n 303 Hijacked Skeleton\n 304 Light Carrier\n 305 \n 306 Feral Bear\n 307 Assimilated Squid\n 308 Worm\n 309 Draconite";
      useEvolution = cfg.getBoolean("Evolution Phases", "parasite_evolution_phases", useEvolution, "Set to false if you dont want to use evolution phases.");
      damageStationaryRS = cfg.getBoolean("Damage Deterrent RS", "parasite_evolution_phases", damageStationaryRS, "Set to false if you don't want Deterrents to die if the RS chance is 0.");
      phaseCustomSpawner = cfg.getBoolean("Evolution Custom Spawner", "parasite_evolution_phases", phaseCustomSpawner, "Set to false if you want to use Vanilla Spawner (parasite mob cap will not work if set to false).");
      evolutionNodeUnlock = (byte)cfg.getInt("Phase Node Unlock", "parasite_evolution_phases", evolutionNodeUnlock, 0, 11, "From this phase on, Nodes are unlocked.");
      evolutionColonyUnlock = (byte)cfg.getInt("Phase Colony Unlock", "parasite_evolution_phases", evolutionColonyUnlock, 0, 11, "From this phase on, Colonies are unlocked.");
      evolutionSleepDenied = (byte)cfg.getInt("Phase Sleep Point Multiplier", "parasite_evolution_phases", evolutionSleepDenied, 0, 11, "From this phase on, each time you sleep, the points obtained by sleeping will be multiplied by 5.");
      evolutionAssimilatedDehiding = (byte)cfg.getInt("Phase Assimilation Stop Hiding", "parasite_evolution_phases", evolutionAssimilatedDehiding, 0, 11, "From this phase on, Assimilated versions will stop hiding.");
      evolutionMudoAttack = (byte)cfg.getInt("Phase Rupter Stop Hiding", "parasite_evolution_phases", evolutionMudoAttack, 0, 11, "From this phase on, Rupters will stop running away from other mobs and they will directly covert.");
      evolutionBeckonIgnoreCooldown = (byte)cfg.getInt("Phase Beckon Summoning Cooldown", "parasite_evolution_phases", evolutionBeckonIgnoreCooldown, 0, 11, "From this phase on, Beckons will ignore their summoning cooldown when spawning.");
      evolutionSpawningIgnoreSunlight = (byte)cfg.getInt("Phase Parasites Ignore Sunlight", "parasite_evolution_phases", evolutionSpawningIgnoreSunlight, 0, 11, "From this phase on, Parasites will ignore sunlight when  spawning naturally.");
      evolutionDimStart = cfg.getStringList("Evolution Phases Dimension Starting Phase List", "parasite_evolution_phases", evolutionDimStart, "List of dimensions that will start at a specific Evolution phase. Ex. \"1;8;10\"" + exa);
      evolutionDimGain = cfg.get("parasite_evolution_phases", "Evolution Phases Point Gain Blacklist", evolutionDimGain, "Parasites cannot earn points in these dimensions").getIntList();
      evolutionDimGainInverted = cfg.getBoolean("Evolution Phases Point Gain Blacklist Inverted", "parasite_evolution_phases", evolutionDimGainInverted, "Set to true if you want to use the list as a WhiteList.");
      evolutionDimLoss = cfg.get("parasite_evolution_phases", "Evolution Phases Point Loss Blacklist", evolutionDimLoss, "Parasites cannot lose points in these dimensions").getIntList();
      evolutionDimLossInverted = cfg.getBoolean("Evolution Phases Point Loss Blacklist Inverted", "parasite_evolution_phases", evolutionDimLossInverted, "Set to true if you want to use the list as a WhiteList.");
      evolutionPointCap = (byte)cfg.getInt("Point gain cap", "parasite_evolution_phases", evolutionPointCap, 0, Integer.MAX_VALUE, "The maximum amount of points parasites can earn in one singular action. This is multiplied by 0.5x for Easy, 1x for Normal, and 1.5x for hard");
      evolutionCothStopLoot = (byte)cfg.getInt("Phase Loot Denied", "parasite_evolution_phases", evolutionCothStopLoot, 0, 11, "From this phase on, mobs with COTH will not drop loot anymore.");
      evolutionStopFishing = (byte)cfg.getInt("Phase Fishing Denied", "parasite_evolution_phases", evolutionStopFishing, 0, 11, "From this phase on, fishing will not give you loot anymore.");
      evolutionParasiteLock = cfg.getStringList("Evolution Parasite Lock List", "parasite_evolution_phases", evolutionParasiteLock, "List of parasites that are unlocked when an evolution phase is reached. If a parasite is locked it cannot spawn naturallyEx. \"1;8;10\"" + exa22);
      evolutionParasiteLockMessage = cfg.getString("Evolution Parasite Lock Message", "parasite_evolution_phases", evolutionParasiteLockMessage, "Message sent to all players when a parasite is unlocked");
      defaultEvoPhase = (byte)cfg.getInt("Default Phase Start", "parasite_evolution_phases", defaultEvoPhase, -2, 10, "Default initial phase value for dimensions.");
      defaultEvoPoints = cfg.getInt("Default Points Start", "parasite_evolution_phases", defaultEvoPoints, -2147483640, 2147483640, "Default initial points for dimensions.");
      evolutionOneMind = (byte)cfg.getInt("Phase Collective Consciousness", "parasite_evolution_phases", evolutionOneMind, -1, 11, "From this phase on, One Mind will be active.");
      blackListedDimensionsEPP = cfg.get("parasite_evolution_phases", "Points Overtime WhiteList Dimensions", blackListedDimensionsEPP, "Parasites can only gain points overtime in these dimensions").getIntList();
      evolutionTotalKill = (byte)cfg.getInt("Phase Total Slaughter", "parasite_evolution_phases", evolutionTotalKill, -1, 11, "From this phase on, parasites will kill everything (not ignoring config options).");
      evolutionFeralNoSim = (byte)cfg.getInt("Phase Feral COTH", "parasite_evolution_phases", evolutionFeralNoSim, -1, 11, "From this phase on, COTH will spawn Feral versions instead of assimilated ones, if available.");
      evolutionNests = (byte)cfg.getInt("Phase Nest Unlock", "parasite_evolution_phases", evolutionNests, -1, 11, "From this phase on, Nests are unlocked.");
      evolutionDislodgment = (byte)cfg.getInt("Phase Dislodgment System", "parasite_evolution_phases", evolutionDislodgment, -1, 11, "From this phase on, Dislodgment System will be active.");
      evolutionParasiteAlwaysVariant = (byte)cfg.getInt("Phase Parasites Always Variant", "parasite_evolution_phases", evolutionParasiteAlwaysVariant, -1, 11, "From this phase on, Parasites will always spawn as a variant if available.");
      evolutionHives = (byte)cfg.getInt("Phase Hive Unlocked", "parasite_evolution_phases", evolutionHives, -1, 11, "From this phase on, Hives are unlocked.");
      evolutionNoParasiteHealing = (byte)cfg.getInt("Phase Healing Affected", "parasite_evolution_phases", evolutionNoParasiteHealing, -1, 11, "From this phase on, Healing is affected to non-parasites mobs.");
      evolutionNoParasiteHealingValue = cfg.getFloat("Phase Healing Affected Value", "parasite_evolution_phases", evolutionNoParasiteHealingValue, 0.0F, 1.0F, "Value of the healing .");
      evolutionPArasitesWithoutXP = (byte)cfg.getInt("Phase Parasites Without XP", "parasite_evolution_phases", evolutionPArasitesWithoutXP, -1, 11, "From this phase on, Parasites will no longer drop xp.");
      evolutionParasiteStatIncrease = (byte)cfg.getInt("Phase Parasites Stats Increase", "parasite_evolution_phases", evolutionParasiteStatIncrease, -1, 11, "From this phase on, Parasites will spawn with an increase of stats.");
      evolutionParasiteStatIncreaseValue = cfg.getFloat("Phase Parasites Stats Increase Value", "parasite_evolution_phases", evolutionParasiteStatIncreaseValue, 0.0F, 1.0F, "Parasite stats multiplier.");
      evolutionNoParasiteSpawnDenied = (byte)cfg.getInt("Phase Spawning Denied", "parasite_evolution_phases", evolutionNoParasiteSpawnDenied, -1, 11, "From this phase on, all non-parasites mobs will stop spawning naturally.");
      evolutionNoPlayerMultipler = cfg.getBoolean("Evolution No Players Gaining", "parasite_evolution_phases", evolutionNoPlayerMultipler, "True if parasites cannot gain points when there are no players in the world.");
      valueLossBlockStain = cfg.getInt("Value Loss Block Stain", "parasite_evolution_phases", valueLossBlockStain, 0, 1000000, "How many points parasites will lose when Infested Blocks type stain are mined.");
      valueLossBlockTrunk = cfg.getInt("Value Loss Block Trunk", "parasite_evolution_phases", valueLossBlockTrunk, 0, 1000000, "How many points parasites will lose when Infested Blocks type trunk are mined.");
      valueLossBlockRubble = cfg.getInt("Value Loss Block Rubble", "parasite_evolution_phases", valueLossBlockRubble, 0, 1000000, "How many points parasites will lose when Infested Blocks type rubble are mined.");
      valueKill = cfg.getInt("Value for kills", "parasite_evolution_phases", valueKill, 0, 1000000, "Number of Points gained each kill.");
      valueCOTH = cfg.getInt("Value for COTH", "parasite_evolution_phases", valueCOTH, 0, 1000000, "Number of Points gained when a mob with COTH reaches amp +2.");
      valueBlock = cfg.getInt("Value for blocks", "parasite_evolution_phases", valueBlock, 0, 1000000, "Number of Points gained when converting a block.");
      valueMerge = cfg.getInt("Value for Merging", "parasite_evolution_phases", valueMerge, 0, 1000000, "Number of Points gained when using the merge system to spawn Primitive Parasites.");
      valueEvolutionDespawn = cfg.getInt("Value for Despawning", "parasite_evolution_phases", valueEvolutionDespawn, 0, 1000000, "Number of Points gained when Adapted versions spawned from moving flesh despawn, set this value to 0 in you dont want adapted to despawn.");
   }

   private static void initevolutionM1Config(Configuration cfg) {
      String entry = " Ex. \"minecraft:zombie;1;3;90;0\"  Where: \n \"minecraft:zombie\" is the entity, \n \"1\" is the minimum group count. \n \"3\" is the maximum group count. \n \"90\" is spawn weight. \n";
      phaseSpawnEntryMinusne = cfg.getStringList("Phase -1 Spawn Entity List", "parasite_evolution_phases_-1", phaseSpawnEntryMinusne, "Entity List that will spawn at Phase 0." + entry);
      phaseOriginMinusOne = cfg.getInt("Phase -1 Emerging Infestation Vector", "parasite_evolution_phases_-1", phaseOriginMinusOne, 0, 2147483640, "Total number of EIVs in this Phase.");
      phaseLightlessMinusOne = cfg.getBoolean("Phase -1 Ignore Sunlight", "parasite_evolution_phases_-1", phaseLightlessMinusOne, "If True, Parasites will ignore sunlight when spawning naturally in this phase only if there is an active Vector.");
      phaseOriginMinusOnePenalty = (double)cfg.getFloat("Phase -1 EIV Health Multiplier", "parasite_evolution_phases_-1", (float)phaseOriginMinusOnePenalty, 0.0F, 1.0F, "Parasite growth multiplier for Vector Health.");
      phaseVectorMultBonusMinusOne = cfg.getInt("Phase -1 EIV Health Bonus", "parasite_evolution_phases_-1", phaseVectorMultBonusMinusOne, 1, 2147483640, "Health Multipler if EIVs are created in this phase.");
   }

   private static void initevolution0Config(Configuration cfg) {
      String entry = " Ex. \"minecraft:zombie;1;3;90;0\"  Where: \n \"minecraft:zombie\" is the entity, \n \"1\" is the minimum group count. \n \"3\" is the maximum group count. \n \"90\" is spawn weight. \n";
      phaseWarningZero = cfg.getString("Phase 0 Warning Message", "parasite_evolution_phases_0", phaseWarningZero, "Message sent to all players in the current world when parasites reach this Phase");
      sleepPenaltyZero = cfg.getInt("Phase 0 Sleep Penalty", "parasite_evolution_phases_0", sleepPenaltyZero, 0, 2147483640, "Number of Points gained when skipping the night.");
      phaseMaxParasiteIDZero = (byte)cfg.getInt("Phase 0 Maximum Parasite ID", "parasite_evolution_phases_0", phaseMaxParasiteIDZero, 0, 100, "If a parasite ID is equal to or greater than this number, the parasite will not spawn.");
      phaseCancelParasiteIDZero = (byte)cfg.getInt("Phase 0 Minimum Parasite ID", "parasite_evolution_phases_0", phaseCancelParasiteIDZero, 0, 100, "If a parasite ID is equal to or less than this number, the parasite will not spawn.");
      phaseScentBonusZero = cfg.getInt("Phase 0 Scent Death Bonus", "parasite_evolution_phases_0", phaseScentBonusZero, -100000, 1000, "Death bonus value used if parasite_collective_consciousness is enabled.");
      phaseScentReactionZero = (byte)cfg.getInt("Phase 0 Scent Reaction Bonus", "parasite_evolution_phases_0", phaseScentReactionZero, 0, 100, "Reaction bonus value used for a scent to go active.");
      phaseSpawnEntryZero = cfg.getStringList("Phase 0 Spawn Entity List", "parasite_evolution_phases_0", phaseSpawnEntryZero, "Entity List that will spawn at Phase 0." + entry);
      phaseOriginZero = cfg.getInt("Phase 0 Emerging Infestation Vector", "parasite_evolution_phases_0", phaseOriginZero, 0, 2147483640, "Total number of EIVs in this Phase.");
      phaseVectorPointCapZero = cfg.getInt("Phase 0 Vector Point Cap", "parasite_evolution_phases_0", phaseVectorPointCapZero, 0, 2147483640, "Point Cap Value for EIVs in this phase.");
      phaseVectorMultBonusZero = cfg.getInt("Phase 0 EIV Health Bonus", "parasite_evolution_phases_0", phaseVectorMultBonusZero, 1, 2147483640, "Health Multipler if EIVs are created in this phase.");
   }

   private static void initevolution1Config(Configuration cfg) {
      String entry = " Ex. \"minecraft:zombie;1;3;90;0\"  Where: \n \"minecraft:zombie\" is the entity, \n \"1\" is the minimum group count. \n \"3\" is the maximum group count. \n \"90\" is spawn weight. \n";
      phaseKillsOne = cfg.getInt("Phase 1 Points", "parasite_evolution_phases_1", phaseKillsOne, 0, 2147483640, "Number of Points required to reach Phase 1.");
      phaseVectorPointCapOne = cfg.getInt("Phase 1 Vector Point Cap", "parasite_evolution_phases_1", phaseVectorPointCapOne, 0, 2147483640, "Point Cap Value for EIVs in this phase.");
      phaseKillCountPlusOne = (double)cfg.getFloat("Phase 1 Killcount Plus", "parasite_evolution_phases_1", (float)phaseKillCountPlusOne, 0.0F, 100.0F, "Each second the killcount will go up by this amount.");
      phaseMaxParasiteIDOne = (byte)cfg.getInt("Phase 1 Maximum Parasite ID", "parasite_evolution_phases_1", phaseMaxParasiteIDOne, 0, 100, "If a parasite ID is equal to or greater than this number, the parasite will not spawn.");
      phaseCancelParasiteIDOne = (byte)cfg.getInt("Phase 1 Minimum Parasite ID", "parasite_evolution_phases_1", phaseCancelParasiteIDOne, 0, 100, "If a parasite ID is equal to or less than this number, the parasite will not spawn.");
      reinforcementSystemChanceOne = (double)cfg.getFloat("Phase 1 Reinforcement System Chance", "parasite_evolution_phases_1", (float)reinforcementSystemChanceOne, 0.0F, 1.0F, "Chance to spawn a Beckon when a parasite is killed.");
      beckonStageIGrowPenaltyOne = (double)cfg.getFloat("Phase 1 Nexus Stage I Grow Stunned", "parasite_evolution_phases_1", (float)beckonStageIGrowPenaltyOne, 0.0F, 1.0F, "Chance (1=100%) to failed to grow for Nexus SI.");
      beckonStageIIGrowPenaltyOne = (double)cfg.getFloat("Phase 1 Nexus Stage II Grow Stunned", "parasite_evolution_phases_1", (float)beckonStageIIGrowPenaltyOne, 0.0F, 1.0F, "Chance (1=100%) to failed to grow for Nexus SII.");
      beckonStageIIIGrowPenaltyOne = (double)cfg.getFloat("Phase 1 Nexus Stage III Grow Stunned", "parasite_evolution_phases_1", (float)beckonStageIIIGrowPenaltyOne, 0.0F, 1.0F, "Chance (1=100%) to failed to grow for Nexus SIII.");
      mobSpawningCOTHChanceOne = (double)cfg.getFloat("Phase 1 Mob Spawn With COTH", "parasite_evolution_phases_1", (float)mobSpawningCOTHChanceOne, 0.0F, 1.0F, "Chance (1=100%) for an entity to spawn with COTH (amp 0).");
      cropGrowStunnedOne = (double)cfg.getFloat("Phase 1 Crop Grow Stunned", "parasite_evolution_phases_1", (float)cropGrowStunnedOne, 0.0F, 1.0F, "Chance (1=100%) for crop grow to be stunned.");
      luredValueOne = cfg.getInt("Phase 1 Lure Block Cooldown Value", "parasite_evolution_phases_1", luredValueOne, 0, 2147483640, "Cooldown added ot the parasites when using a Lure Block.");
      luredValueOneCool = cfg.getInt("Phase 1 Carcass Value", "parasite_evolution_phases_1", luredValueOneCool, 0, 2147483640, "Number of Points the parasites will lose when using a Carcass");
      phaseWarningOne = cfg.getString("Phase 1 Warning Message", "parasite_evolution_phases_1", phaseWarningOne, "Message sent to all players in the current world when parasites reach this Phase");
      sleepPenaltyOne = cfg.getInt("Phase 1 Sleep Penalty", "parasite_evolution_phases_1", sleepPenaltyOne, 0, 2147483640, "Number of Points gained when skipping the night.");
      phaseScentBonusOne = cfg.getInt("Phase 1 Scent Death Bonus", "parasite_evolution_phases_1", phaseScentBonusOne, 0, 1000, "Death bonus value used if parasite_collective_consciousness is enabled.");
      phaseScentReactionOne = (byte)cfg.getInt("Phase 1 Scent Reaction Bonus", "parasite_evolution_phases_1", phaseScentReactionOne, 0, 100, "Reaction bonus value used for a scent to go active.");
      phaseDelayTicksOne = cfg.getInt("Phase 1 Delay", "parasite_evolution_phases_1", phaseDelayTicksOne, 0, 2147483640, "Parasites will not be able to earn points until this time (seconds) has passed.");
      phaseResidueOne = cfg.getInt("Phase 1 Residue", "parasite_evolution_phases_1", phaseResidueOne, 0, 2147483640, "One in X to spawn a Beckon on the Infested Block Residue (random tick).");
      phaseSpawnEntryOne = cfg.getStringList("Phase 1 Spawn Entity List", "parasite_evolution_phases_1", phaseSpawnEntryOne, "Entity List that will spawn at phase 1." + entry);
      oneLevelDeploy = cfg.getInt("Phase 1 Lure Scent Level Desploy", "parasite_evolution_phases_1", oneLevelDeploy, 1, 8, "Level that the Scent will have when it spawns from a Lure Block of this Phase.");
      phaseOriginOne = cfg.getInt("Phase 1 Emerging Infestation Vector Cap", "parasite_evolution_phases_1", phaseOriginOne, 0, 2147483640, "Total number of EIVs in this Phase.");
      phaseOriginBonusSizeOne = (double)cfg.getFloat("Phase 1 Emerging Infestation Vector Size", "parasite_evolution_phases_1", (float)phaseOriginBonusSizeOne, 0.0F, 10.0F, "Bonus size growth to Vectors in this Phase.");
      phaseOriginBonusHealthOne = (double)cfg.getFloat("Phase 1 Emerging Infestation Vector Health", "parasite_evolution_phases_1", (float)phaseOriginBonusHealthOne, 0.0F, 10.0F, "Bonus health growth to Vectors in this Phase.");
      phaseVectorMultBonusOne = cfg.getInt("Phase 1 EIV Health Bonus", "parasite_evolution_phases_1", phaseVectorMultBonusOne, 1, 2147483640, "Health Multipler if EIVs are created in this phase.");
      getByteVal(cfg, "parasite_evolution_phases_1", "Phase 1 Dislodgment", disloPhaseOne, "Dislodgments that can be used in this phase");
      phaseDisloCooldownOne = (double)cfg.getFloat("Phase 1 Dislodgment Cooldown", "parasite_evolution_phases_1", (float)phaseDisloCooldownOne, 0.0F, 1.0E7F, "Extra Cooldown for each Dislodgment triggered in this phase.");
      phaseDisloDurationOne = (double)cfg.getFloat("Phase 1 Dislodgment Duration", "parasite_evolution_phases_1", (float)phaseDisloDurationOne, 0.0F, 1.0E7F, "Extra Duration for each Dislodgment triggered in this phase.");
      phaseDisloPointCostOne = (double)cfg.getFloat("Phase 1 Dislodgment Cost", "parasite_evolution_phases_1", (float)phaseDisloPointCostOne, 0.0F, 1.0E7F, "Extra Point Cost for each Dislodgment triggered in this phase.");
      phaseDisloMoreValueOne = (double)cfg.getFloat("Phase 1 Dislodgment Value", "parasite_evolution_phases_1", (float)phaseDisloMoreValueOne, 0.0F, 1.0E7F, "Extra Value Modifier for each Dislodgment triggered in this phase.");
   }

   private static void initevolution2Config(Configuration cfg) {
      String entry = " Ex. \"minecraft:zombie;1;3;90;0\"  Where: \n \"minecraft:zombie\" is the entity, \n \"1\" is the minimum group count. \n \"3\" is the maximum group count. \n \"90\" is spawn weight. \n";
      phaseKillsTwo = cfg.getInt("Phase 2 Points", "parasite_evolution_phases_2", phaseKillsTwo, 0, 2147483640, "Number of Points required to reach Phase 2.");
      phaseVectorPointCapTwo = cfg.getInt("Phase 2 Vector Point Cap", "parasite_evolution_phases_2", phaseVectorPointCapTwo, 0, 2147483640, "Point Cap Value for EIVs in this phase.");
      phaseKillCountPlusTwo = (double)cfg.getFloat("Phase 2 Killcount Plus", "parasite_evolution_phases_2", (float)phaseKillCountPlusTwo, 0.0F, 100.0F, "Each second the killcount will go up by this amount.");
      phaseMaxParasiteIDTwo = (byte)cfg.getInt("Phase 2 Maximum Parasite ID", "parasite_evolution_phases_2", phaseMaxParasiteIDTwo, 0, 100, "If a parasite ID is equal to or greater than this number, the parasite will not spawn.");
      phaseCancelParasiteIDTwo = (byte)cfg.getInt("Phase 2 Minimum Parasite ID", "parasite_evolution_phases_2", phaseCancelParasiteIDTwo, 0, 100, "If a parasite ID is equal to or less than this number, the parasite will not spawn.");
      reinforcementSystemChanceTwo = (double)cfg.getFloat("Phase 2 Reinforcement System Chance", "parasite_evolution_phases_2", (float)reinforcementSystemChanceTwo, 0.0F, 1.0F, "Chance to spawn a Beckon when a parasite is killed.");
      beckonStageIGrowPenaltyTwo = (double)cfg.getFloat("Phase 2 Nexus Stage I Grow Stunned", "parasite_evolution_phases_2", (float)beckonStageIGrowPenaltyTwo, 0.0F, 1.0F, "Chance (1=100%) to failed to grow for Nexus SI.");
      beckonStageIIGrowPenaltyTwo = (double)cfg.getFloat("Phase 2 Nexus Stage II Grow Stunned", "parasite_evolution_phases_2", (float)beckonStageIIGrowPenaltyTwo, 0.0F, 1.0F, "Chance (1=100%) to failed to grow for Nexus SII.");
      beckonStageIIIGrowPenaltyTwo = (double)cfg.getFloat("Phase 2 Nexus Stage III Grow Stunned", "parasite_evolution_phases_2", (float)beckonStageIIIGrowPenaltyTwo, 0.0F, 1.0F, "Chance (1=100%) to failed to grow for Nexus SIII.");
      mobSpawningCOTHChanceTwo = (double)cfg.getFloat("Phase 2 Mob Spawn With COTH", "parasite_evolution_phases_2", (float)mobSpawningCOTHChanceTwo, 0.0F, 1.0F, "Chance (1=100%) for an entity to spawn with COTH (amp 0).");
      cropGrowStunnedTwo = (double)cfg.getFloat("Phase 2 Crop Grow Stunned", "parasite_evolution_phases_2", (float)cropGrowStunnedTwo, 0.0F, 1.0F, "Chance (1=100%) for crop grow to be stunned.");
      luredValueTwo = cfg.getInt("Phase 2 Lure Block Cooldown Value", "parasite_evolution_phases_2", luredValueTwo, 0, 2147483640, "Cooldown added ot the parasites when using a Lure Block.");
      luredValueTwoCool = cfg.getInt("Phase 2 Carcass Value", "parasite_evolution_phases_2", luredValueTwoCool, 0, 2147483640, "Number of Points the parasites will lose when using a Carcass");
      phaseWarningTwo = cfg.getString("Phase 2 Warning Message", "parasite_evolution_phases_2", phaseWarningTwo, "Message sent to all players in the current world when parasites reach this Phase");
      sleepPenaltyTwo = cfg.getInt("Phase 2 Sleep Penalty", "parasite_evolution_phases_2", sleepPenaltyTwo, 0, 2147483640, "Number of Points gained when skipping the night.");
      phaseScentBonusTwo = cfg.getInt("Phase 2 Scent Death Bonus", "parasite_evolution_phases_2", phaseScentBonusTwo, 0, 1000, "Death bonus value used if parasite_collective_consciousness is enabled.");
      phaseScentReactionTwo = (byte)cfg.getInt("Phase 2 Scent Reaction Bonus", "parasite_evolution_phases_2", phaseScentReactionTwo, 0, 100, "Reaction bonus value used for a scent to go active.");
      phaseDelayTicksTwo = cfg.getInt("Phase 2 Delay", "parasite_evolution_phases_2", phaseDelayTicksTwo, 0, 2147483640, "Parasites will not be able to earn points until this time (seconds) has passed.");
      phaseResidueTwo = cfg.getInt("Phase 2 Residue", "parasite_evolution_phases_2", phaseResidueTwo, 0, 2147483640, "One in X to spawn a Beckon on the Infested Block Residue (random tick).");
      phaseSpawnEntryTwo = cfg.getStringList("Phase 2 Spawn Entity List", "parasite_evolution_phases_2", phaseSpawnEntryTwo, "Entity List that will spawn at phase 2." + entry);
      twoLevelDeploy = cfg.getInt("Phase 2 Lure Scent Level Desploy", "parasite_evolution_phases_2", twoLevelDeploy, 1, 8, "Level that the Scent will have when it spawns from a Lure Block of this Phase.");
      phaseOriginTwo = cfg.getInt("Phase 2 Emerging Infestation Vector Cap", "parasite_evolution_phases_2", phaseOriginTwo, 0, 2147483640, "Total number of EIVs in this Phase.");
      phaseOriginBonusSizeTwo = (double)cfg.getFloat("Phase 2 Emerging Infestation Vector Size", "parasite_evolution_phases_2", (float)phaseOriginBonusSizeTwo, 0.0F, 10.0F, "Bonus size growth to Vectors in this Phase.");
      phaseOriginBonusHealthTwo = (double)cfg.getFloat("Phase 2 Emerging Infestation Vector Health", "parasite_evolution_phases_2", (float)phaseOriginBonusHealthTwo, 0.0F, 10.0F, "Bonus health growth to Vectors in this Phase.");
      phaseVectorMultBonusTwo = cfg.getInt("Phase 2 EIV Health Bonus", "parasite_evolution_phases_2", phaseVectorMultBonusTwo, 1, 2147483640, "Health Multipler if EIVs are created in this phase.");
      getByteVal(cfg, "parasite_evolution_phases_2", "Phase 2 Dislodgment", disloPhaseTwo, "Dislodgments that can be used in this phase");
      phaseDisloCooldownTwo = (double)cfg.getFloat("Phase 2 Dislodgment Cooldown", "parasite_evolution_phases_2", (float)phaseDisloCooldownTwo, 0.0F, 1.0E7F, "Extra Cooldown for each Dislodgment triggered in this phase.");
      phaseDisloDurationTwo = (double)cfg.getFloat("Phase 2 Dislodgment Duration", "parasite_evolution_phases_2", (float)phaseDisloDurationTwo, 0.0F, 1.0E7F, "Extra Duration for each Dislodgment triggered in this phase.");
      phaseDisloPointCostTwo = (double)cfg.getFloat("Phase 2 Dislodgment Cost", "parasite_evolution_phases_2", (float)phaseDisloPointCostTwo, 0.0F, 1.0E7F, "Extra Point Cost for each Dislodgment triggered in this phase.");
      phaseDisloMoreValueTwo = (double)cfg.getFloat("Phase 2 Dislodgment Value", "parasite_evolution_phases_2", (float)phaseDisloMoreValueTwo, 0.0F, 1.0E7F, "Extra Value Modifier for each Dislodgment triggered in this phase.");
   }

   private static void initevolution3Config(Configuration cfg) {
      String entry = " Ex. \"minecraft:zombie;1;3;90;0\"  Where: \n \"minecraft:zombie\" is the entity, \n \"1\" is the minimum group count. \n \"3\" is the maximum group count. \n \"90\" is spawn weight. \n";
      phaseKillsThree = cfg.getInt("Phase 3 Points", "parasite_evolution_phases_3", phaseKillsThree, 0, 2147483640, "Number of Points required to reach Phase 3.");
      phaseVectorPointCapThree = cfg.getInt("Phase 3 Vector Point Cap", "parasite_evolution_phases_3", phaseVectorPointCapThree, 0, 2147483640, "Point Cap Value for EIVs in this phase.");
      phaseKillCountPlusThree = (double)cfg.getFloat("Phase 3 Killcount Plus", "parasite_evolution_phases_3", (float)phaseKillCountPlusThree, 0.0F, 100.0F, "Each second the killcount will go up by this amount.");
      phaseMaxParasiteIDThree = (byte)cfg.getInt("Phase 3 Maximum Parasite ID", "parasite_evolution_phases_3", phaseMaxParasiteIDThree, 0, 100, "If a parasite ID is equal to or greater than this number, the parasite will not spawn.");
      phaseCancelParasiteIDThree = (byte)cfg.getInt("Phase 3 Minimum Parasite ID", "parasite_evolution_phases_3", phaseCancelParasiteIDThree, 0, 100, "If a parasite ID is equal to or less than this number, the parasite will not spawn.");
      reinforcementSystemChanceThree = (double)cfg.getFloat("Phase 3 Reinforcement System Chance", "parasite_evolution_phases_3", (float)reinforcementSystemChanceThree, 0.0F, 1.0F, "Chance to spawn a Beckon when a parasite is killed.");
      beckonStageIGrowPenaltyThree = (double)cfg.getFloat("Phase 3 Nexus Stage I Grow Stunned", "parasite_evolution_phases_3", (float)beckonStageIGrowPenaltyThree, 0.0F, 1.0F, "Chance (1=100%) to failed to grow for Nexus SI.");
      beckonStageIIGrowPenaltyThree = (double)cfg.getFloat("Phase 3 Nexus Stage II Grow Stunned", "parasite_evolution_phases_3", (float)beckonStageIIGrowPenaltyThree, 0.0F, 1.0F, "Chance (1=100%) to failed to grow for Nexus SII.");
      beckonStageIIIGrowPenaltyThree = (double)cfg.getFloat("Phase 3 Nexus Stage III Grow Stunned", "parasite_evolution_phases_3", (float)beckonStageIIIGrowPenaltyThree, 0.0F, 1.0F, "Chance (1=100%) to failed to grow for Nexus SIII.");
      mobSpawningCOTHChanceThree = (double)cfg.getFloat("Phase 3 Mob Spawn With COTH", "parasite_evolution_phases_3", (float)mobSpawningCOTHChanceThree, 0.0F, 1.0F, "Chance (1=100%) for an entity to spawn with COTH (amp 0).");
      cropGrowStunnedThree = (double)cfg.getFloat("Phase 3 Crop Grow Stunned", "parasite_evolution_phases_3", (float)cropGrowStunnedThree, 0.0F, 1.0F, "Chance (1=100%) for crop grow to be stunned.");
      luredValueThree = cfg.getInt("Phase 3 Lure Block Cooldown Value", "parasite_evolution_phases_3", luredValueThree, 0, 2147483640, "Cooldown added ot the parasites when using a Lure Block.");
      luredValueThreeCool = cfg.getInt("Phase 3 Carcass Value", "parasite_evolution_phases_3", luredValueThreeCool, 0, 2147483640, "Number of Points the parasites will lose when using a Carcass");
      phaseWarningThree = cfg.getString("Phase 3 Warning Message", "parasite_evolution_phases_3", phaseWarningThree, "Message sent to all players in the current world when parasites reach this Phase");
      sleepPenaltyThree = cfg.getInt("Phase 3 Sleep Penalty", "parasite_evolution_phases_3", sleepPenaltyThree, 0, 2147483640, "Number of Points gained when skipping the night.");
      phaseScentBonusThree = cfg.getInt("Phase 3 Scent Death Bonus", "parasite_evolution_phases_3", phaseScentBonusThree, 0, 1000, "Death bonus value used if parasite_collective_consciousness is enabled.");
      phaseScentReactionThree = (byte)cfg.getInt("Phase 3 Scent Reaction Bonus", "parasite_evolution_phases_3", phaseScentReactionThree, 0, 100, "Reaction bonus value used for a scent to go active.");
      phaseDelayTicksThree = cfg.getInt("Phase 3 Delay", "parasite_evolution_phases_3", phaseDelayTicksThree, 0, 2147483640, "Parasites will not be able to earn points until this time (seconds) has passed.");
      phaseResidueThree = cfg.getInt("Phase 3 Residue", "parasite_evolution_phases_3", phaseResidueThree, 0, 2147483640, "One in X to spawn a Beckon on the Infested Block Residue (random tick).");
      phaseSpawnEntryThree = cfg.getStringList("Phase 3 Spawn Entity List", "parasite_evolution_phases_3", phaseSpawnEntryThree, "Entity List that will spawn at phase 3." + entry);
      threeLevelDeploy = cfg.getInt("Phase 3 Lure Scent Level Desploy", "parasite_evolution_phases_3", threeLevelDeploy, 1, 8, "Level that the Scent will have when it spawns from a Lure Block of this Phase.");
      phaseOriginThree = cfg.getInt("Phase 3 Emerging Infestation Vector Cap", "parasite_evolution_phases_3", phaseOriginThree, 0, 2147483640, "Total number of EIVs in this Phase.");
      phaseOriginBonusSizeThree = (double)cfg.getFloat("Phase 3 Emerging Infestation Vector Size", "parasite_evolution_phases_3", (float)phaseOriginBonusSizeThree, 0.0F, 10.0F, "Bonus size growth to Vectors in this Phase.");
      phaseOriginBonusHealthThree = (double)cfg.getFloat("Phase 3 Emerging Infestation Vector Health", "parasite_evolution_phases_3", (float)phaseOriginBonusHealthThree, 0.0F, 10.0F, "Bonus health growth to Vectors in this Phase.");
      phaseVectorMultBonusThree = cfg.getInt("Phase 3 EIV Health Bonus", "parasite_evolution_phases_3", phaseVectorMultBonusThree, 1, 2147483640, "Health Multipler if EIVs are created in this phase.");
      getByteVal(cfg, "parasite_evolution_phases_3", "Phase 3 Dislodgment", disloPhaseThree, "Dislodgments that can be used in this phase");
      phaseDisloCooldownThree = (double)cfg.getFloat("Phase 3 Dislodgment Cooldown", "parasite_evolution_phases_3", (float)phaseDisloCooldownThree, 0.0F, 1.0E7F, "Extra Cooldown for each Dislodgment triggered in this phase.");
      phaseDisloDurationThree = (double)cfg.getFloat("Phase 3 Dislodgment Duration", "parasite_evolution_phases_3", (float)phaseDisloDurationThree, 0.0F, 1.0E7F, "Extra Duration for each Dislodgment triggered in this phase.");
      phaseDisloPointCostThree = (double)cfg.getFloat("Phase 3 Dislodgment Cost", "parasite_evolution_phases_3", (float)phaseDisloPointCostThree, 0.0F, 1.0E7F, "Extra Point Cost for each Dislodgment triggered in this phase.");
      phaseDisloMoreValueThree = (double)cfg.getFloat("Phase 3 Dislodgment Value", "parasite_evolution_phases_3", (float)phaseDisloMoreValueThree, 0.0F, 1.0E7F, "Extra Value Modifier for each Dislodgment triggered in this phase.");
   }

   private static void initevolution4Config(Configuration cfg) {
      String entry = " Ex. \"minecraft:zombie;1;3;90;0\"  Where: \n \"minecraft:zombie\" is the entity, \n \"1\" is the minimum group count. \n \"3\" is the maximum group count. \n \"90\" is spawn weight. \n";
      phaseKillsFour = cfg.getInt("Phase 4 Points", "parasite_evolution_phases_4", phaseKillsFour, 0, 2147483640, "Number of Points required to reach Phase 4.");
      phaseVectorPointCapFour = cfg.getInt("Phase 4 Vector Point Cap", "parasite_evolution_phases_4", phaseVectorPointCapFour, 0, 2147483640, "Point Cap Value for EIVs in this phase.");
      phaseKillCountPlusFour = (double)cfg.getFloat("Phase 4 Killcount Plus", "parasite_evolution_phases_4", (float)phaseKillCountPlusFour, 0.0F, 100.0F, "Each second the killcount will go up by this amount.");
      phaseMaxParasiteIDFour = (byte)cfg.getInt("Phase 4 Maximum Parasite ID", "parasite_evolution_phases_4", phaseMaxParasiteIDFour, 0, 100, "If a parasite ID is equal to or greater than this number, the parasite will not spawn.");
      phaseCancelParasiteIDFour = (byte)cfg.getInt("Phase 4 Minimum Parasite ID", "parasite_evolution_phases_4", phaseCancelParasiteIDFour, 0, 100, "If a parasite ID is equal to or less than this number, the parasite will not spawn.");
      reinforcementSystemChanceFour = (double)cfg.getFloat("Phase 4 Reinforcement System Chance", "parasite_evolution_phases_4", (float)reinforcementSystemChanceFour, 0.0F, 1.0F, "Chance to spawn a Beckon when a parasite is killed.");
      beckonStageIGrowPenaltyFour = (double)cfg.getFloat("Phase 4 Nexus Stage I Grow Stunned", "parasite_evolution_phases_4", (float)beckonStageIGrowPenaltyFour, 0.0F, 1.0F, "Chance (1=100%) to failed to grow for Nexus SI.");
      beckonStageIIGrowPenaltyFour = (double)cfg.getFloat("Phase 4 Nexus Stage II Grow Stunned", "parasite_evolution_phases_4", (float)beckonStageIIGrowPenaltyFour, 0.0F, 1.0F, "Chance (1=100%) to failed to grow for Nexus SII.");
      beckonStageIIIGrowPenaltyFour = (double)cfg.getFloat("Phase 4 Nexus Stage III Grow Stunned", "parasite_evolution_phases_4", (float)beckonStageIIIGrowPenaltyFour, 0.0F, 1.0F, "Chance (1=100%) to failed to grow for Nexus SIII.");
      mobSpawningCOTHChanceFour = (double)cfg.getFloat("Phase 4 Mob Spawn With COTH", "parasite_evolution_phases_4", (float)mobSpawningCOTHChanceFour, 0.0F, 1.0F, "Chance (1=100%) for an entity to spawn with COTH (amp 0).");
      cropGrowStunnedFour = (double)cfg.getFloat("Phase 4 Crop Grow Stunned", "parasite_evolution_phases_4", (float)cropGrowStunnedFour, 0.0F, 1.0F, "Chance (1=100%) for crop grow to be stunned.");
      luredValueFour = cfg.getInt("Phase 4 Lure Block Cooldown Value", "parasite_evolution_phases_4", luredValueFour, 0, 2147483640, "Cooldown added ot the parasites when using a Lure Block.");
      luredValueFourCool = cfg.getInt("Phase 4 Carcass Value", "parasite_evolution_phases_4", luredValueFourCool, 0, 2147483640, "Number of Points the parasites will lose when using a Carcass");
      phaseWarningFour = cfg.getString("Phase 4 Warning Message", "parasite_evolution_phases_4", phaseWarningFour, "Message sent to all players in the current world when parasites reach this Phase");
      sleepPenaltyFour = cfg.getInt("Phase 4 Sleep Penalty", "parasite_evolution_phases_4", sleepPenaltyFour, 0, 2147483640, "Number of Points gained when skipping the night.");
      phaseScentBonusFour = cfg.getInt("Phase 4 Scent Death Bonus", "parasite_evolution_phases_4", phaseScentBonusFour, 0, 1000, "Death bonus value used if parasite_collective_consciousness is enabled.");
      phaseScentReactionFour = (byte)cfg.getInt("Phase 4 Scent Reaction Bonus", "parasite_evolution_phases_4", phaseScentReactionFour, 0, 100, "Reaction bonus value used for a scent to go active.");
      phaseDelayTicksFour = cfg.getInt("Phase 4 Delay", "parasite_evolution_phases_4", phaseDelayTicksFour, 0, 2147483640, "Parasites will not be able to earn points until this time (seconds) has passed.");
      phaseResidueFour = cfg.getInt("Phase 4 Residue", "parasite_evolution_phases_4", phaseResidueFour, 0, 2147483640, "One in X to spawn a Beckon on the Infested Block Residue (random tick).");
      phaseSpawnEntryFour = cfg.getStringList("Phase 4 Spawn Entity List", "parasite_evolution_phases_4", phaseSpawnEntryFour, "Entity List that will spawn at phase 4." + entry);
      fourLevelDeploy = cfg.getInt("Phase 4 Lure Scent Level Desploy", "parasite_evolution_phases_4", fourLevelDeploy, 1, 8, "Level that the Scent will have when it spawns from a Lure Block of this Phase.");
      phaseOriginFour = cfg.getInt("Phase 4 Emerging Infestation Vector Cap", "parasite_evolution_phases_4", phaseOriginFour, 0, 2147483640, "Total number of EIVs in this Phase.");
      phaseOriginBonusSizeFour = (double)cfg.getFloat("Phase 4 Emerging Infestation Vector Size", "parasite_evolution_phases_4", (float)phaseOriginBonusSizeFour, 0.0F, 10.0F, "Bonus size growth to Vectors in this Phase.");
      phaseOriginBonusHealthFour = (double)cfg.getFloat("Phase 4 Emerging Infestation Vector Health", "parasite_evolution_phases_4", (float)phaseOriginBonusHealthFour, 0.0F, 10.0F, "Bonus health growth to Vectors in this Phase.");
      phaseVectorMultBonusFour = cfg.getInt("Phase 4 EIV Health Bonus", "parasite_evolution_phases_4", phaseVectorMultBonusFour, 1, 2147483640, "Health Multipler if EIVs are created in this phase.");
      getByteVal(cfg, "parasite_evolution_phases_4", "Phase 4 Dislodgment", disloPhaseFour, "Dislodgments that can be used in this phase");
      phaseDisloCooldownFour = (double)cfg.getFloat("Phase 4 Dislodgment Cooldown", "parasite_evolution_phases_4", (float)phaseDisloCooldownFour, 0.0F, 1.0E7F, "Extra Cooldown for each Dislodgment triggered in this phase.");
      phaseDisloDurationFour = (double)cfg.getFloat("Phase 4 Dislodgment Duration", "parasite_evolution_phases_4", (float)phaseDisloDurationFour, 0.0F, 1.0E7F, "Extra Duration for each Dislodgment triggered in this phase.");
      phaseDisloPointCostFour = (double)cfg.getFloat("Phase 4 Dislodgment Cost", "parasite_evolution_phases_4", (float)phaseDisloPointCostFour, 0.0F, 1.0E7F, "Extra Point Cost for each Dislodgment triggered in this phase.");
      phaseDisloMoreValueFour = (double)cfg.getFloat("Phase 4 Dislodgment Value", "parasite_evolution_phases_4", (float)phaseDisloMoreValueFour, 0.0F, 1.0E7F, "Extra Value Modifier for each Dislodgment triggered in this phase.");
   }

   private static void initevolution5Config(Configuration cfg) {
      String entry = " Ex. \"minecraft:zombie;1;3;90;0\"  Where: \n \"minecraft:zombie\" is the entity, \n \"1\" is the minimum group count. \n \"3\" is the maximum group count. \n \"90\" is spawn weight. \n";
      phaseKillsFive = cfg.getInt("Phase 5 Points", "parasite_evolution_phases_5", phaseKillsFive, 0, 2147483640, "Number of Points required to reach Phase 5.");
      phaseVectorPointCapFive = cfg.getInt("Phase 5 Vector Point Cap", "parasite_evolution_phases_5", phaseVectorPointCapFive, 0, 2147483640, "Point Cap Value for EIVs in this phase.");
      phaseKillCountPlusFive = (double)cfg.getFloat("Phase 5 Killcount Plus", "parasite_evolution_phases_5", (float)phaseKillCountPlusFive, 0.0F, 100.0F, "Each second the killcount will go up by this amount.");
      phaseMaxParasiteIDFive = (byte)cfg.getInt("Phase 5 Maximum Parasite ID", "parasite_evolution_phases_5", phaseMaxParasiteIDFive, 0, 100, "If a parasite ID is equal to or greater than this number, the parasite will not spawn.");
      phaseCancelParasiteIDFive = (byte)cfg.getInt("Phase 5 Minimum Parasite ID", "parasite_evolution_phases_5", phaseCancelParasiteIDFive, 0, 100, "If a parasite ID is equal to or less than this number, the parasite will not spawn.");
      reinforcementSystemChanceFive = (double)cfg.getFloat("Phase 5 Reinforcement System Chance", "parasite_evolution_phases_5", (float)reinforcementSystemChanceFive, 0.0F, 1.0F, "Chance to spawn a Beckon when a parasite is killed.");
      beckonStageIGrowPenaltyFive = (double)cfg.getFloat("Phase 5 Nexus Stage I Grow Stunned", "parasite_evolution_phases_5", (float)beckonStageIGrowPenaltyFive, 0.0F, 1.0F, "Chance (1=100%) to failed to grow for Nexus SI.");
      beckonStageIIGrowPenaltyFive = (double)cfg.getFloat("Phase 5 Nexus Stage II Grow Stunned", "parasite_evolution_phases_5", (float)beckonStageIIGrowPenaltyFive, 0.0F, 1.0F, "Chance (1=100%) to failed to grow for Nexus SII.");
      beckonStageIIIGrowPenaltyFive = (double)cfg.getFloat("Phase 5 Nexus Stage III Grow Stunned", "parasite_evolution_phases_5", (float)beckonStageIIIGrowPenaltyFive, 0.0F, 1.0F, "Chance (1=100%) to failed to grow for Nexus SIII.");
      mobSpawningCOTHChanceFive = (double)cfg.getFloat("Phase 5 Mob Spawn With COTH", "parasite_evolution_phases_5", (float)mobSpawningCOTHChanceFive, 0.0F, 1.0F, "Chance (1=100%) for an entity to spawn with COTH (amp 0).");
      cropGrowStunnedFive = (double)cfg.getFloat("Phase 5 Crop Grow Stunned", "parasite_evolution_phases_5", (float)cropGrowStunnedFive, 0.0F, 1.0F, "Chance (1=100%) for crop grow to be stunned.");
      luredValueFive = cfg.getInt("Phase 5 Lure Block Cooldown Value", "parasite_evolution_phases_5", luredValueFive, 0, 2147483640, "Cooldown added ot the parasites when using a Lure Block.");
      luredValueFiveCool = cfg.getInt("Phase 5 Carcass Value", "parasite_evolution_phases_5", luredValueFiveCool, 0, 2147483640, "Number of Points the parasites will lose when using a Carcass");
      phaseWarningFive = cfg.getString("Phase 5 Warning Message", "parasite_evolution_phases_5", phaseWarningFive, "Message sent to all players in the current world when parasites reach this Phase");
      sleepPenaltyFive = cfg.getInt("Phase 5 Sleep Penalty", "parasite_evolution_phases_5", sleepPenaltyFive, 0, 2147483640, "Number of Points gained when skipping the night.");
      phaseScentBonusFive = cfg.getInt("Phase 5 Scent Death Bonus", "parasite_evolution_phases_5", phaseScentBonusFive, 0, 1000, "Death bonus value used if parasite_collective_consciousness is enabled.");
      phaseScentReactionFive = (byte)cfg.getInt("Phase 5 Scent Reaction Bonus", "parasite_evolution_phases_5", phaseScentReactionFive, 0, 100, "Reaction bonus value used for a scent to go active.");
      phaseDelayTicksFive = cfg.getInt("Phase 5 Delay", "parasite_evolution_phases_5", phaseDelayTicksFive, 0, 2147483640, "Parasites will not be able to earn points until this time (seconds) has passed.");
      phaseResidueFive = cfg.getInt("Phase 5 Residue", "parasite_evolution_phases_5", phaseResidueFive, 0, 2147483640, "One in X to spawn a Beckon on the Infested Block Residue (random tick).");
      phaseSpawnEntryFive = cfg.getStringList("Phase 5 Spawn Entity List", "parasite_evolution_phases_5", phaseSpawnEntryFive, "Entity List that will spawn at phase 5." + entry);
      fiveLevelDeploy = cfg.getInt("Phase 5 Lure Scent Level Desploy", "parasite_evolution_phases_5", fiveLevelDeploy, 1, 8, "Level that the Scent will have when it spawns from a Lure Block of this Phase.");
      phaseOriginFive = cfg.getInt("Phase 5 Emerging Infestation Vector Cap", "parasite_evolution_phases_5", phaseOriginFive, 0, 2147483640, "Total number of EIVs in this Phase.");
      phaseOriginBonusSizeFive = (double)cfg.getFloat("Phase 5 Emerging Infestation Vector Size", "parasite_evolution_phases_5", (float)phaseOriginBonusSizeFive, 0.0F, 10.0F, "Bonus size growth to Vectors in this Phase.");
      phaseOriginBonusHealthFive = (double)cfg.getFloat("Phase 5 Emerging Infestation Vector Health", "parasite_evolution_phases_5", (float)phaseOriginBonusHealthFive, 0.0F, 10.0F, "Bonus health growth to Vectors in this Phase.");
      phaseVectorMultBonusFive = cfg.getInt("Phase 5 EIV Health Bonus", "parasite_evolution_phases_5", phaseVectorMultBonusFive, 1, 2147483640, "Health Multipler if EIVs are created in this phase.");
      getByteVal(cfg, "parasite_evolution_phases_5", "Phase 5 Dislodgment", disloPhaseFive, "Dislodgments that can be used in this phase");
      phaseDisloCooldownFive = (double)cfg.getFloat("Phase 5 Dislodgment Cooldown", "parasite_evolution_phases_5", (float)phaseDisloCooldownFive, 0.0F, 1.0E7F, "Extra Cooldown for each Dislodgment triggered in this phase.");
      phaseDisloDurationFive = (double)cfg.getFloat("Phase 5 Dislodgment Duration", "parasite_evolution_phases_5", (float)phaseDisloDurationFive, 0.0F, 1.0E7F, "Extra Duration for each Dislodgment triggered in this phase.");
      phaseDisloPointCostFive = (double)cfg.getFloat("Phase 5 Dislodgment Cost", "parasite_evolution_phases_5", (float)phaseDisloPointCostFive, 0.0F, 1.0E7F, "Extra Point Cost for each Dislodgment triggered in this phase.");
      phaseDisloMoreValueFive = (double)cfg.getFloat("Phase 5 Dislodgment Value", "parasite_evolution_phases_5", (float)phaseDisloMoreValueFive, 0.0F, 1.0E7F, "Extra Value Modifier for each Dislodgment triggered in this phase.");
   }

   private static void initevolution6Config(Configuration cfg) {
      String entry = " Ex. \"minecraft:zombie;1;3;90;0\"  Where: \n \"minecraft:zombie\" is the entity, \n \"1\" is the minimum group count. \n \"3\" is the maximum group count. \n \"90\" is spawn weight. \n";
      phaseKillsSix = cfg.getInt("Phase 6 Points", "parasite_evolution_phases_6", phaseKillsSix, 0, 2147483640, "Number of Points required to reach Phase 6.");
      phaseVectorPointCapSix = cfg.getInt("Phase 6 Vector Point Cap", "parasite_evolution_phases_6", phaseVectorPointCapSix, 0, 2147483640, "Point Cap Value for EIVs in this phase.");
      phaseKillCountPlusSix = (double)cfg.getFloat("Phase 6 Killcount Plus", "parasite_evolution_phases_6", (float)phaseKillCountPlusSix, 0.0F, 100.0F, "Each second the killcount will go up by this amount.");
      phaseMaxParasiteIDSix = (byte)cfg.getInt("Phase 6 Maximum Parasite ID", "parasite_evolution_phases_6", phaseMaxParasiteIDSix, 0, 100, "If a parasite ID is equal to or greater than this number, the parasite will not spawn.");
      phaseCancelParasiteIDSix = (byte)cfg.getInt("Phase 6 Minimum Parasite ID", "parasite_evolution_phases_6", phaseCancelParasiteIDSix, 0, 100, "If a parasite ID is equal to or less than this number, the parasite will not spawn.");
      reinforcementSystemChanceSix = (double)cfg.getFloat("Phase 6 Reinforcement System Chance", "parasite_evolution_phases_6", (float)reinforcementSystemChanceSix, 0.0F, 1.0F, "Chance to spawn a Beckon when a parasite is killed.");
      beckonStageIGrowPenaltySix = (double)cfg.getFloat("Phase 6 Nexus Stage I Grow Stunned", "parasite_evolution_phases_6", (float)beckonStageIGrowPenaltySix, 0.0F, 1.0F, "Chance (1=100%) to failed to grow for Nexus SI.");
      beckonStageIIGrowPenaltySix = (double)cfg.getFloat("Phase 6 Nexus Stage II Grow Stunned", "parasite_evolution_phases_6", (float)beckonStageIIGrowPenaltySix, 0.0F, 1.0F, "Chance (1=100%) to failed to grow for Nexus SII.");
      beckonStageIIIGrowPenaltySix = (double)cfg.getFloat("Phase 6 Nexus Stage III Grow Stunned", "parasite_evolution_phases_6", (float)beckonStageIIIGrowPenaltySix, 0.0F, 1.0F, "Chance (1=100%) to failed to grow for Nexus SIII.");
      mobSpawningCOTHChanceSix = (double)cfg.getFloat("Phase 6 Mob Spawn With COTH", "parasite_evolution_phases_6", (float)mobSpawningCOTHChanceSix, 0.0F, 1.0F, "Chance (1=100%) for an entity to spawn with COTH (amp 0).");
      cropGrowStunnedSix = (double)cfg.getFloat("Phase 6 Crop Grow Stunned", "parasite_evolution_phases_6", (float)cropGrowStunnedSix, 0.0F, 1.0F, "Chance (1=100%) for crop grow to be stunned.");
      luredValueSix = cfg.getInt("Phase 6 Lure Block Cooldown Value", "parasite_evolution_phases_6", luredValueSix, 0, 2147483640, "Cooldown added ot the parasites when using a Lure Block.");
      luredValueSixCool = cfg.getInt("Phase 6 Carcass Value", "parasite_evolution_phases_6", luredValueSixCool, 0, 2147483640, "Number of Points the parasites will lose when using a Carcass");
      phaseWarningSix = cfg.getString("Phase 6 Warning Message", "parasite_evolution_phases_6", phaseWarningSix, "Message sent to all players in the current world when parasites reach this Phase");
      sleepPenaltySix = cfg.getInt("Phase 6 Sleep Penalty", "parasite_evolution_phases_6", sleepPenaltySix, 0, 2147483640, "Number of Points gained when skipping the night.");
      phaseScentBonusSix = cfg.getInt("Phase 6 Scent Death Bonus", "parasite_evolution_phases_6", phaseScentBonusSix, 0, 1000, "Death bonus value used if parasite_collective_consciousness is enabled.");
      phaseScentReactionSix = (byte)cfg.getInt("Phase 6 Scent Reaction Bonus", "parasite_evolution_phases_6", phaseScentReactionSix, 0, 100, "Reaction bonus value used for a scent to go active.");
      phaseDelayTicksSix = cfg.getInt("Phase 6 Delay", "parasite_evolution_phases_6", phaseDelayTicksSix, 0, 2147483640, "Parasites will not be able to earn points until this time (seconds) has passed.");
      phaseResidueSix = cfg.getInt("Phase 6 Residue", "parasite_evolution_phases_6", phaseResidueSix, 0, 2147483640, "One in X to spawn a Beckon on the Infested Block Residue (random tick).");
      phaseSpawnEntrySix = cfg.getStringList("Phase 6 Spawn Entity List", "parasite_evolution_phases_6", phaseSpawnEntrySix, "Entity List that will spawn at phase 6." + entry);
      sixLevelDeploy = cfg.getInt("Phase 6 Lure Scent Level Desploy", "parasite_evolution_phases_6", sixLevelDeploy, 1, 8, "Level that the Scent will have when it spawns from a Lure Block of this Phase.");
      phaseOriginSix = cfg.getInt("Phase 6 Emerging Infestation Vector Cap", "parasite_evolution_phases_6", phaseOriginSix, 0, 2147483640, "Total number of EIVs in this Phase.");
      phaseOriginBonusSizeSix = (double)cfg.getFloat("Phase 6 Emerging Infestation Vector Size", "parasite_evolution_phases_6", (float)phaseOriginBonusSizeSix, 0.0F, 10.0F, "Bonus size growth to Vectors in this Phase.");
      phaseOriginBonusHealthSix = (double)cfg.getFloat("Phase 6 Emerging Infestation Vector Health", "parasite_evolution_phases_6", (float)phaseOriginBonusHealthSix, 0.0F, 10.0F, "Bonus health growth to Vectors in this Phase.");
      phaseVectorMultBonusSix = cfg.getInt("Phase 6 EIV Health Bonus", "parasite_evolution_phases_6", phaseVectorMultBonusSix, 1, 2147483640, "Health Multipler if EIVs are created in this phase.");
      getByteVal(cfg, "parasite_evolution_phases_6", "Phase 6 Dislodgment", disloPhaseSix, "Dislodgments that can be used in this phase");
      phaseDisloCooldownSix = (double)cfg.getFloat("Phase 6 Dislodgment Cooldown", "parasite_evolution_phases_6", (float)phaseDisloCooldownSix, 0.0F, 1.0E7F, "Extra Cooldown for each Dislodgment triggered in this phase.");
      phaseDisloDurationSix = (double)cfg.getFloat("Phase 6 Dislodgment Duration", "parasite_evolution_phases_6", (float)phaseDisloDurationSix, 0.0F, 1.0E7F, "Extra Duration for each Dislodgment triggered in this phase.");
      phaseDisloPointCostSix = (double)cfg.getFloat("Phase 6 Dislodgment Cost", "parasite_evolution_phases_6", (float)phaseDisloPointCostSix, 0.0F, 1.0E7F, "Extra Point Cost for each Dislodgment triggered in this phase.");
      phaseDisloMoreValueSix = (double)cfg.getFloat("Phase 6 Dislodgment Value", "parasite_evolution_phases_6", (float)phaseDisloMoreValueSix, 0.0F, 1.0E7F, "Extra Value Modifier for each Dislodgment triggered in this phase.");
   }

   private static void initevolution7Config(Configuration cfg) {
      String entry = " Ex. \"minecraft:zombie;1;3;90;0\"  Where: \n \"minecraft:zombie\" is the entity, \n \"1\" is the minimum group count. \n \"3\" is the maximum group count. \n \"90\" is spawn weight. \n";
      phaseKillsSeven = cfg.getInt("Phase 7 Points", "parasite_evolution_phases_7", phaseKillsSeven, 0, 2147483640, "Number of Points required to reach Phase 7.");
      phaseVectorPointCapSeven = cfg.getInt("Phase 7 Vector Point Cap", "parasite_evolution_phases_7", phaseVectorPointCapSeven, 0, 2147483640, "Point Cap Value for EIVs in this phase.");
      phaseKillCountPlusSeven = (double)cfg.getFloat("Phase 7 Killcount Plus", "parasite_evolution_phases_7", (float)phaseKillCountPlusSeven, 0.0F, 100.0F, "Each second the killcount will go up by this amount.");
      phaseMaxParasiteIDSeven = (byte)cfg.getInt("Phase 7 Maximum Parasite ID", "parasite_evolution_phases_7", phaseMaxParasiteIDSeven, 0, 100, "If a parasite ID is equal to or greater than this number, the parasite will not spawn.");
      phaseCancelParasiteIDSeven = (byte)cfg.getInt("Phase 7 Minimum Parasite ID", "parasite_evolution_phases_7", phaseCancelParasiteIDSeven, 0, 100, "If a parasite ID is equal to or less than this number, the parasite will not spawn.");
      reinforcementSystemChanceSeven = (double)cfg.getFloat("Phase 7 Reinforcement System Chance", "parasite_evolution_phases_7", (float)reinforcementSystemChanceSeven, 0.0F, 1.0F, "Chance to spawn a Beckon when a parasite is killed.");
      beckonStageIGrowPenaltySeven = (double)cfg.getFloat("Phase 7 Nexus Stage I Grow Stunned", "parasite_evolution_phases_7", (float)beckonStageIGrowPenaltySeven, 0.0F, 1.0F, "Chance (1=100%) to failed to grow for Nexus SI.");
      beckonStageIIGrowPenaltySeven = (double)cfg.getFloat("Phase 7 Nexus Stage II Grow Stunned", "parasite_evolution_phases_7", (float)beckonStageIIGrowPenaltySeven, 0.0F, 1.0F, "Chance (1=100%) to failed to grow for Nexus SII.");
      beckonStageIIIGrowPenaltySeven = (double)cfg.getFloat("Phase 7 Nexus Stage III Grow Stunned", "parasite_evolution_phases_7", (float)beckonStageIIIGrowPenaltySeven, 0.0F, 1.0F, "Chance (1=100%) to failed to grow for Nexus SIII.");
      mobSpawningCOTHChanceSeven = (double)cfg.getFloat("Phase 7 Mob Spawn With COTH", "parasite_evolution_phases_7", (float)mobSpawningCOTHChanceSeven, 0.0F, 1.0F, "Chance (1=100%) for an entity to spawn with COTH (amp 0).");
      cropGrowStunnedSeven = (double)cfg.getFloat("Phase 7 Crop Grow Stunned", "parasite_evolution_phases_7", (float)cropGrowStunnedSeven, 0.0F, 1.0F, "Chance (1=100%) for crop grow to be stunned.");
      luredValueSeven = cfg.getInt("Phase 7 Lure Block Cooldown Value", "parasite_evolution_phases_7", luredValueSeven, 0, 2147483640, "Cooldown added ot the parasites when using a Lure Block.");
      luredValueSevenCool = cfg.getInt("Phase 7 Carcass Value", "parasite_evolution_phases_7", luredValueSevenCool, 0, 2147483640, "Number of Points the parasites will lose when using a Carcass");
      phaseWarningSeven = cfg.getString("Phase 7 Warning Message", "parasite_evolution_phases_7", phaseWarningSeven, "Message sent to all players in the current world when parasites reach this Phase");
      sleepPenaltySeven = cfg.getInt("Phase 7 Sleep Penalty", "parasite_evolution_phases_7", sleepPenaltySeven, 0, 2147483640, "Number of Points gained when skipping the night.");
      phaseScentBonusSeven = cfg.getInt("Phase 7 Scent Death Bonus", "parasite_evolution_phases_7", phaseScentBonusSeven, 0, 1000, "Death bonus value used if parasite_collective_consciousness is enabled.");
      phaseScentReactionSeven = (byte)cfg.getInt("Phase 7 Scent Reaction Bonus", "parasite_evolution_phases_7", phaseScentReactionSeven, 0, 100, "Reaction bonus value used for a scent to go active.");
      phaseDelayTicksSeven = cfg.getInt("Phase 7 Delay", "parasite_evolution_phases_7", phaseDelayTicksSeven, 0, 2147483640, "Parasites will not be able to earn points until this time (seconds) has passed.");
      phaseResidueSeven = cfg.getInt("Phase 7 Residue", "parasite_evolution_phases_7", phaseResidueSeven, 0, 2147483640, "One in X to spawn a Beckon on the Infested Block Residue (random tick).");
      phaseSpawnEntrySeven = cfg.getStringList("Phase 7 Spawn Entity List", "parasite_evolution_phases_7", phaseSpawnEntrySeven, "Entity List that will spawn at phase 7." + entry);
      sevenLevelDeploy = cfg.getInt("Phase 7 Lure Scent Level Desploy", "parasite_evolution_phases_7", sevenLevelDeploy, 1, 8, "Level that the Scent will have when it spawns from a Lure Block of this Phase.");
      phaseOriginSeven = cfg.getInt("Phase 7 Emerging Infestation Vector Cap", "parasite_evolution_phases_7", phaseOriginSeven, 0, 2147483640, "Total number of EIVs in this Phase.");
      phaseOriginBonusSizeSeven = (double)cfg.getFloat("Phase 7 Emerging Infestation Vector Size", "parasite_evolution_phases_7", (float)phaseOriginBonusSizeSeven, 0.0F, 10.0F, "Bonus size growth to Vectors in this Phase.");
      phaseOriginBonusHealthSeven = (double)cfg.getFloat("Phase 7 Emerging Infestation Vector Health", "parasite_evolution_phases_7", (float)phaseOriginBonusHealthSeven, 0.0F, 10.0F, "Bonus health growth to Vectors in this Phase.");
      phaseVectorMultBonusSeven = cfg.getInt("Phase 7 EIV Health Bonus", "parasite_evolution_phases_7", phaseVectorMultBonusSeven, 1, 2147483640, "Health Multipler if EIVs are created in this phase.");
      getByteVal(cfg, "parasite_evolution_phases_7", "Phase 7 Dislodgment", disloPhaseSeven, "Dislodgments that can be used in this phase");
      phaseDisloCooldownSeven = (double)cfg.getFloat("Phase 7 Dislodgment Cooldown", "parasite_evolution_phases_7", (float)phaseDisloCooldownSeven, 0.0F, 1.0E7F, "Extra Cooldown for each Dislodgment triggered in this phase.");
      phaseDisloDurationSeven = (double)cfg.getFloat("Phase 7 Dislodgment Duration", "parasite_evolution_phases_7", (float)phaseDisloDurationSeven, 0.0F, 1.0E7F, "Extra Duration for each Dislodgment triggered in this phase.");
      phaseDisloPointCostSeven = (double)cfg.getFloat("Phase 7 Dislodgment Cost", "parasite_evolution_phases_7", (float)phaseDisloPointCostSeven, 0.0F, 1.0E7F, "Extra Point Cost for each Dislodgment triggered in this phase.");
      phaseDisloMoreValueSeven = (double)cfg.getFloat("Phase 7 Dislodgment Value", "parasite_evolution_phases_7", (float)phaseDisloMoreValueSeven, 0.0F, 1.0E7F, "Extra Value Modifier for each Dislodgment triggered in this phase.");
   }

   private static void initevolution8Config(Configuration cfg) {
      String entry = " Ex. \"minecraft:zombie;1;3;90;0\"  Where: \n \"minecraft:zombie\" is the entity, \n \"1\" is the minimum group count. \n \"3\" is the maximum group count. \n \"90\" is spawn weight. \n";
      phaseKillsEight = cfg.getInt("Phase 8 Points", "parasite_evolution_phases_8", phaseKillsEight, 0, 2147483640, "Number of Points required to reach Phase 8.");
      phaseVectorPointCapEight = cfg.getInt("Phase 8 Vector Point Cap", "parasite_evolution_phases_8", phaseVectorPointCapEight, 0, 2147483640, "Point Cap Value for EIVs in this phase.");
      phaseKillCountPlusEight = (double)cfg.getFloat("Phase 8 Killcount Plus", "parasite_evolution_phases_8", (float)phaseKillCountPlusEight, 0.0F, 100.0F, "Each second the killcount will go up by this amount.");
      phaseMaxParasiteIDEight = (byte)cfg.getInt("Phase 8 Maximum Parasite ID", "parasite_evolution_phases_8", phaseMaxParasiteIDEight, 0, 100, "If a parasite ID is equal to or greater than this number, the parasite will not spawn.");
      phaseCancelParasiteIDEight = (byte)cfg.getInt("Phase 8 Minimum Parasite ID", "parasite_evolution_phases_8", phaseCancelParasiteIDEight, 0, 100, "If a parasite ID is equal to or less than this number, the parasite will not spawn.");
      reinforcementSystemChanceEight = (double)cfg.getFloat("Phase 8 Reinforcement System Chance", "parasite_evolution_phases_8", (float)reinforcementSystemChanceEight, 0.0F, 1.0F, "Chance to spawn a Beckon when a parasite is killed.");
      beckonStageIGrowPenaltyEight = (double)cfg.getFloat("Phase 8 Nexus Stage I Grow Stunned", "parasite_evolution_phases_8", (float)beckonStageIGrowPenaltyEight, 0.0F, 1.0F, "Chance (1=100%) to failed to grow for Nexus SI.");
      beckonStageIIGrowPenaltyEight = (double)cfg.getFloat("Phase 8 Nexus Stage II Grow Stunned", "parasite_evolution_phases_8", (float)beckonStageIIGrowPenaltyEight, 0.0F, 1.0F, "Chance (1=100%) to failed to grow for Nexus SII.");
      beckonStageIIIGrowPenaltyEight = (double)cfg.getFloat("Phase 8 Nexus Stage III Grow Stunned", "parasite_evolution_phases_8", (float)beckonStageIIIGrowPenaltyEight, 0.0F, 1.0F, "Chance (1=100%) to failed to grow for Nexus SIII.");
      mobSpawningCOTHChanceEight = (double)cfg.getFloat("Phase 8 Mob Spawn With COTH", "parasite_evolution_phases_8", (float)mobSpawningCOTHChanceEight, 0.0F, 1.0F, "Chance (1=100%) for an entity to spawn with COTH (amp 0).");
      cropGrowStunnedEight = (double)cfg.getFloat("Phase 8 Crop Grow Stunned", "parasite_evolution_phases_8", (float)cropGrowStunnedEight, 0.0F, 1.0F, "Chance (1=100%) for crop grow to be stunned.");
      luredValueEight = cfg.getInt("Phase 8 Lure Block Cooldown Value", "parasite_evolution_phases_8", luredValueEight, 0, 2147483640, "Cooldown added ot the parasites when using a Lure Block.");
      luredValueEightCool = cfg.getInt("Phase 8 Carcass Value", "parasite_evolution_phases_8", luredValueEightCool, 0, 2147483640, "Number of Points the parasites will lose when using a Carcass");
      phaseWarningEight = cfg.getString("Phase 8 Warning Message", "parasite_evolution_phases_8", phaseWarningEight, "Message sent to all players in the current world when parasites reach this Phase");
      sleepPenaltyEight = cfg.getInt("Phase 8 Sleep Penalty", "parasite_evolution_phases_8", sleepPenaltyEight, 0, 2147483640, "Number of Points gained when skipping the night.");
      phaseScentBonusEight = cfg.getInt("Phase 8 Scent Death Bonus", "parasite_evolution_phases_8", phaseScentBonusEight, 0, 1000, "Death bonus value used if parasite_collective_consciousness is enabled.");
      phaseScentReactionEight = (byte)cfg.getInt("Phase 8 Scent Reaction Bonus", "parasite_evolution_phases_8", phaseScentReactionEight, 0, 100, "Reaction bonus value used for a scent to go active.");
      phaseDelayTicksEight = cfg.getInt("Phase 8 Delay", "parasite_evolution_phases_8", phaseDelayTicksEight, 0, 2147483640, "Parasites will not be able to earn points until this time (seconds) has passed.");
      phaseResidueEight = cfg.getInt("Phase 8 Residue", "parasite_evolution_phases_8", phaseResidueEight, 0, 2147483640, "One in X to spawn a Beckon on the Infested Block Residue (random tick).");
      phaseSpawnEntryEight = cfg.getStringList("Phase 8 Spawn Entity List", "parasite_evolution_phases_8", phaseSpawnEntryEight, "Entity List that will spawn at phase 8." + entry);
      eightLevelDeploy = cfg.getInt("Phase 8 Lure Scent Level Desploy", "parasite_evolution_phases_8", eightLevelDeploy, 1, 8, "Level that the Scent will have when it spawns from a Lure Block of this Phase.");
      phaseOriginEight = cfg.getInt("Phase 8 Emerging Infestation Vector Cap", "parasite_evolution_phases_8", phaseOriginEight, 0, 2147483640, "Total number of EIVs in this Phase.");
      phaseOriginBonusSizeEight = (double)cfg.getFloat("Phase 8 Emerging Infestation Vector Size", "parasite_evolution_phases_8", (float)phaseOriginBonusSizeEight, 0.0F, 10.0F, "Bonus size growth to Vectors in this Phase.");
      phaseOriginBonusHealthEight = (double)cfg.getFloat("Phase 8 Emerging Infestation Vector Health", "parasite_evolution_phases_8", (float)phaseOriginBonusHealthEight, 0.0F, 10.0F, "Bonus health growth to Vectors in this Phase.");
      phaseVectorMultBonusEight = cfg.getInt("Phase 8 EIV Health Bonus", "parasite_evolution_phases_8", phaseVectorMultBonusEight, 1, 2147483640, "Health Multipler if EIVs are created in this phase.");
      getByteVal(cfg, "parasite_evolution_phases_8", "Phase 8 Dislodgment", disloPhaseEight, "Dislodgments that can be used in this phase");
      phaseDisloCooldownEight = (double)cfg.getFloat("Phase 8 Dislodgment Cooldown", "parasite_evolution_phases_8", (float)phaseDisloCooldownEight, 0.0F, 1.0E7F, "Extra Cooldown for each Dislodgment triggered in this phase.");
      phaseDisloDurationEight = (double)cfg.getFloat("Phase 8 Dislodgment Duration", "parasite_evolution_phases_8", (float)phaseDisloDurationEight, 0.0F, 1.0E7F, "Extra Duration for each Dislodgment triggered in this phase.");
      phaseDisloPointCostEight = (double)cfg.getFloat("Phase 8 Dislodgment Cost", "parasite_evolution_phases_8", (float)phaseDisloPointCostEight, 0.0F, 1.0E7F, "Extra Point Cost for each Dislodgment triggered in this phase.");
      phaseDisloMoreValueEight = (double)cfg.getFloat("Phase 8 Dislodgment Value", "parasite_evolution_phases_8", (float)phaseDisloMoreValueEight, 0.0F, 1.0E7F, "Extra Value Modifier for each Dislodgment triggered in this phase.");
   }

   private static void initevolution9Config(Configuration cfg) {
      String entry = " Ex. \"minecraft:zombie;1;3;90;0\"  Where: \n \"minecraft:zombie\" is the entity, \n \"1\" is the minimum group count. \n \"3\" is the maximum group count. \n \"90\" is spawn wnine. \n";
      phaseKillsNine = cfg.getInt("Phase 9 Points", "parasite_evolution_phases_9", phaseKillsNine, 0, 2147483640, "Number of Points required to reach Phase 9.");
      phaseVectorPointCapNine = cfg.getInt("Phase 9 Vector Point Cap", "parasite_evolution_phases_9", phaseVectorPointCapNine, 0, 2147483640, "Point Cap Value for EIVs in this phase.");
      phaseKillCountPlusNine = (double)cfg.getFloat("Phase 9 Killcount Plus", "parasite_evolution_phases_9", (float)phaseKillCountPlusNine, 0.0F, 100.0F, "Each second the killcount will go up by this amount.");
      phaseMaxParasiteIDNine = (byte)cfg.getInt("Phase 9 Maximum Parasite ID", "parasite_evolution_phases_9", phaseMaxParasiteIDNine, 0, 100, "If a parasite ID is equal to or greater than this number, the parasite will not spawn.");
      phaseCancelParasiteIDNine = (byte)cfg.getInt("Phase 9 Minimum Parasite ID", "parasite_evolution_phases_9", phaseCancelParasiteIDNine, 0, 100, "If a parasite ID is equal to or less than this number, the parasite will not spawn.");
      reinforcementSystemChanceNine = (double)cfg.getFloat("Phase 9 Reinforcement System Chance", "parasite_evolution_phases_9", (float)reinforcementSystemChanceNine, 0.0F, 1.0F, "Chance to spawn a Beckon when a parasite is killed.");
      beckonStageIGrowPenaltyNine = (double)cfg.getFloat("Phase 9 Nexus Stage I Grow Stunned", "parasite_evolution_phases_9", (float)beckonStageIGrowPenaltyNine, 0.0F, 1.0F, "Chance (1=100%) to failed to grow for Nexus SI.");
      beckonStageIIGrowPenaltyNine = (double)cfg.getFloat("Phase 9 Nexus Stage II Grow Stunned", "parasite_evolution_phases_9", (float)beckonStageIIGrowPenaltyNine, 0.0F, 1.0F, "Chance (1=100%) to failed to grow for Nexus SII.");
      beckonStageIIIGrowPenaltyNine = (double)cfg.getFloat("Phase 9 Nexus Stage III Grow Stunned", "parasite_evolution_phases_9", (float)beckonStageIIIGrowPenaltyNine, 0.0F, 1.0F, "Chance (1=100%) to failed to grow for Nexus SIII.");
      mobSpawningCOTHChanceNine = (double)cfg.getFloat("Phase 9 Mob Spawn With COTH", "parasite_evolution_phases_9", (float)mobSpawningCOTHChanceNine, 0.0F, 1.0F, "Chance (1=100%) for an entity to spawn with COTH (amp 0).");
      cropGrowStunnedNine = (double)cfg.getFloat("Phase 9 Crop Grow Stunned", "parasite_evolution_phases_9", (float)cropGrowStunnedNine, 0.0F, 1.0F, "Chance (1=100%) for crop grow to be stunned.");
      luredValueNine = cfg.getInt("Phase 9 Lure Block Cooldown Value", "parasite_evolution_phases_9", luredValueNine, 0, 2147483640, "Cooldown added ot the parasites when using a Lure Block.");
      luredValueNineCool = cfg.getInt("Phase 9 Carcass Value", "parasite_evolution_phases_9", luredValueNineCool, 0, 2147483640, "Number of Points the parasites will lose when using a Carcass");
      phaseWarningNine = cfg.getString("Phase 9 Warning Message", "parasite_evolution_phases_9", phaseWarningNine, "Message sent to all players in the current world when parasites reach this Phase");
      sleepPenaltyNine = cfg.getInt("Phase 9 Sleep Penalty", "parasite_evolution_phases_9", sleepPenaltyNine, 0, 2147483640, "Number of Points gained when skipping the night.");
      phaseScentBonusNine = cfg.getInt("Phase 9 Scent Death Bonus", "parasite_evolution_phases_9", phaseScentBonusNine, 0, 1000, "Death bonus value used if parasite_collective_consciousness is enabled.");
      phaseScentReactionNine = (byte)cfg.getInt("Phase 9 Scent Reaction Bonus", "parasite_evolution_phases_9", phaseScentReactionNine, 0, 100, "Reaction bonus value used for a scent to go active.");
      phaseDelayTicksNine = cfg.getInt("Phase 9 Delay", "parasite_evolution_phases_9", phaseDelayTicksNine, 0, 2147483640, "Parasites will not be able to earn points until this time (seconds) has passed.");
      phaseResidueNine = cfg.getInt("Phase 9 Residue", "parasite_evolution_phases_9", phaseResidueNine, 0, 2147483640, "One in X to spawn a Beckon on the Infested Block Residue (random tick).");
      phaseSpawnEntryNine = cfg.getStringList("Phase 9 Spawn Entity List", "parasite_evolution_phases_9", phaseSpawnEntryNine, "Entity List that will spawn at phase 8." + entry);
      nineLevelDeploy = cfg.getInt("Phase 9 Lure Scent Level Desploy", "parasite_evolution_phases_9", nineLevelDeploy, 1, 8, "Level that the Scent will have when it spawns from a Lure Block of this Phase.");
      phaseOriginNine = cfg.getInt("Phase 9 Emerging Infestation Vector Cap", "parasite_evolution_phases_9", phaseOriginNine, 0, 2147483640, "Total number of EIVs in this Phase.");
      phaseOriginBonusSizeNine = (double)cfg.getFloat("Phase 9 Emerging Infestation Vector Size", "parasite_evolution_phases_9", (float)phaseOriginBonusSizeNine, 0.0F, 10.0F, "Bonus size growth to Vectors in this Phase.");
      phaseOriginBonusHealthNine = (double)cfg.getFloat("Phase 9 Emerging Infestation Vector Health", "parasite_evolution_phases_9", (float)phaseOriginBonusHealthNine, 0.0F, 10.0F, "Bonus health growth to Vectors in this Phase.");
      phaseVectorMultBonusNine = cfg.getInt("Phase 9 EIV Health Bonus", "parasite_evolution_phases_9", phaseVectorMultBonusNine, 1, 2147483640, "Health Multipler if EIVs are created in this phase.");
      getByteVal(cfg, "parasite_evolution_phases_9", "Phase 9 Dislodgment", disloPhaseNine, "Dislodgments that can be used in this phase");
      phaseDisloCooldownNine = (double)cfg.getFloat("Phase 9 Dislodgment Cooldown", "parasite_evolution_phases_9", (float)phaseDisloCooldownNine, 0.0F, 1.0E7F, "Extra Cooldown for each Dislodgment triggered in this phase.");
      phaseDisloDurationNine = (double)cfg.getFloat("Phase 9 Dislodgment Duration", "parasite_evolution_phases_9", (float)phaseDisloDurationNine, 0.0F, 1.0E7F, "Extra Duration for each Dislodgment triggered in this phase.");
      phaseDisloPointCostNine = (double)cfg.getFloat("Phase 9 Dislodgment Cost", "parasite_evolution_phases_9", (float)phaseDisloPointCostNine, 0.0F, 1.0E7F, "Extra Point Cost for each Dislodgment triggered in this phase.");
      phaseDisloMoreValueNine = (double)cfg.getFloat("Phase 9 Dislodgment Value", "parasite_evolution_phases_9", (float)phaseDisloMoreValueNine, 0.0F, 1.0E7F, "Extra Value Modifier for each Dislodgment triggered in this phase.");
   }

   private static void initevolution10Config(Configuration cfg) {
      String entry = " Ex. \"minecraft:zombie;1;3;90;0\"  Where: \n \"minecraft:zombie\" is the entity, \n \"1\" is the minimum group count. \n \"3\" is the maximum group count. \n \"90\" is spawn wten. \n";
      phaseKillsTen = cfg.getInt("Phase 10 Points", "parasite_evolution_phases_10", phaseKillsTen, 0, 2147483640, "Number of Points required to reach Phase 10.");
      phaseKillCountPlusTen = (double)cfg.getFloat("Phase 10 Killcount Plus", "parasite_evolution_phases_10", (float)phaseKillCountPlusTen, 0.0F, 100.0F, "Each second the killcount will go up by this amount.");
      phaseMaxParasiteIDTen = (byte)cfg.getInt("Phase 10 Maximum Parasite ID", "parasite_evolution_phases_10", phaseMaxParasiteIDTen, 0, 100, "If a parasite ID is equal to or greater than this number, the parasite will not spawn.");
      phaseCancelParasiteIDTen = (byte)cfg.getInt("Phase 10 Minimum Parasite ID", "parasite_evolution_phases_10", phaseCancelParasiteIDTen, 0, 100, "If a parasite ID is equal to or less than this number, the parasite will not spawn.");
      reinforcementSystemChanceTen = (double)cfg.getFloat("Phase 10 Reinforcement System Chance", "parasite_evolution_phases_10", (float)reinforcementSystemChanceTen, 0.0F, 1.0F, "Chance to spawn a Beckon when a parasite is killed.");
      beckonStageIGrowPenaltyTen = (double)cfg.getFloat("Phase 10 Nexus Stage I Grow Stunned", "parasite_evolution_phases_10", (float)beckonStageIGrowPenaltyTen, 0.0F, 1.0F, "Chance (1=100%) to failed to grow for Nexus SI.");
      beckonStageIIGrowPenaltyTen = (double)cfg.getFloat("Phase 10 Nexus Stage II Grow Stunned", "parasite_evolution_phases_10", (float)beckonStageIIGrowPenaltyTen, 0.0F, 1.0F, "Chance (1=100%) to failed to grow for Nexus SII.");
      beckonStageIIIGrowPenaltyTen = (double)cfg.getFloat("Phase 10 Nexus Stage III Grow Stunned", "parasite_evolution_phases_10", (float)beckonStageIIIGrowPenaltyTen, 0.0F, 1.0F, "Chance (1=100%) to failed to grow for Nexus SIII.");
      mobSpawningCOTHChanceTen = (double)cfg.getFloat("Phase 10 Mob Spawn With COTH", "parasite_evolution_phases_10", (float)mobSpawningCOTHChanceTen, 0.0F, 1.0F, "Chance (1=100%) for an entity to spawn with COTH (amp 0).");
      cropGrowStunnedTen = (double)cfg.getFloat("Phase 10 Crop Grow Stunned", "parasite_evolution_phases_10", (float)cropGrowStunnedTen, 0.0F, 1.0F, "Chance (1=100%) for crop grow to be stunned.");
      luredValueTen = cfg.getInt("Phase 10 Lure Block Cooldown Value", "parasite_evolution_phases_10", luredValueTen, 0, 2147483640, "Cooldown added ot the parasites when using a Lure Block.");
      luredValueTenCool = cfg.getInt("Phase 10 Carcass Value", "parasite_evolution_phases_10", luredValueTenCool, 0, 2147483640, "Number of Points the parasites will lose when using a Carcass");
      phaseWarningTen = cfg.getString("Phase 10 Warning Message", "parasite_evolution_phases_10", phaseWarningTen, "Message sent to all players in the current world when parasites reach this Phase");
      sleepPenaltyTen = cfg.getInt("Phase 10 Sleep Penalty", "parasite_evolution_phases_10", sleepPenaltyTen, 0, 2147483640, "Number of Points gained when skipping the night.");
      phaseScentBonusTen = cfg.getInt("Phase 10 Scent Death Bonus", "parasite_evolution_phases_10", phaseScentBonusTen, 0, 1000, "Death bonus value used if parasite_collective_consciousness is enabled.");
      phaseScentReactionTen = (byte)cfg.getInt("Phase 10 Scent Reaction Bonus", "parasite_evolution_phases_10", phaseScentReactionTen, 0, 100, "Reaction bonus value used for a scent to go active.");
      phaseDelayTicksTen = cfg.getInt("Phase 10 Delay", "parasite_evolution_phases_10", phaseDelayTicksTen, 0, 2147483640, "Parasites will not be able to earn points until this time (seconds) has passed.");
      phaseResidueTen = cfg.getInt("Phase 10 Residue", "parasite_evolution_phases_10", phaseResidueTen, 0, 2147483640, "One in X to spawn a Beckon on the Infested Block Residue (random tick).");
      phaseSpawnEntryTen = cfg.getStringList("Phase 10 Spawn Entity List", "parasite_evolution_phases_10", phaseSpawnEntryTen, "Entity List that will spawn at phase 8." + entry);
      tenLevelDeploy = cfg.getInt("Phase 10 Lure Scent Level Desploy", "parasite_evolution_phases_10", tenLevelDeploy, 1, 8, "Level that the Scent will have when it spawns from a Lure Block of this Phase.");
      phaseTenTotalPoints = cfg.getInt("Phase 10 Total Points", "parasite_evolution_phases_10", phaseTenTotalPoints, 0, 2147483640, "Parasites can't earn more points than this.");
      phaseOriginTen = cfg.getInt("Phase 10 Emerging Infestation Vector Cap", "parasite_evolution_phases_10", phaseOriginTen, 0, 2147483640, "Total number of EIVs in this Phase.");
      phaseOriginBonusSizeTen = (double)cfg.getFloat("Phase 10 Emerging Infestation Vector Size", "parasite_evolution_phases_10", (float)phaseOriginBonusSizeTen, 0.0F, 10.0F, "Bonus size growth to Vectors in this Phase.");
      phaseOriginBonusHealthTen = (double)cfg.getFloat("Phase 10 Emerging Infestation Vector Health", "parasite_evolution_phases_10", (float)phaseOriginBonusHealthTen, 0.0F, 10.0F, "Bonus health growth to Vectors in this Phase.");
      phaseVectorMultBonusTen = cfg.getInt("Phase 10 EIV Health Bonus", "parasite_evolution_phases_10", phaseVectorMultBonusTen, 1, 2147483640, "Health Multipler if EIVs are created in this phase.");
      getByteVal(cfg, "parasite_evolution_phases_10", "Phase 10 Dislodgment", disloPhaseTen, "Dislodgments that can be used in this phase");
      phaseDisloCooldownTen = (double)cfg.getFloat("Phase 10 Dislodgment Cooldown", "parasite_evolution_phases_10", (float)phaseDisloCooldownTen, 0.0F, 1.0E7F, "Extra Cooldown for each Dislodgment triggered in this phase.");
      phaseDisloDurationTen = (double)cfg.getFloat("Phase 10 Dislodgment Duration", "parasite_evolution_phases_10", (float)phaseDisloDurationTen, 0.0F, 1.0E7F, "Extra Duration for each Dislodgment triggered in this phase.");
      phaseDisloPointCostTen = (double)cfg.getFloat("Phase 10 Dislodgment Cost", "parasite_evolution_phases_10", (float)phaseDisloPointCostTen, 0.0F, 1.0E7F, "Extra Point Cost for each Dislodgment triggered in this phase.");
      phaseDisloMoreValueTen = (double)cfg.getFloat("Phase 10 Dislodgment Value", "parasite_evolution_phases_10", (float)phaseDisloMoreValueTen, 0.0F, 1.0E7F, "Extra Value Modifier for each Dislodgment triggered in this phase.");
   }

   private static void inithivemindConfig(Configuration cfg) {
      cfg.addCustomCategoryComment("parasite_collective_consciousness", "Uwu");
      useOneMind = cfg.getBoolean("Collective Consciousness", "parasite_collective_consciousness", useOneMind, "Set to false if you want to disable CC");
      oneMinRangeCap = cfg.getInt("Follow Range Cap", "parasite_collective_consciousness", oneMinRangeCap, 0, 64, ".");
      oneMindPlayer = cfg.getBoolean("CC Player Only", "parasite_collective_consciousness", oneMindPlayer, "Set to true for CC to only work for players.");
      deleteifnoCC = cfg.getBoolean("CC Phase Locked", "parasite_collective_consciousness", deleteifnoCC, "Set to true for scents to be deleted if the phase is below CC required phase.");
      oneMindDebug = cfg.getBoolean("Scent Debug", "parasite_collective_consciousness", oneMindDebug, "Set to true if you want to see Scent entities");
      useScent = cfg.getBoolean("Scent", "parasite_collective_consciousness", useScent, "Set to false if you dont want Scent to spawn in your world");
      scentPlayer = cfg.getBoolean("Scent Player", "parasite_collective_consciousness", scentPlayer, "Set to true if you want Scent to be activated only by Players");
      scentDeathSpawning = (double)cfg.getFloat("Scent Spawn Death Parasite Chance", "parasite_collective_consciousness", (float)scentDeathSpawning, 0.0F, 1.0F, "Chance to spawn a Scent when a parasite is killed.");
      scentCap = cfg.getInt("Scent Cap", "parasite_collective_consciousness", scentCap, 1, 100, "Maximum number that can spawn in the world.");
      scentGoActive = (byte)cfg.getInt("Scent Death Point", "parasite_collective_consciousness", scentGoActive, 0, 10000000, "(This list is ignored if Evolution Phases are enabled, it has its own option).");
      scentSpawnWaves = cfg.getInt("Scent Wave Point", "parasite_collective_consciousness", scentSpawnWaves, 0, 10000000, ".");
      scentMiniDis = cfg.getInt("Scent Wave Minimum Distance", "parasite_collective_consciousness", scentMiniDis, 0, 10000000, ".");
      scentMaxDis = cfg.getInt("Scent Wave Maximum Distance", "parasite_collective_consciousness", scentMaxDis, 0, 10000000, ".");
      scentLifeDeath = cfg.getInt("Scent Added Lifespan With Death", "parasite_collective_consciousness", scentLifeDeath, 0, 10000000, "seconds.");
      scentLifeObserver = cfg.getInt("Scent Observer Mode LifeSpan", "parasite_collective_consciousness", scentLifeObserver, 0, 10000000, "seconds.");
      scentLifeTactical = cfg.getInt("Scent Tactical Mode Lifespan", "parasite_collective_consciousness", scentLifeTactical, 0, 10000000, "seconds.");
      scentSpacing = cfg.getInt("Minimum Space Between Scents", "parasite_collective_consciousness", scentSpacing, 0, 10000000, "Minimum distance the scent has to be from other scents. If a scent is within this distance from another scent, the newly-created (or loaded) scent will be deleted.");
      minAttriHealth = (double)cfg.getFloat("Scent Condition Minimum Health", "parasite_collective_consciousness", (float)minAttriHealth, 0.0F, 1000000.0F, "Minimum heatlh value that a mob must have for the scent to attack it.");
      minAttriArmor = (double)cfg.getFloat("Scent Condition Minimum Armor", "parasite_collective_consciousness", (float)minAttriArmor, 0.0F, 1000000.0F, "Minimum armor value that a mob must have for the scent to attack it.");
      minAttriDamage = (double)cfg.getFloat("Scent Condition Minimum Damage", "parasite_collective_consciousness", (float)minAttriDamage, 0.0F, 1000000.0F, "Minimum damage value that a mob must have for the scent to attack it.");
      minAttriFailCount = cfg.getInt("Scent Condition Number", "parasite_collective_consciousness", minAttriFailCount, 0, 3, "Number of conditions to be met for the Scent to attack a mob, set it to 0 to ignore them.");
   }

   private static void inithivemindscentlvl0Config(Configuration cfg) {
      scentLevelZero = cfg.getStringList("Scent Level 0 Mob Table", "parasite_collective_consciousness_scent_lvl_0", scentLevelZero, "Mobs the Scent will spawn at level 0");
      scentWaveMinimumZero = cfg.getInt("Scent Level 0 Minimum Wave Number", "parasite_collective_consciousness_scent_lvl_0", scentWaveMinimumZero, 0, 100, ".");
      scentWaveMaximumZero = cfg.getInt("Scent Level 0 Maximum Wave Number", "parasite_collective_consciousness_scent_lvl_0", scentWaveMaximumZero, 0, 100, ".");
      scentWaveMinMobWaveZero = cfg.getInt("Scent Level 0 Minimum Mob Wave Number", "parasite_collective_consciousness_scent_lvl_0", scentWaveMinMobWaveZero, 0, 100, ".");
      scentWaveMaxMobWaveZero = cfg.getInt("Scent Level 0 Maximum Mob Wave Number", "parasite_collective_consciousness_scent_lvl_0", scentWaveMaxMobWaveZero, 0, 100, ".");
   }

   private static void inithivemindscentlvl1Config(Configuration cfg) {
      scentLevelOne = cfg.getStringList("Scent Level 1 Mob Table", "parasite_collective_consciousness_scent_lvl_1", scentLevelOne, "Mobs the Scent will spawn at level 0");
      scentWaveMinimumOne = cfg.getInt("Scent Level 1 Minimum Wave Number", "parasite_collective_consciousness_scent_lvl_1", scentWaveMinimumOne, 0, 100, ".");
      scentWaveMaximumOne = cfg.getInt("Scent Level 1 Maximum Wave Number", "parasite_collective_consciousness_scent_lvl_1", scentWaveMaximumOne, 0, 100, ".");
      scentWaveMinMobWaveOne = cfg.getInt("Scent Level 1 Minimum Mob Wave Number", "parasite_collective_consciousness_scent_lvl_1", scentWaveMinMobWaveOne, 0, 100, ".");
      scentWaveMaxMobWaveOne = cfg.getInt("Scent Level 1 Maximum Mob Wave Number", "parasite_collective_consciousness_scent_lvl_1", scentWaveMaxMobWaveOne, 0, 100, ".");
      scentLevelPointsOne = cfg.getInt("Scent Level 1 Points Required", "parasite_collective_consciousness_scent_lvl_1", scentLevelPointsOne, 0, 1000000, ".");
   }

   private static void inithivemindscentlvl2Config(Configuration cfg) {
      scentLevelTwo = cfg.getStringList("Scent Level 2 Mob Table", "parasite_collective_consciousness_scent_lvl_2", scentLevelTwo, "Mobs the Scent will spawn at level 0");
      scentWaveMinimumTwo = cfg.getInt("Scent Level 2 Minimum Wave Number", "parasite_collective_consciousness_scent_lvl_2", scentWaveMinimumTwo, 0, 100, ".");
      scentWaveMaximumTwo = cfg.getInt("Scent Level 2 Maximum Wave Number", "parasite_collective_consciousness_scent_lvl_2", scentWaveMaximumTwo, 0, 100, ".");
      scentWaveMinMobWaveTwo = cfg.getInt("Scent Level 2 Minimum Mob Wave Number", "parasite_collective_consciousness_scent_lvl_2", scentWaveMinMobWaveTwo, 0, 100, ".");
      scentWaveMaxMobWaveTwo = cfg.getInt("Scent Level 2 Maximum Mob Wave Number", "parasite_collective_consciousness_scent_lvl_2", scentWaveMaxMobWaveTwo, 0, 100, ".");
      scentLevelPointsTwo = cfg.getInt("Scent Level 2 Points Required", "parasite_collective_consciousness_scent_lvl_2", scentLevelPointsTwo, 0, 1000000, ".");
   }

   private static void inithivemindscentlvl3Config(Configuration cfg) {
      scentLevelThree = cfg.getStringList("Scent Level 3 Mob Table", "parasite_collective_consciousness_scent_lvl_3", scentLevelThree, "Mobs the Scent will spawn at level 0");
      scentWaveMinimumThree = cfg.getInt("Scent Level 3 Minimum Wave Number", "parasite_collective_consciousness_scent_lvl_3", scentWaveMinimumThree, 0, 100, ".");
      scentWaveMaximumThree = cfg.getInt("Scent Level 3 Maximum Wave Number", "parasite_collective_consciousness_scent_lvl_3", scentWaveMaximumThree, 0, 100, ".");
      scentWaveMinMobWaveThree = cfg.getInt("Scent Level 3 Minimum Mob Wave Number", "parasite_collective_consciousness_scent_lvl_3", scentWaveMinMobWaveThree, 0, 100, ".");
      scentWaveMaxMobWaveThree = cfg.getInt("Scent Level 3 Maximum Mob Wave Number", "parasite_collective_consciousness_scent_lvl_3", scentWaveMaxMobWaveThree, 0, 100, ".");
      scentLevelPointsThree = cfg.getInt("Scent Level 3 Points Required", "parasite_collective_consciousness_scent_lvl_3", scentLevelPointsThree, 0, 1000000, ".");
   }

   private static void inithivemindscentlvl4Config(Configuration cfg) {
      scentLevelFour = cfg.getStringList("Scent Level 4 Mob Table", "parasite_collective_consciousness_scent_lvl_4", scentLevelFour, "Mobs the Scent will spawn at level 0");
      scentWaveMinimumFour = cfg.getInt("Scent Level 4 Minimum Wave Number", "parasite_collective_consciousness_scent_lvl_4", scentWaveMinimumFour, 0, 100, ".");
      scentWaveMaximumFour = cfg.getInt("Scent Level 4 Maximum Wave Number", "parasite_collective_consciousness_scent_lvl_4", scentWaveMaximumFour, 0, 100, ".");
      scentWaveMinMobWaveFour = cfg.getInt("Scent Level 4 Minimum Mob Wave Number", "parasite_collective_consciousness_scent_lvl_4", scentWaveMinMobWaveFour, 0, 100, ".");
      scentWaveMaxMobWaveFour = cfg.getInt("Scent Level 4 Maximum Mob Wave Number", "parasite_collective_consciousness_scent_lvl_4", scentWaveMaxMobWaveFour, 0, 100, ".");
      scentLevelPointsFour = cfg.getInt("Scent Level 4 Points Required", "parasite_collective_consciousness_scent_lvl_4", scentLevelPointsFour, 0, 1000000, ".");
   }

   private static void inithivemindscentlvl5Config(Configuration cfg) {
      scentLevelFive = cfg.getStringList("Scent Level 5 Mob Table", "parasite_collective_consciousness_scent_lvl_5", scentLevelFive, "Mobs the Scent will spawn at level 0");
      scentWaveMinimumFive = cfg.getInt("Scent Level 5 Minimum Wave Number", "parasite_collective_consciousness_scent_lvl_5", scentWaveMinimumFive, 0, 100, ".");
      scentWaveMaximumFive = cfg.getInt("Scent Level 5 Maximum Wave Number", "parasite_collective_consciousness_scent_lvl_5", scentWaveMaximumFive, 0, 100, ".");
      scentWaveMinMobWaveFive = cfg.getInt("Scent Level 5 Minimum Mob Wave Number", "parasite_collective_consciousness_scent_lvl_5", scentWaveMinMobWaveFive, 0, 100, ".");
      scentWaveMaxMobWaveFive = cfg.getInt("Scent Level 5 Maximum Mob Wave Number", "parasite_collective_consciousness_scent_lvl_5", scentWaveMaxMobWaveFive, 0, 100, ".");
      scentLevelPointsFive = cfg.getInt("Scent Level 5 Points Required", "parasite_collective_consciousness_scent_lvl_5", scentLevelPointsFive, 0, 1000000, ".");
   }

   private static void inithivemindscentlvl6Config(Configuration cfg) {
      scentLevelSix = cfg.getStringList("Scent Level 6 Mob Table", "parasite_collective_consciousness_scent_lvl_6", scentLevelSix, "Mobs the Scent will spawn at level 0");
      scentWaveMinimumSix = cfg.getInt("Scent Level 6 Minimum Wave Number", "parasite_collective_consciousness_scent_lvl_6", scentWaveMinimumSix, 0, 100, ".");
      scentWaveMaximumSix = cfg.getInt("Scent Level 6 Maximum Wave Number", "parasite_collective_consciousness_scent_lvl_6", scentWaveMaximumSix, 0, 100, ".");
      scentWaveMinMobWaveSix = cfg.getInt("Scent Level 6 Minimum Mob Wave Number", "parasite_collective_consciousness_scent_lvl_6", scentWaveMinMobWaveSix, 0, 100, ".");
      scentWaveMaxMobWaveSix = cfg.getInt("Scent Level 6 Maximum Mob Wave Number", "parasite_collective_consciousness_scent_lvl_6", scentWaveMaxMobWaveSix, 0, 100, ".");
      scentLevelPointsSix = cfg.getInt("Scent Level 6 Points Required", "parasite_collective_consciousness_scent_lvl_6", scentLevelPointsSix, 0, 1000000, ".");
   }

   private static void inithivemindscentlvl7Config(Configuration cfg) {
      scentLevelSeven = cfg.getStringList("Scent Level 7 Mob Table", "parasite_collective_consciousness_scent_lvl_7", scentLevelSeven, "Mobs the Scent will spawn at level 0");
      scentWaveMinimumSeven = cfg.getInt("Scent Level 7 Minimum Wave Number", "parasite_collective_consciousness_scent_lvl_7", scentWaveMinimumSeven, 0, 100, ".");
      scentWaveMaximumSeven = cfg.getInt("Scent Level 7 Maximum Wave Number", "parasite_collective_consciousness_scent_lvl_7", scentWaveMaximumSeven, 0, 100, ".");
      scentWaveMinMobWaveSeven = cfg.getInt("Scent Level 7 Minimum Mob Wave Number", "parasite_collective_consciousness_scent_lvl_7", scentWaveMinMobWaveSeven, 0, 100, ".");
      scentWaveMaxMobWaveSeven = cfg.getInt("Scent Level 7 Maximum Mob Wave Number", "parasite_collective_consciousness_scent_lvl_7", scentWaveMaxMobWaveSeven, 0, 100, ".");
      scentLevelPointsSeven = cfg.getInt("Scent Level 7 Points Required", "parasite_collective_consciousness_scent_lvl_7", scentLevelPointsSeven, 0, 1000000, ".");
   }

   private static void inithivemindscentlvl8Config(Configuration cfg) {
      scentLevelEight = cfg.getStringList("Scent Level 8 Mob Table", "parasite_collective_consciousness_scent_lvl_8", scentLevelEight, "Mobs the Scent will spawn at level 0");
      scentWaveMinimumEight = cfg.getInt("Scent Level 8 Minimum Wave Number", "parasite_collective_consciousness_scent_lvl_8", scentWaveMinimumEight, 0, 100, ".");
      scentWaveMaximumEight = cfg.getInt("Scent Level 8 Maximum Wave Number", "parasite_collective_consciousness_scent_lvl_8", scentWaveMaximumEight, 0, 100, ".");
      scentWaveMinMobWaveEight = cfg.getInt("Scent Level 8 Minimum Mob Wave Number", "parasite_collective_consciousness_scent_lvl_8", scentWaveMinMobWaveEight, 0, 100, ".");
      scentWaveMaxMobWaveEight = cfg.getInt("Scent Level 8 Maximum Mob Wave Number", "parasite_collective_consciousness_scent_lvl_8", scentWaveMaxMobWaveEight, 0, 100, ".");
      scentLevelPointsEight = cfg.getInt("Scent Level 8 Points Required", "parasite_collective_consciousness_scent_lvl_8", scentLevelPointsEight, 0, 1000000, ".");
   }

   private static void inittotaldevelopmentConfig(Configuration cfg) {
      String levelDescription = " \n In Ubiquitous Development, the progress of the parasites is undivided, regardless of the phases \n they will have at their disposal elements that will aid their dominance\n \n This works in levels and these levels increase or decrease depending on the progress of the phases in each dimension\n and how many dimensions are infected\n \n The points needed for each level are calculated by adding the current phase of each dimension\n ";
      cfg.addCustomCategoryComment("parasite_ubiquitous_development", "Ubiquitous Development" + levelDescription);
      deveMobChance = (double)cfg.getFloat("Ubiquitous Development Mob Chance", "parasite_ubiquitous_development", (float)deveMobChance, 0.0F, 1.0F, "Chance to swap Evolution mob list to Ubiquitous mob list");
      deveDisloUse = cfg.getInt("Ubiquitous Development Dislodgment", "parasite_ubiquitous_development", deveDisloUse, 0, 100, "From this level on, Dislodgment System will be active.");
      deveMergeUse = cfg.getInt("Ubiquitous Development Merge", "parasite_ubiquitous_development", deveMergeUse, 0, 100, "From this level on, Assimilated will be able to merge.");
      deveOnemindUse = cfg.getInt("Ubiquitous Development Collective Consciousness", "parasite_ubiquitous_development", deveOnemindUse, 0, 100, "From this level on, CC will be active.");
      deveScentUse = cfg.getInt("Ubiquitous Development Scent", "parasite_ubiquitous_development", deveScentUse, 0, 100, "From this level on, Scent will be active.");
      deveOriginlessUse = cfg.getInt("Ubiquitous Development Vectorless", "parasite_ubiquitous_development", deveOriginlessUse, 0, 100, "From this level on, Parasites will be able to spawn outside of vectors.");
      deveColoniesUse = cfg.getInt("Ubiquitous Development Colonies", "parasite_ubiquitous_development", deveColoniesUse, 0, 100, "From this level on, Colonies will be constructed.");
      deveNodesUse = cfg.getInt("Ubiquitous Development Nodes", "parasite_ubiquitous_development", deveNodesUse, 0, 100, "From this level on, Nodes will spread in the world.");
      deveHivesUse = cfg.getInt("Ubiquitous Development Hives", "parasite_ubiquitous_development", deveHivesUse, 0, 100, "From this level on, Hives will be constructed.");
      deveNestsUse = cfg.getInt("Ubiquitous Development Nests", "parasite_ubiquitous_development", deveNestsUse, 0, 100, "From this level on, Dispatcher/Rooters will be able to spawn.");
      deveAlwaysVariantUse = cfg.getInt("Ubiquitous Development Variants", "parasite_ubiquitous_development", deveAlwaysVariantUse, 0, 100, "From this level on, variants will be common.");
   }

   private static void inittotaldevelopmentOneConfig(Configuration cfg) {
      deveMiniDimsOne = cfg.getInt("Development Level 1 Minimum Dimensions", "parasite_ubiquitous_development_1", deveMiniDimsOne, 0, 100, "Number of infected dimensions requierd to reach this level.");
      devePointsOne = cfg.getInt("Development Level 1 Points", "parasite_ubiquitous_development_1", devePointsOne, 0, 100, "Points required to reach this level.");
      deveSpawnEntryUDOne = cfg.getStringList("Development Level 1 Mob List", "parasite_collective_consciousness_scent_lvl_0", deveSpawnEntryUDOne, "Mob list used in this level");
   }

   private static void inittotaldevelopmentTwoConfig(Configuration cfg) {
      deveMiniDimsTwo = cfg.getInt("Development Level 2 Minimum Dimensions", "parasite_ubiquitous_development_1", deveMiniDimsTwo, 0, 100, "Number of infected dimensions requierd to reach this level.");
      devePointsTwo = cfg.getInt("Development Level 2 Points", "parasite_ubiquitous_development_1", devePointsTwo, 0, 100, "Points required to reach this level.");
      deveSpawnEntryUDTwo = cfg.getStringList("Development Level 2 Mob List", "parasite_collective_consciousness_scent_lvl_0", deveSpawnEntryUDTwo, "Mob list used in this level");
   }

   private static void inittotaldevelopmentThreeConfig(Configuration cfg) {
      deveMiniDimsThree = cfg.getInt("Development Level 3 Minimum Dimensions", "parasite_ubiquitous_development_1", deveMiniDimsThree, 0, 100, "Number of infected dimensions requierd to reach this level.");
      devePointsThree = cfg.getInt("Development Level 3 Points", "parasite_ubiquitous_development_1", devePointsThree, 0, 100, "Points required to reach this level.");
      deveSpawnEntryUDThree = cfg.getStringList("Development Level 3 Mob List", "parasite_collective_consciousness_scent_lvl_0", deveSpawnEntryUDThree, "Mob list used in this level");
   }

   private static void inittotaldevelopmentFourConfig(Configuration cfg) {
      deveMiniDimsFour = cfg.getInt("Development Level 4 Minimum Dimensions", "parasite_ubiquitous_development_1", deveMiniDimsFour, 0, 100, "Number of infected dimensions requierd to reach this level.");
      devePointsFour = cfg.getInt("Development Level 4 Points", "parasite_ubiquitous_development_1", devePointsFour, 0, 100, "Points required to reach this level.");
      deveSpawnEntryUDFour = cfg.getStringList("Development Level 4 Mob List", "parasite_collective_consciousness_scent_lvl_0", deveSpawnEntryUDFour, "Mob list used in this level");
   }

   private static void initdisloMainConfig(Configuration cfg) {
      String dess = " \n List of triggers IDs \n \n 0 - Rightclicking a block\n 1 - Picking up xp\n 2 - Picking up an item\n 3 - Player Healing\n 4 - Drawing a bow, eating Food, Drinking Potions/Milk\n 5 - Closing UI\n 10 - Parasite Death\n 11 - Parasite Block Break\n 12 - Parasite Nexus Stage I Death\n 13 - Parasite Nexus Stage II Death\n 14 - Parasite Nexus Stage III Death\n 15 - Parasite Nexus Stage IV Death\n 16 - Purifier Block Tick\n 17 - Parasite Node Core Block Break\n 18 - Parasite Colony Core Block Break\n \n List of current codes and effects:\n \n --0-- \n COTH effect will ignore amplifier value and will trigger itself at max level\n Code value is not important\n \n --1-- \n COTH will spawn higher tier parasites depending of code value\n Higher code value is equal to higher level\n -1st level: Feral versions will spawn\n -2nd level: Primitive versions will spawn\n -3rd level: Adapted versions will spawn\n -4th and last level: Pure versions will spawn\n \n --2-- \n Killing parasites will spawn higher tier unit(s)\n Code value are deaths required\n \n --3-- \n Parasites spawn with potion effects\n Code value is amplifier of the effect\n \n --4-- \n Parasites will spawn with more health/damage/armor\n Code value is multiplier\n \n --5-- \n Owo\n \n --6-- \n Parasites will consume more item durability\n Code value is multiplier\n -When attacking parasites, your mainhand/offhand will lose extra durability\n -When attacked by parasites, your amor will lose extra durability\n \n --7-- \n Parasites when killed, will heal nearby parasites\n Code value is amount of healing\n \n --8-- \n Parasites when killed, will damage nearby non-parasite mobs\n Code value is damage dealt\n \n --9-- \n Parasites when killed, will drain food of nearby players\n Code value is amount to drain\n \n --10-- \n Killing infected versions can spawn a higer tier parasite unit\n Higher code value is equal to higher level\n -1st level: Primitive will spawn\n -2nd level: Adapted version will spawn\n -3rd and last level: Pure version will spawn\n \n --11-- \n Parasites now are immune to negative potion effects\n Code value is not important\n \n --12-- \n All non-parasite mobs will have their health drained\n Code value is amount \n \n --13-- \n All players will have their food drained\n Code value is amount\n \n --14-- \n Evolution phase will use next phase spawn list\n Code value will add up to the current phase mob list\n \n --15-- \n Parasite growl noise cancelled\n Code value is not important\n \n --16-- \n Parasite walk noise cancelled\n Code value is not important\n \n --17-- \n Parasites will disable shields and spoil food\n Code value is not important\n \n --18-- \n Parasite when killed, will not drop loot, xp\n Code value is not important\n \n --19-- \n Parasite killcount will increase overtime\n Code value is amount\n \n --20-- \n Walking Heads/Moving Flesh/Remains/Incomplete Forms will get a new body\n Code value is not important\n \n --21-- \n Parasites cannot be killef unless they are burning\n Code value is not important\n \n --22-- \n \n \n --23-- \n \n \n --24-- \n \n \n --25-- \n Parasites have a chance to spawn when breaking parasite blocks\n Higher code value is equal to higher level\n -1st level: Assimilated versions will spawn\n -2nd level: Feral versions will spawn\n -3rd level: Primitive versions will spawn\n -4th level: Adapted versions will spawn\n -5th and last level: Pure versions will spawn\n ";
      cfg.addCustomCategoryComment("parasite_dislodgment", "Dislodgment" + dess);
      chanceEventRightClickB = (double)cfg.getFloat("Trigger RightClick Block", "parasite_dislodgment", (float)chanceEventRightClickB, 0.0F, 1.0F, "Trigger 0.");
      chanceEventXPPickUp = (double)cfg.getFloat("Trigger XP Pickup", "parasite_dislodgment", (float)chanceEventXPPickUp, 0.0F, 1.0F, "Trigger 1.");
      chanceEventItemPickUp = (double)cfg.getFloat("Trigger Item Pickup", "parasite_dislodgment", (float)chanceEventItemPickUp, 0.0F, 1.0F, "Trigger 2.");
      chanceEventHealing = (double)cfg.getFloat("Trigger Healing", "parasite_dislodgment", (float)chanceEventHealing, 0.0F, 1.0F, "Trigger 3.");
      chanceEventUsteItem = (double)cfg.getFloat("Trigger Item Use", "parasite_dislodgment", (float)chanceEventUsteItem, 0.0F, 1.0F, "Trigger 4.");
      chanceEventMEnuClose = (double)cfg.getFloat("Trigger UI Close", "parasite_dislodgment", (float)chanceEventMEnuClose, 0.0F, 1.0F, "Trigger 5.");
      chanceEventParaDeath = (double)cfg.getFloat("Trigger Parasite Death", "parasite_dislodgment", (float)chanceEventParaDeath, 0.0F, 1.0F, "Chance (1=100%) to activate Trigger 10.");
      chanceEventParaBlockB = (double)cfg.getFloat("Trigger Parasite Block Break", "parasite_dislodgment", (float)chanceEventParaBlockB, 0.0F, 1.0F, "Chance (1=100%) to activate Trigger 11.");
      chanceEventParaNexusID = (double)cfg.getFloat("Trigger Parasite Nexus I Death", "parasite_dislodgment", (float)chanceEventParaNexusID, 0.0F, 1.0F, "Chance (1=100%) to activate Trigger 12.");
      chanceEventParaNexusIID = (double)cfg.getFloat("Trigger Parasite Nexus II Death", "parasite_dislodgment", (float)chanceEventParaNexusIID, 0.0F, 1.0F, "Chance (1=100%) to activate Trigger 13.");
      chanceEventParaNexusIIID = (double)cfg.getFloat("Trigger Parasite Nexus III Death", "parasite_dislodgment", (float)chanceEventParaNexusIIID, 0.0F, 1.0F, "Chance (1=100%) to activate Trigger 14.");
      chanceEventParaNexusIVD = (double)cfg.getFloat("Trigger Parasite Nexus IV Death", "parasite_dislodgment", (float)chanceEventParaNexusIVD, 0.0F, 1.0F, "Chance (1=100%) to activate Trigger 15.");
      chanceEventParaPurifier = (double)cfg.getFloat("Trigger Purifier", "parasite_dislodgment", (float)chanceEventParaPurifier, 0.0F, 1.0F, "Chance (1=100%) to activate Trigger 16.");
      chanceEventParaNodeC = (double)cfg.getFloat("Trigger Parasite Node Core Break", "parasite_dislodgment", (float)chanceEventParaNodeC, 0.0F, 1.0F, "Chance (1=100%) to activate Trigger 17.");
      chanceEventParaColonyC = (double)cfg.getFloat("Trigger Parasite Colony Core Break", "parasite_dislodgment", (float)chanceEventParaColonyC, 0.0F, 1.0F, "Chance (1=100%) to activate Trigger 18.");
      disloGlobalCooldown = cfg.getInt("Dislo Global Cooldown", "parasite_dislodgment", disloGlobalCooldown, 0, 1000000, "Global cooldown in ticks.");
      disloSeconds = cfg.getInt("Dislo Update Cooldown", "parasite_dislodgment", disloSeconds, 0, 500000, "Update cooldown for codes.");
      disloCOTHSpy = cfg.getInt("Dislo COTH Spying", "parasite_dislodgment", disloCOTHSpy, 0, 70, "Non-parasite triggers need this number of mobs with coth for them to work (radius of 5 check).");
      getByteVal(cfg, "parasite_dislodgment", "Dislo 000 Trigger List", disloCOTHIgnoreAmpEH, "List of triggers where dislodgment number 0 can trigger");
      getByteVal(cfg, "parasite_dislodgment", "Dislo 001 Trigger List", disloCOTHTiersEH, "List of triggers where dislodgment number 1 can trigger");
      getByteVal(cfg, "parasite_dislodgment", "Dislo 002 Trigger List", disloSummonByDeathEH, "List of triggers where dislodgment number 2 can trigger");
      getByteVal(cfg, "parasite_dislodgment", "Dislo 003 Trigger List", disloPotiEffEH, "List of triggers where dislodgment number 3 can trigger");
      getByteVal(cfg, "parasite_dislodgment", "Dislo 004 Trigger List", dislostatsEH, "List of triggers where dislodgment number 4 can trigger");
      getByteVal(cfg, "parasite_dislodgment", "Dislo 005 Trigger List", disloDeathRaidEH, "List of triggers where dislodgment number 5 can trigger");
      getByteVal(cfg, "parasite_dislodgment", "Dislo 006 Trigger List", disloItemDuraEH, "List of triggers where dislodgment number 6 can trigger");
      getByteVal(cfg, "parasite_dislodgment", "Dislo 007 Trigger List", disloHealingDeathEH, "List of triggers where dislodgment number 7 can trigger");
      getByteVal(cfg, "parasite_dislodgment", "Dislo 008 Trigger List", disloDamageDeathEH, "List of triggers where dislodgment number 8 can trigger");
      getByteVal(cfg, "parasite_dislodgment", "Dislo 009 Trigger List", disloFoodDeathEH, "List of triggers where dislodgment number 9 can trigger");
      getByteVal(cfg, "parasite_dislodgment", "Dislo 010 Trigger List", disloDeathHighVerionsEH, "List of triggers where dislodgment number 10 can trigger");
      getByteVal(cfg, "parasite_dislodgment", "Dislo 011 Trigger List", disloParasiteNoPotionEH, "List of triggers where dislodgment number 11 can trigger");
      getByteVal(cfg, "parasite_dislodgment", "Dislo 012 Trigger List", disloHealthDrainingEH, "List of triggers where dislodgment number 12 can trigger");
      getByteVal(cfg, "parasite_dislodgment", "Dislo 013 Trigger List", disloFoodDrainingEH, "List of triggers where dislodgment number 13 can trigger");
      getByteVal(cfg, "parasite_dislodgment", "Dislo 014 Trigger List", disloNextPhaseLEH, "List of triggers where dislodgment number 14 can trigger");
      getByteVal(cfg, "parasite_dislodgment", "Dislo 015 Trigger List", disloGrowlNoiseEH, "List of triggers where dislodgment number 15 can trigger");
      getByteVal(cfg, "parasite_dislodgment", "Dislo 016 Trigger List", disloWalkNoiseEH, "List of triggers where dislodgment number 16 can trigger");
      getByteVal(cfg, "parasite_dislodgment", "Dislo 017 Trigger List", disloShieldFoodEH, "List of triggers where dislodgment number 17 can trigger");
      getByteVal(cfg, "parasite_dislodgment", "Dislo 018 Trigger List", disloLootXpCancEH, "List of triggers where dislodgment number 18 can trigger");
      getByteVal(cfg, "parasite_dislodgment", "Dislo 019 Trigger List", disloKillcountIncEH, "List of triggers where dislodgment number 19 can trigger");
      getByteVal(cfg, "parasite_dislodgment", "Dislo 020 Trigger List", disloGiveBodiesEH, "List of triggers where dislodgment number 20 can trigger");
      getByteVal(cfg, "parasite_dislodgment", "Dislo 021 Trigger List", disloPhasePobyteEH, "List of triggers where dislodgment number 21 can trigger");
      getByteVal(cfg, "parasite_dislodgment", "Dislo 022 Trigger List", disloNodeColoNoLimitEH, "List of triggers where dislodgment number 22 can trigger");
      getByteVal(cfg, "parasite_dislodgment", "Dislo 023 Trigger List", disloColonyNoLimitEH, "List of triggers where dislodgment number 23 can trigger");
      getByteVal(cfg, "parasite_dislodgment", "Dislo 024 Trigger List", disloNexusGrowthEH, "List of triggers where dislodgment number 24 can trigger");
      getByteVal(cfg, "parasite_dislodgment", "Dislo 025 Trigger List", disloParasiteBlockEH, "List of triggers where dislodgment number 25 can trigger");
   }

   private static void initdislo000Config(Configuration cfg) {
      disloCOTHIgnoreAmp = cfg.getBoolean("Dislo 0 Enabled", "parasite_dislodgment_000", disloCOTHIgnoreAmp, "Set to false to disable this");
      disloCOTHIgnoreAmpPrice = cfg.getInt("Dislo 0 Point Cost", "parasite_dislodgment_000", disloCOTHIgnoreAmpPrice, 0, 2000000000, "Base Evolution Point Cost.");
      disloCOTHIgnoreAmpDuration = cfg.getInt("Dislo 0 Duration", "parasite_dislodgment_000", disloCOTHIgnoreAmpDuration, 0, 2000000000, "Base duration in seconds.");
      disloCOTHIgnoreAmpCooldown = cfg.getInt("Dislo 0 Point Cooldown", "parasite_dislodgment_000", disloCOTHIgnoreAmpCooldown, 0, 2000000000, "Cooldown in seconds.");
      disloCOTHIgnoreAmpStartMess = cfg.getString("Dislo 0 Start", "parasite_dislodgment_000", disloCOTHIgnoreAmpStartMess, "Starting message ");
      disloCOTHIgnoreAmpEndMess = cfg.getString("Dislo 0 End", "parasite_dislodgment_000", disloCOTHIgnoreAmpEndMess, "Ending message");
   }

   private static void initdislo001Config(Configuration cfg) {
      disloCOTHTiers = cfg.getBoolean("Dislo 1 Enabled", "parasite_dislodgment_001", disloCOTHTiers, "Set to false to disable this");
      disloCOTHTiersPrice = cfg.getInt("Dislo 1 Point Cost", "parasite_dislodgment_001", disloCOTHTiersPrice, 0, 2000000000, "Base Evolution Point Cost.");
      disloCOTHTiersValue = cfg.getInt("Dislo 1 Value", "parasite_dislodgment_001", disloCOTHTiersValue, 0, 2000000000, "Base Value, will spawn Feral version.");
      disloCOTHTiersValue1 = cfg.getInt("Dislo 1 Value Primitive", "parasite_dislodgment_001", disloCOTHTiersValue1, 0, 2000000000, "Minimum value for Primitive version.");
      disloCOTHTiersValue2 = cfg.getInt("Dislo 1 Value Adapted", "parasite_dislodgment_001", disloCOTHTiersValue2, 0, 2000000000, "Minimum Value for Adapted version.");
      disloCOTHTiersValue3 = cfg.getInt("Dislo 1 Value Pure", "parasite_dislodgment_001", disloCOTHTiersValue3, 0, 2000000000, "Minimum Value for Pure version.");
      disloCOTHTiersDuration = cfg.getInt("Dislo 1 Duration", "parasite_dislodgment_001", disloCOTHTiersDuration, 0, 2000000000, "Base duration in seconds.");
      disloCOTHTiersCooldown = cfg.getInt("Dislo 1 Point Cooldown", "parasite_dislodgment_001", disloCOTHTiersCooldown, 0, 2000000000, "Cooldown in seconds.");
      disloCOTHTiersStartMess = cfg.getString("Dislo 1 Start", "parasite_dislodgment_001", disloCOTHTiersStartMess, "Starting message ");
      disloCOTHTiersEndMess = cfg.getString("Dislo 1 End", "parasite_dislodgment_001", disloCOTHTiersEndMess, "Ending message");
   }

   private static void initdislo002Config(Configuration cfg) {
      disloSummonByDeath = cfg.getBoolean("Dislo 2 Enabled", "parasite_dislodgment_002", disloSummonByDeath, "Set to false to disable this");
      disloSummonByDeathPrice = cfg.getInt("Dislo 2 Point Cost", "parasite_dislodgment_002", disloSummonByDeathPrice, 0, 2000000000, "Base Evolution Point Cost.");
      disloSummonByDeathValue = cfg.getInt("Dislo 2 Value", "parasite_dislodgment_002", disloSummonByDeathValue, 0, 2000000000, "Base Value.");
      disloSummonByDeathDuration = cfg.getInt("Dislo 2 Duration", "parasite_dislodgment_002", disloSummonByDeathDuration, 0, 2000000000, "Base duration in seconds.");
      disloSummonByDeathCooldown = cfg.getInt("Dislo 2 Point Cooldown", "parasite_dislodgment_002", disloSummonByDeathCooldown, 0, 2000000000, "Cooldown in seconds.");
      disloSummonByDeathKilling = cfg.getInt("Dislo 2 Deaths Requires", "parasite_dislodgment_002", disloSummonByDeathKilling, 0, 2000000000, "Parasite Death couter needed.");
      disloSummonByDeathStartMess = cfg.getString("Dislo 2 Start", "parasite_dislodgment_002", disloSummonByDeathStartMess, "Starting message ");
      disloSummonByDeathEndMess = cfg.getString("Dislo 2 End", "parasite_dislodgment_002", disloSummonByDeathEndMess, "Ending message");
      disloSummonByDeathMobs = cfg.getStringList("Dislo 2 Mob Table", "parasite_dislodgment_002", disloSummonByDeathMobs, "Mobs Dislo will spawn, the value is the mob");
   }

   private static void initdislo003Config(Configuration cfg) {
      disloPotiEff = cfg.getBoolean("Dislo 3 Enabled", "parasite_dislodgment_003", disloPotiEff, "Set to false to disable this");
      disloPotiEffPrice = cfg.getInt("Dislo 3 Point Cost", "parasite_dislodgment_003", disloPotiEffPrice, 0, 2000000000, "Base Evolution Point Cost.");
      disloPotiEffValue = cfg.getInt("Dislo 3 Value", "parasite_dislodgment_003", disloPotiEffValue, 0, 2000000000, "Base Value.");
      disloPotiEffDuration = cfg.getInt("Dislo 3 Duration", "parasite_dislodgment_003", disloPotiEffDuration, 0, 2000000000, "Base duration in seconds.");
      disloPotiEffCooldown = cfg.getInt("Dislo 3 Point Cooldown", "parasite_dislodgment_003", disloPotiEffCooldown, 0, 2000000000, "Cooldown in seconds.");
      disloPotiEffStartMess = cfg.getString("Dislo 3 Start", "parasite_dislodgment_003", disloPotiEffStartMess, "Starting message ");
      disloPotiEffEndMess = cfg.getString("Dislo 3 End", "parasite_dislodgment_003", disloPotiEffEndMess, "Ending message");
      disloPotiEffEffects = cfg.getStringList("Dislo 3 Effect Table", "parasite_dislodgment_003", disloPotiEffEffects, "Effects that will be used");
   }

   private static void initdislo004Config(Configuration cfg) {
      dislostats = cfg.getBoolean("Dislo 4 Enabled", "parasite_dislodgment_004", dislostats, "Set to false to disable this");
      dislostatsPrice = cfg.getInt("Dislo 4 Point Cost", "parasite_dislodgment_004", dislostatsPrice, 0, 2000000000, "Base Evolution Point Cost.");
      dislostatsValue = cfg.getInt("Dislo 4 Value", "parasite_dislodgment_004", dislostatsValue, 0, 2000000000, "Base Value.");
      dislostatsDuration = cfg.getInt("Dislo 4 Duration", "parasite_dislodgment_004", dislostatsDuration, 0, 2000000000, "Base duration in seconds.");
      dislostatsCooldown = cfg.getInt("Dislo 4 Point Cooldown", "parasite_dislodgment_004", dislostatsCooldown, 0, 2000000000, "Cooldown in seconds.");
      disloStatsStartMess = cfg.getString("Dislo 4 Start", "parasite_dislodgment_004", disloStatsStartMess, "Starting message ");
      disloStatsEndMess = cfg.getString("Dislo 4 End", "parasite_dislodgment_004", disloStatsEndMess, "Ending message");
   }

   private static void initdislo005Config(Configuration cfg) {
      disloDeathRaid = cfg.getBoolean("Dislo 5 Enabled", "parasite_dislodgment_005", disloDeathRaid, "Set to false to disable this");
      disloDeathRaidPrice = cfg.getInt("Dislo 5 Point Cost", "parasite_dislodgment_005", disloDeathRaidPrice, 0, 2000000000, "Base Evolution Point Cost.");
      disloDeathRaidValue = cfg.getInt("Dislo 5 Value", "parasite_dislodgment_005", disloDeathRaidValue, 0, 2000000000, "Base Value.");
      disloDeathRaidDuration = cfg.getInt("Dislo 5 Duration", "parasite_dislodgment_005", disloDeathRaidDuration, 0, 2000000000, "Base duration in seconds.");
      disloDeathRaidCooldown = cfg.getInt("Dislo 5 Point Cooldown", "parasite_dislodgment_005", disloDeathRaidCooldown, 0, 2000000000, "Cooldown in seconds.");
      disloDeathRaidS = cfg.getString("Dislo 5 Start", "parasite_dislodgment_005", disloDeathRaidS, "Starting message ");
      disloDeathRaidE = cfg.getString("Dislo 5 End", "parasite_dislodgment_005", disloDeathRaidE, "Ending message");
   }

   private static void initdislo006Config(Configuration cfg) {
      disloItemDura = cfg.getBoolean("Dislo 6 Enabled", "parasite_dislodgment_006", disloItemDura, "Set to false to disable this");
      disloItemDuraPrice = cfg.getInt("Dislo 6 Point Cost", "parasite_dislodgment_006", disloItemDuraPrice, 0, 2000000000, "Base Evolution Point Cost.");
      disloItemDuraValue = cfg.getInt("Dislo 6 Value", "parasite_dislodgment_006", disloItemDuraValue, 0, 2000000000, "Base Value.");
      disloItemDuraDuration = cfg.getInt("Dislo 6 Duration", "parasite_dislodgment_006", disloItemDuraDuration, 0, 2000000000, "Base duration in seconds.");
      disloItemDuraCooldown = cfg.getInt("Dislo 6 Point Cooldown", "parasite_dislodgment_006", disloItemDuraCooldown, 0, 2000000000, "Cooldown in seconds.");
      disloItemDuraS = cfg.getString("Dislo 6 Start", "parasite_dislodgment_006", disloItemDuraS, "Starting message ");
      disloItemDuraE = cfg.getString("Dislo 6 End", "parasite_dislodgment_006", disloItemDuraE, "Ending message");
   }

   private static void initdislo007Config(Configuration cfg) {
      disloHealingDeath = cfg.getBoolean("Dislo 7 Enabled", "parasite_dislodgment_007", disloHealingDeath, "Set to false to disable this");
      disloHealingDeathPrice = cfg.getInt("Dislo 7 Point Cost", "parasite_dislodgment_007", disloHealingDeathPrice, 0, 2000000000, "Base Evolution Point Cost.");
      disloHealingDeathValue = cfg.getInt("Dislo 7 Value", "parasite_dislodgment_007", disloHealingDeathValue, 0, 2000000000, "Base Value.");
      disloHealingDeathDuration = cfg.getInt("Dislo 7 Duration", "parasite_dislodgment_007", disloHealingDeathDuration, 0, 2000000000, "Base duration in seconds.");
      disloHealingDeathCooldown = cfg.getInt("Dislo 7 Point Cooldown", "parasite_dislodgment_007", disloHealingDeathCooldown, 0, 2000000000, "Cooldown in seconds.");
      disloHealingDeathS = cfg.getString("Dislo 7 Start", "parasite_dislodgment_007", disloHealingDeathS, "Starting message ");
      disloHealingDeathE = cfg.getString("Dislo 7 End", "parasite_dislodgment_007", disloHealingDeathE, "Ending message");
   }

   private static void initdislo008Config(Configuration cfg) {
      disloDamageDeath = cfg.getBoolean("Dislo 8 Enabled", "parasite_dislodgment_008", disloDamageDeath, "Set to false to disable this");
      disloDamageDeathPrice = cfg.getInt("Dislo 8 Point Cost", "parasite_dislodgment_008", disloDamageDeathPrice, 0, 2000000000, "Base Evolution Point Cost.");
      disloDamageDeathValue = cfg.getInt("Dislo 8 Value", "parasite_dislodgment_008", disloDamageDeathValue, 0, 2000000000, "Base Value.");
      disloDamageDeathDuration = cfg.getInt("Dislo 8 Duration", "parasite_dislodgment_008", disloDamageDeathDuration, 0, 2000000000, "Base duration in seconds.");
      disloDamageDeathCooldown = cfg.getInt("Dislo 8 Point Cooldown", "parasite_dislodgment_008", disloDamageDeathCooldown, 0, 2000000000, "Cooldown in seconds.");
      disloDamageDeathS = cfg.getString("Dislo 8 Start", "parasite_dislodgment_008", disloDamageDeathS, "Starting message ");
      disloDamageDeathE = cfg.getString("Dislo 8 End", "parasite_dislodgment_008", disloDamageDeathE, "Ending message");
   }

   private static void initdislo009Config(Configuration cfg) {
      disloFoodDeath = cfg.getBoolean("Dislo 9 Enabled", "parasite_dislodgment_009", disloFoodDeath, "Set to false to disable this");
      disloFoodDeathPrice = cfg.getInt("Dislo 9 Point Cost", "parasite_dislodgment_009", disloFoodDeathPrice, 0, 2000000000, "Base Evolution Point Cost.");
      disloFoodDeathValue = cfg.getInt("Dislo 9 Value", "parasite_dislodgment_009", disloFoodDeathValue, 0, 2000000000, "Base Value.");
      disloFoodDeathDuration = cfg.getInt("Dislo 9 Duration", "parasite_dislodgment_009", disloFoodDeathDuration, 0, 2000000000, "Base duration in seconds.");
      disloFoodDeathCooldown = cfg.getInt("Dislo 9 Point Cooldown", "parasite_dislodgment_009", disloFoodDeathCooldown, 0, 2000000000, "Cooldown in seconds.");
      disloFoodDeathS = cfg.getString("Dislo 9 Start", "parasite_dislodgment_009", disloFoodDeathS, "Starting message ");
      disloFoodDeathE = cfg.getString("Dislo 9 End", "parasite_dislodgment_009", disloFoodDeathE, "Ending message");
   }

   private static void initdislo010Config(Configuration cfg) {
      disloDeathHighVerions = cfg.getBoolean("Dislo 10 Enabled", "parasite_dislodgment_010", disloDeathHighVerions, "Set to false to disable this");
      disloDeathHighVerionsPrice = cfg.getInt("Dislo 10 Point Cost", "parasite_dislodgment_010", disloDeathHighVerionsPrice, 0, 2000000000, "Base Evolution Point Cost.");
      disloDeathHighVerionsValue = cfg.getInt("Dislo 10 Value", "parasite_dislodgment_010", disloDeathHighVerionsValue, 0, 2000000000, "Base Value, will spawn Primitive version.");
      disloDeathHighVerionsValue1 = cfg.getInt("Dislo 10 Value Adapted", "parasite_dislodgment_010", disloDeathHighVerionsValue1, 0, 2000000000, "Minimum value for Adapted version.");
      disloDeathHighVerionsValue2 = cfg.getInt("Dislo 10 Value Pure", "parasite_dislodgment_010", disloDeathHighVerionsValue2, 0, 2000000000, "Minimum value for Pure version.");
      disloDeathHighVerionsDuration = cfg.getInt("Dislo 10 Duration", "parasite_dislodgment_010", disloDeathHighVerionsDuration, 0, 2000000000, "Base duration in seconds.");
      disloDeathHighVerionsCooldown = cfg.getInt("Dislo 10 Point Cooldown", "parasite_dislodgment_010", disloDeathHighVerionsCooldown, 0, 2000000000, "Cooldown in seconds.");
      disloDeathHighVerionsS = cfg.getString("Dislo 10 Start", "parasite_dislodgment_010", disloDeathHighVerionsS, "Starting message ");
      disloDeathHighVerionsE = cfg.getString("Dislo 10 End", "parasite_dislodgment_010", disloDeathHighVerionsE, "Ending message");
      disloDeathHighVerionsChance = (double)cfg.getFloat("Dislo 10 Chance", "parasite_dislodgment_010", (float)disloDeathHighVerionsChance, 0.0F, 1.0F, "Chance 1=100% to spawn a Parasite.");
   }

   private static void initdislo011Config(Configuration cfg) {
      disloParasiteNoPotion = cfg.getBoolean("Dislo 11 Enabled", "parasite_dislodgment_011", disloParasiteNoPotion, "Set to false to disable this");
      disloParasiteNoPotionPrice = cfg.getInt("Dislo 11 Point Cost", "parasite_dislodgment_011", disloParasiteNoPotionPrice, 0, 2000000000, "Base Evolution Point Cost.");
      disloParasiteNoPotionDuration = cfg.getInt("Dislo 11 Duration", "parasite_dislodgment_011", disloParasiteNoPotionDuration, 0, 2000000000, "Base duration in seconds.");
      disloParasiteNoPotionCooldown = cfg.getInt("Dislo 11 Point Cooldown", "parasite_dislodgment_011", disloParasiteNoPotionCooldown, 0, 2000000000, "Cooldown in seconds.");
      disloParasiteNoPotionS = cfg.getString("Dislo 11 Start", "parasite_dislodgment_011", disloParasiteNoPotionS, "Starting message ");
      disloParasiteNoPotionE = cfg.getString("Dislo 11 End", "parasite_dislodgment_011", disloParasiteNoPotionE, "Ending message");
   }

   private static void initdislo012Config(Configuration cfg) {
      disloHealthDraining = cfg.getBoolean("Dislo 12 Enabled", "parasite_dislodgment_012", disloHealthDraining, "Set to false to disable this");
      disloHealthDrainingPrice = cfg.getInt("Dislo 12 Point Cost", "parasite_dislodgment_012", disloHealthDrainingPrice, 0, 2000000000, "Base Evolution Point Cost.");
      disloHealthDrainingValue = cfg.getInt("Dislo 12 Value", "parasite_dislodgment_012", disloHealthDrainingValue, 0, 2000000000, "Base Value.");
      disloHealthDrainingDuration = cfg.getInt("Dislo 12 Duration", "parasite_dislodgment_012", disloHealthDrainingDuration, 0, 2000000000, "Base duration in seconds.");
      disloHealthDrainingCooldown = cfg.getInt("Dislo 12 Point Cooldown", "parasite_dislodgment_012", disloHealthDrainingCooldown, 0, 2000000000, "Cooldown in seconds.");
      disloHealthDrainingS = cfg.getString("Dislo 12 Start", "parasite_dislodgment_012", disloHealthDrainingS, "Starting message ");
      disloHealthDrainingE = cfg.getString("Dislo 12 End", "parasite_dislodgment_012", disloHealthDrainingE, "Ending message");
   }

   private static void initdislo013Config(Configuration cfg) {
      disloFoodDraining = cfg.getBoolean("Dislo 13 Enabled", "parasite_dislodgment_013", disloFoodDraining, "Set to false to disable this");
      disloFoodDrainingPrice = cfg.getInt("Dislo 13 Point Cost", "parasite_dislodgment_013", disloFoodDrainingPrice, 0, 2000000000, "Base Evolution Point Cost.");
      disloFoodDrainingValue = cfg.getInt("Dislo 13 Value", "parasite_dislodgment_013", disloFoodDrainingValue, 0, 2000000000, "Base Value.");
      disloFoodDrainingDuration = cfg.getInt("Dislo 13 Duration", "parasite_dislodgment_013", disloFoodDrainingDuration, 0, 2000000000, "Base duration in seconds.");
      disloFoodDrainingCooldown = cfg.getInt("Dislo 13 Point Cooldown", "parasite_dislodgment_013", disloFoodDrainingCooldown, 0, 2000000000, "Cooldown in seconds.");
      disloFoodDrainingS = cfg.getString("Dislo 13 Start", "parasite_dislodgment_013", disloFoodDrainingS, "Starting message ");
      disloFoodDrainingE = cfg.getString("Dislo 13 End", "parasite_dislodgment_013", disloFoodDrainingE, "Ending message");
   }

   private static void initdislo014Config(Configuration cfg) {
      disloNextPhaseL = cfg.getBoolean("Dislo 14 Enabled", "parasite_dislodgment_014", disloNextPhaseL, "Set to false to disable this");
      disloNextPhaseLPrice = cfg.getInt("Dislo 14 Point Cost", "parasite_dislodgment_014", disloNextPhaseLPrice, 0, 2000000000, "Base Evolution Point Cost.");
      disloNextPhaseLValue = cfg.getInt("Dislo 14 Value", "parasite_dislodgment_014", disloNextPhaseLValue, 0, 2000000000, "Base Value.");
      disloNextPhaseLDuration = cfg.getInt("Dislo 14 Duration", "parasite_dislodgment_014", disloNextPhaseLDuration, 0, 2000000000, "Base duration in seconds.");
      disloNextPhaseLCooldown = cfg.getInt("Dislo 14 Point Cooldown", "parasite_dislodgment_014", disloNextPhaseLCooldown, 0, 2000000000, "Cooldown in seconds.");
      disloNextPhaseLS = cfg.getString("Dislo 14 Start", "parasite_dislodgment_014", disloNextPhaseLS, "Starting message ");
      disloNextPhaseLE = cfg.getString("Dislo 14 End", "parasite_dislodgment_014", disloNextPhaseLE, "Ending message");
   }

   private static void initdislo015Config(Configuration cfg) {
      disloGrowlNoise = cfg.getBoolean("Dislo 15 Enabled", "parasite_dislodgment_015", disloGrowlNoise, "Set to false to disable this");
      disloGrowlNoisePrice = cfg.getInt("Dislo 15 Point Cost", "parasite_dislodgment_015", disloGrowlNoisePrice, 0, 2000000000, "Base Evolution Point Cost.");
      disloGrowlNoiseDuration = cfg.getInt("Dislo 15 Duration", "parasite_dislodgment_015", disloGrowlNoiseDuration, 0, 2000000000, "Base duration in seconds.");
      disloGrowlNoiseCooldown = cfg.getInt("Dislo 15 Point Cooldown", "parasite_dislodgment_015", disloGrowlNoiseCooldown, 0, 2000000000, "Cooldown in seconds.");
      disloGrowlNoiseS = cfg.getString("Dislo 15 Start", "parasite_dislodgment_015", disloGrowlNoiseS, "Starting message ");
      disloGrowlNoiseE = cfg.getString("Dislo 15 End", "parasite_dislodgment_015", disloGrowlNoiseE, "Ending message");
   }

   private static void initdislo016Config(Configuration cfg) {
      disloWalkNoise = cfg.getBoolean("Dislo 16 Enabled", "parasite_dislodgment_016", disloWalkNoise, "Set to false to disable this");
      disloWalkNoisePrice = cfg.getInt("Dislo 16 Point Cost", "parasite_dislodgment_016", disloWalkNoisePrice, 0, 2000000000, "Base Evolution Point Cost.");
      disloWalkNoiseDuration = cfg.getInt("Dislo 16 Duration", "parasite_dislodgment_016", disloWalkNoiseDuration, 0, 2000000000, "Base duration in seconds.");
      disloWalkNoiseCooldown = cfg.getInt("Dislo 16 Point Cooldown", "parasite_dislodgment_016", disloWalkNoiseCooldown, 0, 2000000000, "Cooldown in seconds.");
      disloWalkNoiseS = cfg.getString("Dislo 16 Start", "parasite_dislodgment_016", disloWalkNoiseS, "Starting message ");
      disloWalkNoiseE = cfg.getString("Dislo 16 End", "parasite_dislodgment_016", disloWalkNoiseE, "Ending message");
   }

   private static void initdislo017Config(Configuration cfg) {
      disloShieldFood = cfg.getBoolean("Dislo 17 Enabled", "parasite_dislodgment_017", disloShieldFood, "Set to false to disable this");
      disloShieldFoodPrice = cfg.getInt("Dislo 17 Point Cost", "parasite_dislodgment_017", disloShieldFoodPrice, 0, 2000000000, "Base Evolution Point Cost.");
      disloShieldFoodDuration = cfg.getInt("Dislo 17 Duration", "parasite_dislodgment_017", disloShieldFoodDuration, 0, 2000000000, "Base duration in seconds.");
      disloShieldFoodCooldown = cfg.getInt("Dislo 17 Point Cooldown", "parasite_dislodgment_017", disloShieldFoodCooldown, 0, 2000000000, "Cooldown in seconds.");
      disloShieldFoodS = cfg.getString("Dislo 17 Start", "parasite_dislodgment_017", disloShieldFoodS, "Starting message ");
      disloShieldFoodE = cfg.getString("Dislo 17 End", "parasite_dislodgment_017", disloShieldFoodE, "Ending message");
   }

   private static void initdislo018Config(Configuration cfg) {
      disloLootXpCanc = cfg.getBoolean("Dislo 18 Enabled", "parasite_dislodgment_018", disloLootXpCanc, "Set to false to disable this");
      disloLootXpCancPrice = cfg.getInt("Dislo 18 Point Cost", "parasite_dislodgment_018", disloLootXpCancPrice, 0, 2000000000, "Base Evolution Point Cost.");
      disloLootXpCancDuration = cfg.getInt("Dislo 18 Duration", "parasite_dislodgment_018", disloLootXpCancDuration, 0, 2000000000, "Base duration in seconds.");
      disloLootXpCancCooldown = cfg.getInt("Dislo 18 Point Cooldown", "parasite_dislodgment_018", disloLootXpCancCooldown, 0, 2000000000, "Cooldown in seconds.");
      disloLootXpCancS = cfg.getString("Dislo 18 Start", "parasite_dislodgment_018", disloLootXpCancS, "Starting message ");
      disloLootXpCancE = cfg.getString("Dislo 18 End", "parasite_dislodgment_018", disloLootXpCancE, "Ending message");
   }

   private static void initdislo019Config(Configuration cfg) {
      disloKillcountInc = cfg.getBoolean("Dislo 19 Enabled", "parasite_dislodgment_019", disloKillcountInc, "Set to false to disable this");
      disloKillcountIncPrice = cfg.getInt("Dislo 19 Point Cost", "parasite_dislodgment_019", disloKillcountIncPrice, 0, 2000000000, "Base Evolution Point Cost.");
      disloKillcountIncValue = cfg.getInt("Dislo 19 Value", "parasite_dislodgment_019", disloKillcountIncValue, 0, 2000000000, "Base Value.");
      disloKillcountIncDuration = cfg.getInt("Dislo 19 Duration", "parasite_dislodgment_019", disloKillcountIncDuration, 0, 2000000000, "Base duration in seconds.");
      disloKillcountIncCooldown = cfg.getInt("Dislo 19 Point Cooldown", "parasite_dislodgment_019", disloKillcountIncCooldown, 0, 2000000000, "Cooldown in seconds.");
      disloKillcountIncS = cfg.getString("Dislo 19 Start", "parasite_dislodgment_019", disloKillcountIncS, "Starting message ");
      disloKillcountIncE = cfg.getString("Dislo 19 End", "parasite_dislodgment_019", disloKillcountIncE, "Ending message");
   }

   private static void initdislo020Config(Configuration cfg) {
      disloGiveBodies = cfg.getBoolean("Dislo 20 Enabled", "parasite_dislodgment_020", disloGiveBodies, "Set to false to disable this");
      disloGiveBodiesPrice = cfg.getInt("Dislo 20 Point Cost", "parasite_dislodgment_020", disloGiveBodiesPrice, 0, 2000000000, "Base Evolution Point Cost.");
      disloGiveBodiesDuration = cfg.getInt("Dislo 20 Duration", "parasite_dislodgment_020", disloGiveBodiesDuration, 0, 2000000000, "Base duration in seconds.");
      disloGiveBodiesCooldown = cfg.getInt("Dislo 20 Point Cooldown", "parasite_dislodgment_020", disloGiveBodiesCooldown, 0, 2000000000, "Cooldown in seconds.");
      disloGiveBodiesS = cfg.getString("Dislo 20 Start", "parasite_dislodgment_020", disloGiveBodiesS, "Starting message ");
      disloGiveBodiesE = cfg.getString("Dislo 20 End", "parasite_dislodgment_020", disloGiveBodiesE, "Ending message");
   }

   private static void initdislo021Config(Configuration cfg) {
      disloBurningDeath = cfg.getBoolean("Dislo 21 Enabled", "parasite_dislodgment_021", disloBurningDeath, "Set to false to disable this");
      disloBurningDeathPrice = cfg.getInt("Dislo 21 Point Cost", "parasite_dislodgment_021", disloBurningDeathPrice, 0, 2000000000, "Base Evolution Point Cost.");
      disloBurningDeathDuration = cfg.getInt("Dislo 21 Duration", "parasite_dislodgment_021", disloBurningDeathDuration, 0, 2000000000, "Base duration in seconds.");
      disloBurningDeathCooldown = cfg.getInt("Dislo 21 Point Cooldown", "parasite_dislodgment_021", disloBurningDeathCooldown, 0, 2000000000, "Cooldown in seconds.");
      disloBurningDeathS = cfg.getString("Dislo 21 Start", "parasite_dislodgment_021", disloBurningDeathS, "Starting message ");
      disloBurningDeathE = cfg.getString("Dislo 21 End", "parasite_dislodgment_021", disloBurningDeathE, "Ending message");
   }

   private static void initdislo022Config(Configuration cfg) {
      disloSameVersionDyeing = cfg.getBoolean("Dislo 22 Enabled", "parasite_dislodgment_022", disloSameVersionDyeing, "Set to false to disable this");
      disloSameVersionDyeingPrice = cfg.getInt("Dislo 22 Point Cost", "parasite_dislodgment_022", disloSameVersionDyeingPrice, 0, 2000000000, "Base Evolution Point Cost.");
      disloSameVersionDyeingValue = cfg.getInt("Dislo 22 Value", "parasite_dislodgment_022", disloSameVersionDyeingValue, 0, 2000000000, "Base Value.");
      disloSameVersionDyeingDuration = cfg.getInt("Dislo 22 Duration", "parasite_dislodgment_022", disloSameVersionDyeingDuration, 0, 2000000000, "Base duration in seconds.");
      disloSameVersionDyeingCooldown = cfg.getInt("Dislo 22 Point Cooldown", "parasite_dislodgment_022", disloSameVersionDyeingCooldown, 0, 2000000000, "Cooldown in seconds.");
      disloSameVersionDyeingS = cfg.getString("Dislo 22 Start", "parasite_dislodgment_022", disloSameVersionDyeingS, "Starting message ");
      disloSameVersionDyeingE = cfg.getString("Dislo 22 End", "parasite_dislodgment_022", disloSameVersionDyeingE, "Ending message");
   }

   private static void initdislo023Config(Configuration cfg) {
      disloColonyNoLimit = cfg.getBoolean("Dislo 23 Enabled", "parasite_dislodgment_023", disloColonyNoLimit, "Set to false to disable this");
      disloColonyNoLimitPrice = cfg.getInt("Dislo 23 Point Cost", "parasite_dislodgment_023", disloColonyNoLimitPrice, 0, 2000000000, "Base Evolution Point Cost.");
      disloColonyNoLimitValue = cfg.getInt("Dislo 23 Value", "parasite_dislodgment_023", disloColonyNoLimitValue, 0, 2000000000, "Base Value.");
      disloColonyNoLimitDuration = cfg.getInt("Dislo 23 Duration", "parasite_dislodgment_023", disloColonyNoLimitDuration, 0, 2000000000, "Base duration in seconds.");
      disloColonyNoLimitCooldown = cfg.getInt("Dislo 23 Point Cooldown", "parasite_dislodgment_023", disloColonyNoLimitCooldown, 0, 2000000000, "Cooldown in seconds.");
      disloColonyNoLimitS = cfg.getString("Dislo 23 Start", "parasite_dislodgment_023", disloColonyNoLimitS, "Starting message ");
      disloColonyNoLimitE = cfg.getString("Dislo 23 End", "parasite_dislodgment_023", disloColonyNoLimitE, "Ending message");
   }

   private static void initdislo024Config(Configuration cfg) {
      disloNexusGrowth = cfg.getBoolean("Dislo 24 Enabled", "parasite_dislodgment_024", disloNexusGrowth, "Set to false to disable this");
      disloNexusGrowthPrice = cfg.getInt("Dislo 24 Point Cost", "parasite_dislodgment_024", disloNexusGrowthPrice, 0, 2000000000, "Base Evolution Point Cost.");
      disloNexusGrowthValue = cfg.getInt("Dislo 24 Value", "parasite_dislodgment_024", disloNexusGrowthValue, 0, 2000000000, "Base Value.");
      disloNexusGrowthDuration = cfg.getInt("Dislo 24 Duration", "parasite_dislodgment_024", disloNexusGrowthDuration, 0, 2000000000, "Base duration in seconds.");
      disloNexusGrowthCooldown = cfg.getInt("Dislo 24 Point Cooldown", "parasite_dislodgment_024", disloNexusGrowthCooldown, 0, 2000000000, "Cooldown in seconds.");
      disloNexusGrowthS = cfg.getString("Dislo 24 Start", "parasite_dislodgment_024", disloNexusGrowthS, "Starting message ");
      disloNexusGrowthE = cfg.getString("Dislo 24 End", "parasite_dislodgment_024", disloNexusGrowthE, "Ending message");
   }

   private static void initdislo025Config(Configuration cfg) {
      disloParasiteBlock = cfg.getBoolean("Dislo 25 Enabled", "parasite_dislodgment_025", disloParasiteBlock, "Set to false to disable this");
      disloParasiteBlockPrice = cfg.getInt("Dislo 25 Point Cost", "parasite_dislodgment_025", disloParasiteBlockPrice, 0, 2000000000, "Base Evolution Point Cost.");
      disloParasiteBlockValue = cfg.getInt("Dislo 25 Value", "parasite_dislodgment_025", disloParasiteBlockValue, 0, 2000000000, "Base Value, will spawn Feral version.");
      disloParasiteBlockValue1 = cfg.getInt("Dislo 25 Value Primitive", "parasite_dislodgment_025", disloParasiteBlockValue1, 0, 2000000000, "Minimum value for Primitive version.");
      disloParasiteBlockValue2 = cfg.getInt("Dislo 25 Value Adapted", "parasite_dislodgment_025", disloParasiteBlockValue2, 0, 2000000000, "Minimum value for Adapted version.");
      disloParasiteBlockValue3 = cfg.getInt("Dislo 25 Value Pure", "parasite_dislodgment_025", disloParasiteBlockValue3, 0, 2000000000, "Minimum value for Pure version.");
      disloParasiteBlockDuration = cfg.getInt("Dislo 25 Duration", "parasite_dislodgment_025", disloParasiteBlockDuration, 0, 2000000000, "Base duration in seconds.");
      disloParasiteBlockCooldown = cfg.getInt("Dislo 25 Point Cooldown", "parasite_dislodgment_025", disloParasiteBlockCooldown, 0, 2000000000, "Cooldown in seconds.");
      disloParasiteBlockS = cfg.getString("Dislo 25 Start", "parasite_dislodgment_025", disloParasiteBlockS, "Starting message ");
      disloParasiteBlockE = cfg.getString("Dislo 25 End", "parasite_dislodgment_025", disloParasiteBlockE, "Ending message");
      disloParasiteBlockChance = (double)cfg.getFloat("Dislo 25 Chance", "parasite_dislodgment_025", (float)disloParasiteBlockChance, 0.0F, 1.0F, "Chance 1=100% to spawn a Parasite.");
   }

   private static void initgenerationConfig(Configuration cfg) {
      String exa = " Where: \n \"1\" is the dimension, \n \"2\" is the generation";
      String geneDescription = " \n If Parasite Generations is true, parasites will start in a very weak state \n Overtime they will gain back their strenght   \n The following features are removed from them (if available)\n -Special Moves\n -Sprinting\n -Xray Vision\n -Adaptation\n -Minimum Damage\n -Damage Cap\n -Water Leap\n -Block Searching\n -Residue Placing\n -Orb Spawning\n \n Generations will increase with time and will be limited by the phases,\n each generation have penalties, making it take longer to go up unless it corresponds to the current phase. ";
      cfg.addCustomCategoryComment("parasite_generation", "Parasite Generations" + geneDescription);
      generationUse = cfg.getBoolean("Generation Enabled", "parasite_generation", generationUse, "True if you want to use Generations.");
      generationDefa = (byte)cfg.getInt("Generation Value", "parasite_generation", generationDefa, 0, 5, "Generation default Value when starting a world.");
      generationTime1 = cfg.getInt("Generation 1 Time Needed", "parasite_generation", generationTime1, 0, 2147483640, "Needed time in ticks for Generation 1.");
      generationTime2 = cfg.getInt("Generation 2 Time Needed", "parasite_generation", generationTime2, 0, 2147483640, "Needed time in ticks for Generation 2.");
      generationTime3 = cfg.getInt("Generation 3 Time Needed", "parasite_generation", generationTime3, 0, 2147483640, "Needed time in ticks for Generation 3.");
      generationTime4 = cfg.getInt("Generation 4 Time Needed", "parasite_generation", generationTime4, 0, 2147483640, "Needed time in ticks for Generation 4.");
      generationTime5 = cfg.getInt("Generation 5 Time Needed", "parasite_generation", generationTime5, 0, 2147483640, "Needed time in ticks for Generation 5.");
      getByteVal(cfg, "parasite_generation", "Generation 1 Phases", generationPhases1, "If evolution is enabled, list of phases where time needed for this Generation will not have a penalty");
      getByteVal(cfg, "parasite_generation", "Generation 2 Phases", generationPhases2, "If evolution is enabled, list of phases where time needed for this Generation will not have a penalty");
      getByteVal(cfg, "parasite_generation", "Generation 3 Phases", generationPhases3, "If evolution is enabled, list of phases where time needed for this Generation will not have a penalty");
      getByteVal(cfg, "parasite_generation", "Generation 4 Phases", generationPhases4, "If evolution is enabled, list of phases where time needed for this Generation will not have a penalty");
      getByteVal(cfg, "parasite_generation", "Generation 5 Phases", generationPhases5, "If evolution is enabled, list of phases where time needed for this Generation will not have a penalty");
      generationPhasePenalty = cfg.getFloat("Generation 0th ", "parasite_generation", generationPhasePenalty, 0.0F, 10.0F, "If the Generation is out of Phase, time needed will be multiplied by this value.");
      generationDimStart = cfg.getStringList("Generation Dimension Starting List", "parasite_generation", generationDimStart, "List of dimensions that will start at a specific Generation. Ex. \"1;2\"" + exa);
   }

   private static void initgeneration00Config(Configuration cfg) {
      generationCOTH0 = cfg.getFloat("Generation 0 COTH Spawning Stats", "parasite_generation_00", generationCOTH0, 0.0F, 6.0F, "COTH health/damage spawn stat %.");
      generationSpecialM0 = cfg.getBoolean("Generation 0 Special Moves", "parasite_generation_00", generationSpecialM0, "True if parasites of this generation can do special moves.");
      generationSprinting0 = cfg.getBoolean("Generation 0 Sprinting", "parasite_generation_00", generationSprinting0, "True if parasites of this generation can sprint.");
      generationLookWalls0 = cfg.getBoolean("Generation 0 X Ray", "parasite_generation_00", generationLookWalls0, "True if parasites of this generation can see through walls (if available).");
      generationAdaptation0 = cfg.getBoolean("Generation 0 Adaptation", "parasite_generation_00", generationAdaptation0, "True if parasites of this generation can have Adaptation (if available).");
      generationDamageCap0 = cfg.getBoolean("Generation 0 Damage Cap", "parasite_generation_00", generationDamageCap0, "True if parasites of this generation can have Damage Cap.");
      generationMiniDamage0 = cfg.getBoolean("Generation 0 Minimum Damage", "parasite_generation_00", generationMiniDamage0, "True if parasites of this generation can inflict Minimum Damage.");
      generationWaterLeap0 = cfg.getBoolean("Generation 0 Water Leap", "parasite_generation_00", generationWaterLeap0, "True if parasites of this generation can leap while in water.");
      generationBlockSearch0 = cfg.getBoolean("Generation 0 Block Searching", "parasite_generation_00", generationBlockSearch0, "True if parasites of this generation can search for certain blocks (if available).");
      generationResidue0 = cfg.getBoolean("Generation 0 Residue", "parasite_generation_00", generationResidue0, "True if parasites of this generation can place Residue Blocks (if available).");
      generationOrbbox0 = cfg.getBoolean("Generation 0 Orb", "parasite_generation_00", generationOrbbox0, "True if parasites of this generation can use Orbs (if available).");
      generationPoisonHeal0 = cfg.getFloat("Generation 0 Poison", "parasite_generation_00", generationPoisonHeal0, 0.0F, 10.0F, "Heal multiplier if parasites are damaged with poison.");
      generationMobHealing0 = cfg.getFloat("Generation 0 Mob Healing", "parasite_generation_00", generationMobHealing0, 0.0F, 100.0F, "Heal multiplier when killing mobs.");
      generationAttackSpeed0 = cfg.getFloat("Generation 0 Attack Speed", "parasite_generation_00", generationAttackSpeed0, 0.0F, 1.0F, "Attack Speed multiplier.");
   }

   private static void initgeneration01Config(Configuration cfg) {
      generationCOTH1 = cfg.getFloat("Generation 1 COTH Spawning Stats", "parasite_generation_01", generationCOTH1, 0.0F, 6.0F, "COTH health/damage spawn stat %.");
      generationSpecialM1 = cfg.getBoolean("Generation 1 Special Moves", "parasite_generation_01", generationSpecialM1, "True if parasites of this generation can do special moves.");
      generationSprinting1 = cfg.getBoolean("Generation 1 Sprinting", "parasite_generation_01", generationSprinting1, "True if parasites of this generation can sprint.");
      generationLookWalls1 = cfg.getBoolean("Generation 1 X Ray", "parasite_generation_01", generationLookWalls1, "True if parasites of this generation can see through walls (if available).");
      generationAdaptation1 = cfg.getBoolean("Generation 1 Adaptation", "parasite_generation_01", generationAdaptation1, "True if parasites of this generation can have Adaptation (if available).");
      generationDamageCap1 = cfg.getBoolean("Generation 1 Damage Cap", "parasite_generation_01", generationDamageCap1, "True if parasites of this generation can have Damage Cap.");
      generationMiniDamage1 = cfg.getBoolean("Generation 1 Minimum Damage", "parasite_generation_01", generationMiniDamage1, "True if parasites of this generation can inflict Minimum Damage.");
      generationWaterLeap1 = cfg.getBoolean("Generation 1 Water Leap", "parasite_generation_01", generationWaterLeap1, "True if parasites of this generation can leap while in water.");
      generationBlockSearch1 = cfg.getBoolean("Generation 1 Block Searching", "parasite_generation_01", generationBlockSearch1, "True if parasites of this generation can search for certain blocks (if available).");
      generationResidue1 = cfg.getBoolean("Generation 1 Residue", "parasite_generation_01", generationResidue1, "True if parasites of this generation can place Residue Blocks (if available).");
      generationOrbbox1 = cfg.getBoolean("Generation 1 Orb", "parasite_generation_01", generationOrbbox1, "True if parasites of this generation can use Orbs (if available).");
      generationPoisonHeal1 = cfg.getFloat("Generation 1 Poison", "parasite_generation_01", generationPoisonHeal1, 0.0F, 10.0F, "Heal multiplier if parasites are damaged with poison.");
      generationMobHealing1 = cfg.getFloat("Generation 1 Mob Healing", "parasite_generation_01", generationMobHealing1, 0.0F, 100.0F, "Heal multiplier when killing mobs.");
      generationAttackSpeed1 = cfg.getFloat("Generation 1 Attack Speed", "parasite_generation_01", generationAttackSpeed1, 0.0F, 1.0F, "Attack Speed multiplier.");
   }

   private static void initgeneration02Config(Configuration cfg) {
      generationCOTH2 = cfg.getFloat("Generation 2 COTH Spawning Stats", "parasite_generation_02", generationCOTH2, 0.0F, 6.0F, "COTH health/damage spawn stat %.");
      generationSpecialM2 = cfg.getBoolean("Generation 2 Special Moves", "parasite_generation_02", generationSpecialM2, "True if parasites of this generation can do special moves.");
      generationSprinting2 = cfg.getBoolean("Generation 2 Sprinting", "parasite_generation_02", generationSprinting2, "True if parasites of this generation can sprint.");
      generationLookWalls2 = cfg.getBoolean("Generation 2 X Ray", "parasite_generation_02", generationLookWalls2, "True if parasites of this generation can see through walls (if available).");
      generationAdaptation2 = cfg.getBoolean("Generation 2 Adaptation", "parasite_generation_02", generationAdaptation2, "True if parasites of this generation can have Adaptation (if available).");
      generationDamageCap2 = cfg.getBoolean("Generation 2 Damage Cap", "parasite_generation_02", generationDamageCap2, "True if parasites of this generation can have Damage Cap.");
      generationMiniDamage2 = cfg.getBoolean("Generation 2 Minimum Damage", "parasite_generation_02", generationMiniDamage2, "True if parasites of this generation can inflict Minimum Damage.");
      generationWaterLeap2 = cfg.getBoolean("Generation 2 Water Leap", "parasite_generation_02", generationWaterLeap2, "True if parasites of this generation can leap while in water.");
      generationBlockSearch2 = cfg.getBoolean("Generation 2 Block Searching", "parasite_generation_02", generationBlockSearch2, "True if parasites of this generation can search for certain blocks (if available).");
      generationResidue2 = cfg.getBoolean("Generation 2 Residue", "parasite_generation_02", generationResidue2, "True if parasites of this generation can place Residue Blocks (if available).");
      generationOrbbox2 = cfg.getBoolean("Generation 2 Orb", "parasite_generation_02", generationOrbbox2, "True if parasites of this generation can use Orbs (if available).");
      generationPoisonHeal2 = cfg.getFloat("Generation 2 Poison", "parasite_generation_02", generationPoisonHeal2, 0.0F, 10.0F, "Heal multiplier if parasites are damaged with poison.");
      generationMobHealing2 = cfg.getFloat("Generation 2 Mob Healing", "parasite_generation_02", generationMobHealing2, 0.0F, 100.0F, "Heal multiplier when killing mobs.");
      generationAttackSpeed2 = cfg.getFloat("Generation 2 Attack Speed", "parasite_generation_02", generationAttackSpeed2, 0.0F, 1.0F, "Attack Speed multiplier.");
   }

   private static void initgeneration03Config(Configuration cfg) {
      generationCOTH3 = cfg.getFloat("Generation 3 COTH Spawning Stats", "parasite_generation_03", generationCOTH3, 0.0F, 6.0F, "COTH health/damage spawn stat %.");
      generationSpecialM3 = cfg.getBoolean("Generation 3 Special Moves", "parasite_generation_03", generationSpecialM3, "True if parasites of this generation can do special moves.");
      generationSprinting3 = cfg.getBoolean("Generation 3 Sprinting", "parasite_generation_03", generationSprinting3, "True if parasites of this generation can sprint.");
      generationLookWalls3 = cfg.getBoolean("Generation 3 X Ray", "parasite_generation_03", generationLookWalls3, "True if parasites of this generation can see through walls (if available).");
      generationAdaptation3 = cfg.getBoolean("Generation 3 Adaptation", "parasite_generation_03", generationAdaptation3, "True if parasites of this generation can have Adaptation (if available).");
      generationDamageCap3 = cfg.getBoolean("Generation 3 Damage Cap", "parasite_generation_03", generationDamageCap3, "True if parasites of this generation can have Damage Cap.");
      generationMiniDamage3 = cfg.getBoolean("Generation 3 Minimum Damage", "parasite_generation_03", generationMiniDamage3, "True if parasites of this generation can inflict Minimum Damage.");
      generationWaterLeap3 = cfg.getBoolean("Generation 3 Water Leap", "parasite_generation_03", generationWaterLeap3, "True if parasites of this generation can leap while in water.");
      generationBlockSearch3 = cfg.getBoolean("Generation 3 Block Searching", "parasite_generation_03", generationBlockSearch3, "True if parasites of this generation can search for certain blocks (if available).");
      generationResidue3 = cfg.getBoolean("Generation 3 Residue", "parasite_generation_03", generationResidue3, "True if parasites of this generation can place Residue Blocks (if available).");
      generationOrbbox3 = cfg.getBoolean("Generation 3 Orb", "parasite_generation_03", generationOrbbox3, "True if parasites of this generation can use Orbs (if available).");
      generationPoisonHeal3 = cfg.getFloat("Generation 3 Poison", "parasite_generation_03", generationPoisonHeal3, 0.0F, 10.0F, "Heal multiplier if parasites are damaged with poison.");
      generationMobHealing3 = cfg.getFloat("Generation 3 Mob Healing", "parasite_generation_03", generationMobHealing3, 0.0F, 100.0F, "Heal multiplier when killing mobs.");
      generationAttackSpeed3 = cfg.getFloat("Generation 3 Attack Speed", "parasite_generation_03", generationAttackSpeed3, 0.0F, 1.0F, "Attack Speed multiplier.");
   }

   private static void initgeneration04Config(Configuration cfg) {
      generationCOTH4 = cfg.getFloat("Generation 4 COTH Spawning Stats", "parasite_generation_04", generationCOTH4, 0.0F, 6.0F, "COTH health/damage spawn stat %.");
      generationSpecialM4 = cfg.getBoolean("Generation 4 Special Moves", "parasite_generation_04", generationSpecialM4, "True if parasites of this generation can do special moves.");
      generationSprinting4 = cfg.getBoolean("Generation 4 Sprinting", "parasite_generation_04", generationSprinting4, "True if parasites of this generation can sprint.");
      generationLookWalls4 = cfg.getBoolean("Generation 4 X Ray", "parasite_generation_04", generationLookWalls4, "True if parasites of this generation can see through walls (if available).");
      generationAdaptation4 = cfg.getBoolean("Generation 4 Adaptation", "parasite_generation_04", generationAdaptation4, "True if parasites of this generation can have Adaptation (if available).");
      generationDamageCap4 = cfg.getBoolean("Generation 4 Damage Cap", "parasite_generation_04", generationDamageCap4, "True if parasites of this generation can have Damage Cap.");
      generationMiniDamage4 = cfg.getBoolean("Generation 4 Minimum Damage", "parasite_generation_04", generationMiniDamage4, "True if parasites of this generation can inflict Minimum Damage.");
      generationWaterLeap4 = cfg.getBoolean("Generation 4 Water Leap", "parasite_generation_04", generationWaterLeap4, "True if parasites of this generation can leap while in water.");
      generationBlockSearch4 = cfg.getBoolean("Generation 4 Block Searching", "parasite_generation_04", generationBlockSearch4, "True if parasites of this generation can search for certain blocks (if available).");
      generationResidue4 = cfg.getBoolean("Generation 4 Residue", "parasite_generation_04", generationResidue4, "True if parasites of this generation can place Residue Blocks (if available).");
      generationOrbbox4 = cfg.getBoolean("Generation 4 Orb", "parasite_generation_04", generationOrbbox4, "True if parasites of this generation can use Orbs (if available).");
      generationPoisonHeal4 = cfg.getFloat("Generation 4 Poison", "parasite_generation_04", generationPoisonHeal4, 0.0F, 10.0F, "Heal multiplier if parasites are damaged with poison.");
      generationMobHealing4 = cfg.getFloat("Generation 4 Mob Healing", "parasite_generation_04", generationMobHealing4, 0.0F, 100.0F, "Heal multiplier when killing mobs.");
      generationAttackSpeed4 = cfg.getFloat("Generation 4 Attack Speed", "parasite_generation_04", generationAttackSpeed4, 0.0F, 1.0F, "Attack Speed multiplier.");
   }

   private static void initgeneration05Config(Configuration cfg) {
      generationCOTH5 = cfg.getFloat("Generation 5 COTH Spawning Stats", "parasite_generation_05", generationCOTH5, 0.0F, 6.0F, "COTH health/damage spawn stat %.");
      generationSpecialM5 = cfg.getBoolean("Generation 5 Special Moves", "parasite_generation_05", generationSpecialM5, "True if parasites of this generation can do special moves.");
      generationSprinting5 = cfg.getBoolean("Generation 5 Sprinting", "parasite_generation_05", generationSprinting5, "True if parasites of this generation can sprint.");
      generationLookWalls5 = cfg.getBoolean("Generation 5 X Ray", "parasite_generation_05", generationLookWalls5, "True if parasites of this generation can see through walls (if available).");
      generationAdaptation5 = cfg.getBoolean("Generation 5 Adaptation", "parasite_generation_05", generationAdaptation5, "True if parasites of this generation can have Adaptation (if available).");
      generationDamageCap5 = cfg.getBoolean("Generation 5 Damage Cap", "parasite_generation_05", generationDamageCap5, "True if parasites of this generation can have Damage Cap.");
      generationMiniDamage5 = cfg.getBoolean("Generation 5 Minimum Damage", "parasite_generation_05", generationMiniDamage5, "True if parasites of this generation can inflict Minimum Damage.");
      generationWaterLeap5 = cfg.getBoolean("Generation 5 Water Leap", "parasite_generation_05", generationWaterLeap5, "True if parasites of this generation can leap while in water.");
      generationBlockSearch5 = cfg.getBoolean("Generation 5 Block Searching", "parasite_generation_05", generationBlockSearch5, "True if parasites of this generation can search for certain blocks (if available).");
      generationResidue5 = cfg.getBoolean("Generation 5 Residue", "parasite_generation_05", generationResidue5, "True if parasites of this generation can place Residue Blocks (if available).");
      generationOrbbox5 = cfg.getBoolean("Generation 5 Orb", "parasite_generation_05", generationOrbbox5, "True if parasites of this generation can use Orbs (if available).");
      generationPoisonHeal5 = cfg.getFloat("Generation 5 Poison", "parasite_generation_05", generationPoisonHeal5, 0.0F, 10.0F, "Heal multiplier if parasites are damaged with poison.");
      generationMobHealing5 = cfg.getFloat("Generation 5 Mob Healing", "parasite_generation_05", generationMobHealing5, 0.0F, 100.0F, "Heal multiplier when killing mobs.");
      generationAttackSpeed5 = cfg.getFloat("Generation 5 Attack Speed", "parasite_generation_05", generationAttackSpeed5, 0.0F, 1.0F, "Attack Speed multiplier.");
   }

   public static void initConfig(FMLPreInitializationEvent e) {
      File directory = e.getModConfigurationDirectory();
      CommonProxy.configSystems = new Configuration(new File(directory.getPath(), "srparasites/SRParasitesSystems.cfg"));
      readConfig();
   }

   public static boolean readConfig() {
      Configuration cfgS = CommonProxy.configSystems;

      try {
         cfgS.load();
         initstatuseffectsConfig(cfgS);
         initGeneralSistemsConfig(cfgS);
         initmergeConfig(cfgS);
         initevolutionConfig(cfgS);
         initevolutionM1Config(cfgS);
         initevolution0Config(cfgS);
         initevolution1Config(cfgS);
         initevolution2Config(cfgS);
         initevolution3Config(cfgS);
         initevolution4Config(cfgS);
         initevolution5Config(cfgS);
         initevolution6Config(cfgS);
         initevolution7Config(cfgS);
         initevolution8Config(cfgS);
         initevolution9Config(cfgS);
         initevolution10Config(cfgS);
         initreinforcementSystemConfig(cfgS);
         inithivemindConfig(cfgS);
         inithivemindscentlvl0Config(cfgS);
         inithivemindscentlvl1Config(cfgS);
         inithivemindscentlvl2Config(cfgS);
         inithivemindscentlvl3Config(cfgS);
         inithivemindscentlvl4Config(cfgS);
         inithivemindscentlvl5Config(cfgS);
         inithivemindscentlvl6Config(cfgS);
         inithivemindscentlvl7Config(cfgS);
         inithivemindscentlvl8Config(cfgS);
         inittotaldevelopmentConfig(cfgS);
         inittotaldevelopmentOneConfig(cfgS);
         inittotaldevelopmentTwoConfig(cfgS);
         inittotaldevelopmentThreeConfig(cfgS);
         inittotaldevelopmentFourConfig(cfgS);
         initdisloMainConfig(cfgS);
         initdislo000Config(cfgS);
         initdislo000Config(cfgS);
         initdislo001Config(cfgS);
         initdislo002Config(cfgS);
         initdislo003Config(cfgS);
         initdislo004Config(cfgS);
         initdislo005Config(cfgS);
         initdislo006Config(cfgS);
         initdislo007Config(cfgS);
         initdislo008Config(cfgS);
         initdislo009Config(cfgS);
         initdislo010Config(cfgS);
         initdislo011Config(cfgS);
         initdislo012Config(cfgS);
         initdislo013Config(cfgS);
         initdislo014Config(cfgS);
         initdislo015Config(cfgS);
         initdislo016Config(cfgS);
         initdislo017Config(cfgS);
         initdislo018Config(cfgS);
         initdislo019Config(cfgS);
         initdislo021Config(cfgS);
         initdislo021Config(cfgS);
         initdislo022Config(cfgS);
         initdislo023Config(cfgS);
         initdislo024Config(cfgS);
         initdislo025Config(cfgS);
         initgenerationConfig(cfgS);
         initgeneration00Config(cfgS);
         initgeneration01Config(cfgS);
         initgeneration02Config(cfgS);
         initgeneration03Config(cfgS);
         initgeneration04Config(cfgS);
         initgeneration05Config(cfgS);
         boolean var1 = true;
         return var1;
      } catch (Exception e) {
         SRPMain.logger.log(Level.ERROR, "Problem loading configuration file", e);
      } finally {
         if (cfgS.hasChanged()) {
            cfgS.save();
         }

      }

      return false;
   }

   private static void getByteVal(Configuration cfg, String category, String key, byte[] defaultValues, String comment) {
      int[] atm = new int[defaultValues.length];

      for(int i = 0; i < defaultValues.length; ++i) {
         atm[i] = defaultValues[i];
      }

      atm = cfg.get(category, key, atm, comment).getIntList();

      for(int i = 0; i < defaultValues.length; ++i) {
         defaultValues[i] = (byte)atm[i];
      }

   }
}
