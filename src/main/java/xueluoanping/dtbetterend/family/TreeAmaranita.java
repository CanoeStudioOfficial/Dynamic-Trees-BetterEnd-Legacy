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

public class TreeAmaranita extends BetterEndMushroomFamily {

	// 宽而平的菌盖，幼年时更接近圆顶
	public static final MushroomShape CAP_SHAPE = BetterEndMushroomShapes.amaranitaShape();

	public TreeAmaranita() {
		super("amaranita", "betterendforge:amaranita_stem", "betterendforge:amaranita_cap", "betterendforge:small_amaranita_mushroom");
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
		setCommonSpecies(new SpeciesAmaranita(this));
	}

	public static class SpeciesAmaranita extends BetterEndMushroomSpecies {

		SpeciesAmaranita(BetterEndMushroomFamily family) {
			super(DTBetterEnd.rl("amaranita"), family, CAP_SHAPE);

			setBasicGrowingParameters(0.0f, 9.0f, 1, 0, 0.9f);
			setGrowthLogicKit(ModGrowthLogic.AMARANITA);
			setSoilLongevity(6);

			envFactor(Type.MUSHROOM, 1.15f);
			envFactor(Type.END, 1.05f);

			clearAcceptableSoils();
			addAcceptableSoils(ModSoils.SANGNUM);

			addGenFeature(new BaseTrunkClearanceGenFeature());
			addGenFeature(new FeatureGenFlareBottom());
			addGenFeature(new FeatureGenBetterEndDynamicCap());
			addGenFeature(new BetterEndDecorationsGenFeature(false,
				"dtbetterend:amaranita_cap", "dtbetterend:amaranita_cap_center",
				"betterendforge:amaranita_hymenophore", "betterendforge:amaranita_lantern",
				"betterendforge:amaranita_fur", 16, 28));
			addGenFeature(new TreeSafeMoundGenFeature(5));

			setSeedStack(new ItemStack(new Seed(DTBetterEnd.MODID + ":amaranita_seed")));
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
