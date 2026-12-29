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
import xueluoanping.dtbetterend.featuregen.BetterEndDecorationsGenFeature;
import xueluoanping.dtbetterend.featuregen.FeatureGenBetterEndMushroom;
import xueluoanping.dtbetterend.featuregen.TreeSafeMoundGenFeature;
import xueluoanping.dtbetterend.mushroom.MossyGlowshroomProfile;

public class TreeMossyGlowshroom extends BetterEndMushroomFamily {

	public TreeMossyGlowshroom() {
		super("mossy_glowshroom", "betterendforge:mossy_glowshroom_log");
	}

	@Override
	protected int maxSignalDepth() {
		return 40;
	}

	@Override
	public void createSpecies() {
		setCommonSpecies(new SpeciesMossyGlowshroom(this));
	}

	public static class SpeciesMossyGlowshroom extends Species {

		SpeciesMossyGlowshroom(BetterEndMushroomFamily family) {
			super(DTBetterEnd.rl("mossy_glowshroom"), family);

			setBasicGrowingParameters(0.0f, 25.0f, 1, 0, 0.75f);
			setGrowthLogicKit(ModGrowthLogic.MOSSY_GLOWSHROOM);
			setSoilLongevity(12);
			setRequiresTileEntity(false);

			envFactor(Type.MUSHROOM, 1.15f);
			envFactor(Type.END, 1.05f);

			clearAcceptableSoils();
			addAcceptableSoils(ModSoils.END_MOSS, ModSoils.FOGGY_SOIL);

			addGenFeature(new BaseTrunkClearanceGenFeature());
			addGenFeature(new FeatureGenFlareBottom());
			addGenFeature(new FeatureGenBetterEndMushroom("betterendforge:mossy_glowshroom_cap", new MossyGlowshroomProfile()));
			addGenFeature(new BetterEndDecorationsGenFeature(true,
				"betterendforge:mossy_glowshroom_cap", "betterendforge:mossy_glowshroom_cap",
				"betterendforge:mossy_glowshroom_hymenophore", "betterendforge:mossy_glowshroom_hymenophore",
				"betterendforge:mossy_glowshroom_fur", 24, 32));
			addGenFeature(new TreeSafeMoundGenFeature(5));

			setSeedStack(new ItemStack(new Seed(DTBetterEnd.MODID + ":mossy_glowshroom_seed")));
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
			return 24;
		}

		@Override
		public boolean isBiomePerfect(Biome biome) {
			return BetterEndTreeFamily.isBiome(biome, "betterendforge:foggy_mushroomland");
		}

	}

}
