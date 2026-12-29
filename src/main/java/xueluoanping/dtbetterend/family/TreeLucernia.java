package xueluoanping.dtbetterend.family;

import com.ferreusveritas.dynamictrees.items.Seed;
import com.ferreusveritas.dynamictrees.systems.featuregen.FeatureGenRoots;
import com.ferreusveritas.dynamictrees.trees.Species;
import com.ferreusveritas.dynamictrees.trees.TreeFamily;
import net.minecraft.item.ItemStack;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary.Type;
import xueluoanping.dtbetterend.DTBetterEnd;
import xueluoanping.dtbetterend.ModGrowthLogic;
import xueluoanping.dtbetterend.ModSoils;
import xueluoanping.dtbetterend.featuregen.BaseTrunkClearanceGenFeature;
import xueluoanping.dtbetterend.featuregen.FeatureGenFlowerVines;
import xueluoanping.dtbetterend.featuregen.TreeSafeMoundGenFeature;

public class TreeLucernia extends BetterEndTreeFamily {

	public TreeLucernia() {
		super("lucernia");
	}

	@Override
	public void createSpecies() {
		setCommonSpecies(new SpeciesLucernia(this));
	}

	public static class SpeciesLucernia extends Species {

		SpeciesLucernia(TreeFamily treeFamily) {
			super(DTBetterEnd.rl("lucernia"), treeFamily);

			setBasicGrowingParameters(0.8f, 32.0f, 2, 5, 1.5f);
			setGrowthLogicKit(ModGrowthLogic.LUCERNIA);
			setSoilLongevity(20);
			setRequiresTileEntity(false);

			envFactor(Type.END, 1.05f);

			clearAcceptableSoils();
			addAcceptableSoils(ModSoils.RUTISCUS);

			addGenFeature(new BaseTrunkClearanceGenFeature());
			addGenFeature(new FeatureGenRoots(13));
			addGenFeature(new TreeSafeMoundGenFeature(5));
			addGenFeature(new FeatureGenFlowerVines("betterendforge:filalux", "betterendforge:filalux", 4, 6));

			setSeedStack(new ItemStack(new Seed(DTBetterEnd.MODID + ":lucernia_seed")));
			setupStandardSeedDropping();
		}

		@Override
		public boolean isThick() {
			return true;
		}

		@Override
		public int maxBranchRadius() {
			return 16;
		}

		@Override
		public boolean isBiomePerfect(Biome biome) {
			return isBiome(biome, "betterendforge:lantern_woods");
		}

	}

}
