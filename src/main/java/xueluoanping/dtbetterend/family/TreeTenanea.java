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

public class TreeTenanea extends BetterEndTreeFamily {

	public TreeTenanea() {
		super("tenanea");
	}

	@Override
	public void createSpecies() {
		setCommonSpecies(new SpeciesTenanea(this));
	}

	public static class SpeciesTenanea extends Species {

		SpeciesTenanea(TreeFamily treeFamily) {
			super(DTBetterEnd.rl("tenanea"), treeFamily);

			setBasicGrowingParameters(0.3f, 18.0f, 4, 6, 0.8f);
			setGrowthLogicKit(ModGrowthLogic.TENANEA);
			setSoilLongevity(14);
			setRequiresTileEntity(false);

			envFactor(Type.END, 1.05f);

			clearAcceptableSoils();
			addAcceptableSoils(ModSoils.PINK_MOSS);

			addGenFeature(new BaseTrunkClearanceGenFeature());
			addGenFeature(new FeatureGenRoots(13));
			addGenFeature(new TreeSafeMoundGenFeature(5));
			addGenFeature(new FeatureGenFlowerVines("betterendforge:tenanea_flowers", "betterendforge:tenanea_flowers", 4, 6));

			setSeedStack(new ItemStack(new Seed(DTBetterEnd.MODID + ":tenanea_seed")));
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
			return isBiome(biome, "betterendforge:blossoming_spires");
		}

	}

}
