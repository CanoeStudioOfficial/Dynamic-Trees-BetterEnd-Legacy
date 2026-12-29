package xueluoanping.dtbetterend.family;

import com.ferreusveritas.dynamictrees.items.Seed;
import com.ferreusveritas.dynamictrees.systems.featuregen.FeatureGenRoots;
import com.ferreusveritas.dynamictrees.trees.Species;
import com.ferreusveritas.dynamictrees.trees.TreeFamily;
import net.minecraft.item.ItemStack;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary.Type;
import net.minecraftforge.registries.IForgeRegistry;
import xueluoanping.dtbetterend.DTBetterEnd;
import xueluoanping.dtbetterend.ModGrowthLogic;
import xueluoanping.dtbetterend.ModLeavesProperties;
import xueluoanping.dtbetterend.ModSoils;
import xueluoanping.dtbetterend.featuregen.BaseTrunkClearanceGenFeature;
import xueluoanping.dtbetterend.featuregen.TreeSafeMoundGenFeature;

public class TreeDragonTree extends BetterEndTreeFamily {

	private Species dragonHelixTree;

	public TreeDragonTree() {
		super("dragon_tree");
	}

	@Override
	public void createSpecies() {
		setCommonSpecies(new SpeciesDragonTree(this));
		dragonHelixTree = new SpeciesDragonHelixTree(this);
	}

	@Override
	public void registerSpecies(IForgeRegistry<Species> speciesRegistry) {
		super.registerSpecies(speciesRegistry);
		if (dragonHelixTree != null) {
			speciesRegistry.register(dragonHelixTree);
		}
	}

	@Override
	public java.util.List<net.minecraft.item.Item> getRegisterableItems(java.util.List<net.minecraft.item.Item> itemList) {
		super.getRegisterableItems(itemList);
		if (dragonHelixTree != null) {
			dragonHelixTree.getSeed().ifValid(itemList::add);
		}
		return itemList;
	}

	public static class SpeciesDragonTree extends Species {

		SpeciesDragonTree(TreeFamily treeFamily) {
			super(DTBetterEnd.rl("dragon_tree"), treeFamily);

			setBasicGrowingParameters(0.8f, 80.0f, 2, 5, 1.5f);
			setGrowthLogicKit(ModGrowthLogic.DRAGON_TREE);
			setSoilLongevity(20);
			setRequiresTileEntity(false);

			envFactor(Type.END, 1.05f);

			clearAcceptableSoils();
			addAcceptableSoils(ModSoils.SHADOW_GRASS);

			addGenFeature(new BaseTrunkClearanceGenFeature());
			addGenFeature(new FeatureGenRoots(13));
			addGenFeature(new TreeSafeMoundGenFeature(5));

			setSeedStack(new ItemStack(new Seed(DTBetterEnd.MODID + ":dragon_tree_seed")));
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
		public boolean isBiomePerfect(Biome biome) {
			return isBiome(biome, "betterendforge:shadow_forest");
		}

	}

	public static class SpeciesDragonHelixTree extends Species {

		SpeciesDragonHelixTree(TreeFamily treeFamily) {
			super(DTBetterEnd.rl("dragon_helix_tree"), treeFamily, ModLeavesProperties.DRAGON_HELIX_TREE);
			ModLeavesProperties.DRAGON_HELIX_TREE.setTree(treeFamily);

			setBasicGrowingParameters(0.45f, 48.0f, 3, 4, 1.1f);
			setGrowthLogicKit(ModGrowthLogic.DRAGON_HELIX_TREE);
			setSoilLongevity(18);
			setRequiresTileEntity(false);

			envFactor(Type.END, 1.05f);

			clearAcceptableSoils();
			addAcceptableSoils(ModSoils.END_MOSS);

			addGenFeature(new BaseTrunkClearanceGenFeature());
			addGenFeature(new FeatureGenRoots(13));
			addGenFeature(new TreeSafeMoundGenFeature(5));

			setSeedStack(new ItemStack(new Seed(DTBetterEnd.MODID + ":dragon_helix_tree_seed")));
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
			return isBiome(biome, "betterendforge:waterfall_ponds");
		}

	}

}
