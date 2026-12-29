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
import xueluoanping.dtbetterend.featuregen.TreeSafeMoundGenFeature;
import xueluoanping.dtbetterend.featuregen.UmbrellaTreeCanopyGenFeature;
import xueluoanping.dtbetterend.featuregen.UmbrellaTreeClustersGenFeature;

public class TreeUmbrellaTree extends BetterEndTreeFamily {

	public TreeUmbrellaTree() {
		super("umbrella_tree");
	}

	@Override
	public void createSpecies() {
		setCommonSpecies(new SpeciesUmbrellaTree(this));
	}

	public static class SpeciesUmbrellaTree extends Species {

		SpeciesUmbrellaTree(TreeFamily treeFamily) {
			super(DTBetterEnd.rl("umbrella_tree"), treeFamily);

			setBasicGrowingParameters(0.3f, 400.0f, 4, 8, 0.85f);
			setGrowthLogicKit(ModGrowthLogic.UMBRELLA_TREE);
			setSoilLongevity(30);
			setRequiresTileEntity(false);

			envFactor(Type.END, 1.05f);

			clearAcceptableSoils();
			addAcceptableSoils(ModSoils.JUNGLE_MOSS);

			addGenFeature(new BaseTrunkClearanceGenFeature());
			addGenFeature(new FeatureGenRoots(8));
			addGenFeature(new TreeSafeMoundGenFeature(5));
			addGenFeature(new UmbrellaTreeCanopyGenFeature("betterendforge:umbrella_tree_membrane", 6, 10));
			addGenFeature(new UmbrellaTreeClustersGenFeature("betterendforge:umbrella_tree_membrane", "betterendforge:umbrella_tree_cluster", 72, 50));

			setSeedStack(new ItemStack(new Seed(DTBetterEnd.MODID + ":umbrella_tree_seed")));
			setupStandardSeedDropping();
		}

		@Override
		public boolean isThick() {
			return true;
		}

		@Override
		public int maxBranchRadius() {
			return 24;
		}

		@Override
		public int getWorldGenLeafMapHeight() {
			return 96;
		}

		@Override
		public boolean isBiomePerfect(Biome biome) {
			return isBiome(biome, "betterendforge:umbrella_jungle");
		}

	}

}
