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
import xueluoanping.dtbetterend.featuregen.FeatureGenBetterEndDynamicCap;
import xueluoanping.dtbetterend.featuregen.TreeSafeMoundGenFeature;
import xueluoanping.dtbetterend.mushroom.BetterEndMushroomShapes;
import xueluoanping.dtbetterend.mushroom.BetterEndMushroomSpecies;

public class TreeJellyshroom extends BetterEndMushroomFamily {

	// 钟形：中心平缓、边缘下垂更多
	public static final MushroomShape CAP_SHAPE = BetterEndMushroomShapes.jellyshroomShape();

	public TreeJellyshroom() {
		super("jellyshroom", "betterendforge:jellyshroom_log", "betterendforge:jellyshroom_cap_purple", "betterendforge:small_jellyshroom");
	}

	@Override
	protected int maxSignalDepth() {
		return 16;
	}

	@Override
	public void createSpecies() {
		if (!isCapPropertiesReady()) {
			return;
		}
		setCommonSpecies(new SpeciesJellyshroom(this));
	}

	public static class SpeciesJellyshroom extends BetterEndMushroomSpecies {

		SpeciesJellyshroom(BetterEndMushroomFamily family) {
			super(DTBetterEnd.rl("jellyshroom"), family, CAP_SHAPE);

			setBasicGrowingParameters(0.0f, 7.0f, 1, 0, 1.0f);
			setGrowthLogicKit(ModGrowthLogic.JELLYSHROOM);
			setSoilLongevity(5);

			envFactor(Type.MUSHROOM, 1.15f);
			envFactor(Type.END, 1.05f);

			clearAcceptableSoils();
			addAcceptableSoils(ModSoils.JUNGLE_MOSS);

			addGenFeature(new BaseTrunkClearanceGenFeature());
			addGenFeature(new FeatureGenFlareBottom());
			addGenFeature(new FeatureGenBetterEndDynamicCap());
			addGenFeature(new TreeSafeMoundGenFeature(5));

			setSeedStack(new ItemStack(new Seed(DTBetterEnd.MODID + ":jellyshroom_seed")));
		}

		@Override
		public int maxBranchRadius() {
			return 12;
		}

		@Override
		public boolean isBiomePerfect(Biome biome) {
			return BetterEndTreeFamily.isBiome(biome, "betterendforge:foggy_mushroomland");
		}

	}

}
