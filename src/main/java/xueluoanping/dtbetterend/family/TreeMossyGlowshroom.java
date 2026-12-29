package xueluoanping.dtbetterend.family;

import com.ferreusveritas.dynamictrees.items.Seed;
import com.ferreusveritas.dynamictrees.systems.featuregen.FeatureGenFlareBottom;
import com.ferreusveritas.dynamictrees.systems.mushroomlogic.MushroomShape;
import net.minecraft.item.ItemStack;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary.Type;
import xueluoanping.dtbetterend.DTBetterEnd;
import xueluoanping.dtbetterend.ModGrowthLogic;
import xueluoanping.dtbetterend.ModSoils;
import xueluoanping.dtbetterend.featuregen.BaseTrunkClearanceGenFeature;
import xueluoanping.dtbetterend.featuregen.BetterEndDecorationsGenFeature;
import xueluoanping.dtbetterend.featuregen.FeatureGenBetterEndDynamicCap;
import xueluoanping.dtbetterend.featuregen.TreeSafeMoundGenFeature;
import xueluoanping.dtbetterend.mushroom.BetterEndMushroomShapes;
import xueluoanping.dtbetterend.mushroom.BetterEndMushroomSpecies;

public class TreeMossyGlowshroom extends BetterEndMushroomFamily {

	// 圆顶形：越靠近边缘垂得越深
	public static final MushroomShape CAP_SHAPE = BetterEndMushroomShapes.mossyGlowshroomShape();

	public TreeMossyGlowshroom() {
		super("mossy_glowshroom", "betterendforge:mossy_glowshroom_log", "betterendforge:mossy_glowshroom_cap", "betterendforge:mossy_glowshroom_cap");
	}

	@Override
	protected int maxSignalDepth() {
		return 40;
	}

	@Override
	public void createSpecies() {
		if (!isCapPropertiesReady()) {
			return;
		}
		setCommonSpecies(new SpeciesMossyGlowshroom(this));
	}

	public static class SpeciesMossyGlowshroom extends BetterEndMushroomSpecies {

		SpeciesMossyGlowshroom(BetterEndMushroomFamily family) {
			super(DTBetterEnd.rl("mossy_glowshroom"), family, CAP_SHAPE);

			setBasicGrowingParameters(0.0f, 25.0f, 1, 0, 0.75f);
			setGrowthLogicKit(ModGrowthLogic.MOSSY_GLOWSHROOM);
			setSoilLongevity(12);

			envFactor(Type.MUSHROOM, 1.15f);
			envFactor(Type.END, 1.05f);

			clearAcceptableSoils();
			addAcceptableSoils(ModSoils.END_MOSS, ModSoils.FOGGY_SOIL);

			addGenFeature(new BaseTrunkClearanceGenFeature());
			addGenFeature(new FeatureGenFlareBottom());
			addGenFeature(new FeatureGenBetterEndDynamicCap());
			addGenFeature(new BetterEndDecorationsGenFeature(true,
				"dtbetterend:mossy_glowshroom_cap", "dtbetterend:mossy_glowshroom_cap_center",
				"betterendforge:mossy_glowshroom_hymenophore", "betterendforge:mossy_glowshroom_hymenophore",
				"betterendforge:mossy_glowshroom_fur", 24, 32));
			addGenFeature(new TreeSafeMoundGenFeature(5));

			setSeedStack(new ItemStack(new Seed(DTBetterEnd.MODID + ":mossy_glowshroom_seed")));
		}

		@Override
		public int maxBranchRadius() {
			return 24;
		}

		@Override
		public boolean isBiomePerfect(Biome biome) {
			return BetterEndTreeFamily.isBiome(biome, "betterendforge:foggy_mushroomland");
		}

	}

}
