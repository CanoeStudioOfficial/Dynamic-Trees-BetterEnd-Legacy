package xueluoanping.dtbetterend.family;

import com.ferreusveritas.dynamictrees.items.Seed;
import com.ferreusveritas.dynamictrees.systems.featuregen.FeatureGenFlareBottom;
import com.ferreusveritas.dynamictrees.trees.Species;
import net.minecraft.item.ItemStack;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary.Type;
import xueluoanping.dtbetterend.DTBetterEnd;
import xueluoanping.dtbetterend.ModGrowthLogic;
import xueluoanping.dtbetterend.ModSoils;
import xueluoanping.dtbetterend.featuregen.BaseTrunkClearanceGenFeature;
import xueluoanping.dtbetterend.featuregen.FeatureGenBetterEndMushroom;
import xueluoanping.dtbetterend.featuregen.TreeSafeMoundGenFeature;
import xueluoanping.dtbetterend.mushroom.JellyshroomProfile;

public class TreeJellyshroom extends BetterEndMushroomFamily {

	public TreeJellyshroom() {
		super("jellyshroom", "betterendforge:jellyshroom_log");
	}

	@Override
	protected int maxSignalDepth() {
		return 16;
	}

	@Override
	public void createSpecies() {
		setCommonSpecies(new SpeciesJellyshroom(this));
	}

	public static class SpeciesJellyshroom extends Species {

		SpeciesJellyshroom(BetterEndMushroomFamily family) {
			super(DTBetterEnd.rl("jellyshroom"), family);

			setBasicGrowingParameters(0.0f, 7.0f, 1, 0, 1.0f);
			setGrowthLogicKit(ModGrowthLogic.JELLYSHROOM);
			setSoilLongevity(5);
			setRequiresTileEntity(false);

			envFactor(Type.MUSHROOM, 1.15f);
			envFactor(Type.END, 1.05f);

			clearAcceptableSoils();
			addAcceptableSoils(ModSoils.JUNGLE_MOSS);

			addGenFeature(new BaseTrunkClearanceGenFeature());
			addGenFeature(new FeatureGenFlareBottom());
			addGenFeature(new FeatureGenBetterEndMushroom("betterendforge:jellyshroom_cap_purple", new JellyshroomProfile()));
			addGenFeature(new TreeSafeMoundGenFeature(5));

			setSeedStack(new ItemStack(new Seed(DTBetterEnd.MODID + ":jellyshroom_seed")));
			setupStandardSeedDropping();
		}

		@Override
		public boolean isThick() {
			return true;
		}

		@Override
		public boolean isTransformable() {
			return false;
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
