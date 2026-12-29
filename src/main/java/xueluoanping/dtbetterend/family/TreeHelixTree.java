package xueluoanping.dtbetterend.family;

import com.ferreusveritas.dynamictrees.items.Seed;
import com.ferreusveritas.dynamictrees.systems.featuregen.FeatureGenRoots;
import com.ferreusveritas.dynamictrees.trees.Species;
import com.ferreusveritas.dynamictrees.trees.TreeFamily;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.BiomeDictionary.Type;
import xueluoanping.dtbetterend.DTBetterEnd;
import xueluoanping.dtbetterend.ModGrowthLogic;
import xueluoanping.dtbetterend.ModSoils;
import xueluoanping.dtbetterend.featuregen.BaseTrunkClearanceGenFeature;
import xueluoanping.dtbetterend.featuregen.TreeSafeMoundGenFeature;

public class TreeHelixTree extends BetterEndTreeFamily {

	public TreeHelixTree() {
		super("helix_tree");
	}

	@Override
	public void createSpecies() {
		setCommonSpecies(new SpeciesHelixTree(this));
	}

	public static class SpeciesHelixTree extends Species {

		SpeciesHelixTree(TreeFamily treeFamily) {
			super(DTBetterEnd.rl("helix_tree"), treeFamily);

			setBasicGrowingParameters(0.25f, 40.0f, 4, 5, 1.0f);
			setGrowthLogicKit(ModGrowthLogic.HELIX_TREE);
			setSoilLongevity(16);
			setRequiresTileEntity(false);

			envFactor(Type.END, 1.05f);

			clearAcceptableSoils();
			addAcceptableSoils(ModSoils.AMBER_MOSS);

			addGenFeature(new BaseTrunkClearanceGenFeature());
			addGenFeature(new FeatureGenRoots(13));
			addGenFeature(new TreeSafeMoundGenFeature(5));

			setSeedStack(new ItemStack(new Seed(DTBetterEnd.MODID + ":helix_tree_seed")));
			setupStandardSeedDropping();
		}

		@Override
		public boolean isThick() {
			return true;
		}

		@Override
		public int maxBranchRadius() {
			return 12;
		}

	}

}
