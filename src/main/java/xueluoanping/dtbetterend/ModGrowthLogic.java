package xueluoanping.dtbetterend;

import com.ferreusveritas.dynamictrees.api.TreeRegistry;
import com.ferreusveritas.dynamictrees.growthlogic.DarkOakLogic;
import com.ferreusveritas.dynamictrees.growthlogic.IGrowthLogicKit;
import xueluoanping.dtbetterend.growthlogic.DragonHelixTreeLogic;
import xueluoanping.dtbetterend.growthlogic.DragonTreeLogic;
import xueluoanping.dtbetterend.growthlogic.HelixTreeLogic;
import xueluoanping.dtbetterend.growthlogic.LacugroveTreeLogic;
import xueluoanping.dtbetterend.growthlogic.LucerniaTreeLogic;
import xueluoanping.dtbetterend.growthlogic.MushroomStemLogic;
import xueluoanping.dtbetterend.growthlogic.NeonCactusLogic;
import xueluoanping.dtbetterend.growthlogic.PythadendronTreeLogic;
import xueluoanping.dtbetterend.growthlogic.UmbrellaTreeLogic;

public class ModGrowthLogic {

	public static final IGrowthLogicKit DRAGON_TREE = new DragonTreeLogic();
	public static final IGrowthLogicKit DRAGON_HELIX_TREE = new DragonHelixTreeLogic();
	public static final IGrowthLogicKit LACUGROVE = new LacugroveTreeLogic();
	public static final IGrowthLogicKit LUCERNIA = new LucerniaTreeLogic();
	public static final IGrowthLogicKit PYTHADENDRON = new PythadendronTreeLogic();
	public static final IGrowthLogicKit TENANEA = new DarkOakLogic();
	public static final IGrowthLogicKit HELIX_TREE = new HelixTreeLogic();
	public static final IGrowthLogicKit UMBRELLA_TREE = new UmbrellaTreeLogic(25);
	public static final IGrowthLogicKit AMARANITA = new MushroomStemLogic(18, 2);
	public static final IGrowthLogicKit JELLYSHROOM = new MushroomStemLogic(12, 3);
	public static final IGrowthLogicKit MOSSY_GLOWSHROOM = new MushroomStemLogic(15, 2);
	public static final IGrowthLogicKit NEON_CACTUS = new NeonCactusLogic();

	public static void register() {
		TreeRegistry.registerGrowthLogicKit(DTBetterEnd.rl("dragon_tree"), DRAGON_TREE);
		TreeRegistry.registerGrowthLogicKit(DTBetterEnd.rl("dragon_helix_tree"), DRAGON_HELIX_TREE);
		TreeRegistry.registerGrowthLogicKit(DTBetterEnd.rl("lacugrove"), LACUGROVE);
		TreeRegistry.registerGrowthLogicKit(DTBetterEnd.rl("lucernia"), LUCERNIA);
		TreeRegistry.registerGrowthLogicKit(DTBetterEnd.rl("pythadendron"), PYTHADENDRON);
		TreeRegistry.registerGrowthLogicKit(DTBetterEnd.rl("helix_tree"), HELIX_TREE);
		TreeRegistry.registerGrowthLogicKit(DTBetterEnd.rl("umbrella_tree"), UMBRELLA_TREE);
		TreeRegistry.registerGrowthLogicKit(DTBetterEnd.rl("amaranita"), AMARANITA);
		TreeRegistry.registerGrowthLogicKit(DTBetterEnd.rl("jellyshroom"), JELLYSHROOM);
		TreeRegistry.registerGrowthLogicKit(DTBetterEnd.rl("mossy_glowshroom"), MOSSY_GLOWSHROOM);
		TreeRegistry.registerGrowthLogicKit(DTBetterEnd.rl("neon_cactus"), NEON_CACTUS);
	}

}
