package xueluoanping.dtbetterend.family;

import com.ferreusveritas.dynamictrees.items.Seed;
import com.ferreusveritas.dynamictrees.systems.featuregen.FeatureGenFlareBottom;
import com.ferreusveritas.dynamictrees.trees.Species;
import com.ferreusveritas.dynamictrees.util.SafeChunkBounds;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary.Type;
import xueluoanping.dtbetterend.DTBetterEnd;
import xueluoanping.dtbetterend.ModGrowthLogic;
import xueluoanping.dtbetterend.ModSoils;
import xueluoanping.dtbetterend.featuregen.BaseTrunkClearanceGenFeature;
import xueluoanping.dtbetterend.featuregen.BetterEndDecorationsGenFeature;
import xueluoanping.dtbetterend.featuregen.FeatureGenBetterEndMushroom;
import xueluoanping.dtbetterend.featuregen.TreeSafeMoundGenFeature;
import xueluoanping.dtbetterend.mushroom.AmaranitaProfile;

public class TreeAmaranita extends BetterEndMushroomFamily {

	public TreeAmaranita() {
		super("amaranita", "betterendforge:amaranita_stem");
	}

	@Override
	protected int maxSignalDepth() {
		return 16;
	}

	@Override
	public void createSpecies() {
		setCommonSpecies(new SpeciesAmaranita(this));
	}

	public static class SpeciesAmaranita extends Species {

		SpeciesAmaranita(BetterEndMushroomFamily family) {
			super(DTBetterEnd.rl("amaranita"), family);

			setBasicGrowingParameters(0.0f, 9.0f, 1, 0, 0.9f);
			setGrowthLogicKit(ModGrowthLogic.AMARANITA);
			setSoilLongevity(6);
			setRequiresTileEntity(false);

			envFactor(Type.MUSHROOM, 1.15f);
			envFactor(Type.END, 1.05f);

			clearAcceptableSoils();
			addAcceptableSoils(ModSoils.SANGNUM);

			addGenFeature(new BaseTrunkClearanceGenFeature());
			addGenFeature(new FeatureGenFlareBottom());
			addGenFeature(new FeatureGenBetterEndMushroom("betterendforge:amaranita_cap", new AmaranitaProfile()));
			addGenFeature(new BetterEndDecorationsGenFeature(false,
				"betterendforge:amaranita_cap", "betterendforge:amaranita_cap",
				"betterendforge:amaranita_hymenophore", "betterendforge:amaranita_lantern",
				"betterendforge:amaranita_fur", 16, 28));
			addGenFeature(new TreeSafeMoundGenFeature(5));

			setSeedStack(new ItemStack(new Seed(DTBetterEnd.MODID + ":amaranita_seed")));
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

		// Giant mushrooms have no Dynamic Trees leaves (NULLPROPERTIES returns BlockAir as the dynamic
		// leaves state), so skip the leaf growth/rot pass that would cast it to BlockDynamicLeaves.
		@Override
		public boolean handleRot(World world, java.util.List<BlockPos> ends, BlockPos rootPos, BlockPos treePos, int soilLife, SafeChunkBounds safeBounds) {
			return false;
		}

		@Override
		public boolean rot(World world, BlockPos pos, int soilLife, int radius, java.util.Random rand, boolean worldGen) {
			return false;
		}

		@Override
		public boolean isBiomePerfect(Biome biome) {
			return BetterEndTreeFamily.isBiome(biome, "betterendforge:foggy_mushroomland");
		}

	}

}
