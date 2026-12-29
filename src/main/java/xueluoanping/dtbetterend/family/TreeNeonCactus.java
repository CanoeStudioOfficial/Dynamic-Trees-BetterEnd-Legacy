package xueluoanping.dtbetterend.family;

import com.ferreusveritas.dynamictrees.ModBlocks;
import com.ferreusveritas.dynamictrees.api.TreeHelper;
import com.ferreusveritas.dynamictrees.api.network.MapSignal;
import com.ferreusveritas.dynamictrees.api.treedata.ILeavesProperties;
import com.ferreusveritas.dynamictrees.blocks.BlockBranch;
import com.ferreusveritas.dynamictrees.blocks.BlockBranchCactus;
import com.ferreusveritas.dynamictrees.event.SpeciesPostGenerationEvent;
import com.ferreusveritas.dynamictrees.items.Seed;
import com.ferreusveritas.dynamictrees.systems.featuregen.FeatureGenRoots;
import com.ferreusveritas.dynamictrees.systems.nodemappers.NodeFindEnds;
import com.ferreusveritas.dynamictrees.trees.Species;
import com.ferreusveritas.dynamictrees.trees.TreeFamily;
import com.ferreusveritas.dynamictrees.util.SafeChunkBounds;
import com.ferreusveritas.dynamictrees.worldgen.JoCode;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary.Type;
import net.minecraftforge.common.MinecraftForge;
import xueluoanping.dtbetterend.DTBetterEnd;
import xueluoanping.dtbetterend.ModGrowthLogic;
import xueluoanping.dtbetterend.ModSoils;
import xueluoanping.dtbetterend.featuregen.BaseTrunkClearanceGenFeature;
import xueluoanping.dtbetterend.featuregen.TreeSafeMoundGenFeature;

public class TreeNeonCactus extends TreeFamily {

	public TreeNeonCactus() {
		super(DTBetterEnd.rl("neon_cactus"));
		setPrimitiveLog(net.minecraft.init.Blocks.AIR.getDefaultState(), ItemStack.EMPTY);
		setStick(ItemStack.EMPTY);
	}

	public void resolvePrimitives() {
		IBlockState log = state("betterendforge:neon_cactus_block");
		if (log.getBlock() != net.minecraft.init.Blocks.AIR) {
			setPrimitiveLog(log, new ItemStack(log.getBlock()));
		}
	}

	@Override
	public ILeavesProperties getCommonLeaves() {
		return ModBlocks.leaves.get("cactus");
	}

	@Override
	public BlockBranch createBranch() {
		return new BlockBranchCactus(DTBetterEnd.MODID + ":neon_cactus_branch");
	}

	@Override
	public float getPrimaryThickness() {
		return 2.0f;
	}

	@Override
	public float getSecondaryThickness() {
		return 2.0f;
	}

	@Override
	public void createSpecies() {
		setCommonSpecies(new SpeciesNeonCactus(this));
	}

	public static class SpeciesNeonCactus extends Species {

		SpeciesNeonCactus(TreeFamily treeFamily) {
			super(DTBetterEnd.rl("neon_cactus"), treeFamily);

			setBasicGrowingParameters(0.875f, 7.0f, 4, 0, 1.0f);
			setGrowthLogicKit(ModGrowthLogic.NEON_CACTUS);
			setSoilLongevity(4);
			setRequiresTileEntity(false);

			envFactor(Type.END, 1.05f);

			clearAcceptableSoils();
			addAcceptableSoils(ModSoils.MOSS_OR_DUST);

			addGenFeature(new BaseTrunkClearanceGenFeature());
			addGenFeature(new FeatureGenRoots(8));
			addGenFeature(new TreeSafeMoundGenFeature(5));

			setSeedStack(new ItemStack(new Seed(DTBetterEnd.MODID + ":neon_cactus_seed")));
			setupStandardSeedDropping();
		}

		@Override
		public boolean isThick() {
			return false;
		}

		@Override
		public boolean isTransformable() {
			return false;
		}

		@Override
		public boolean handleRot(World world, java.util.List<BlockPos> ends, BlockPos rootPos, BlockPos treePos, int soilLife, SafeChunkBounds safeBounds) {
			return false;
		}

		@Override
		public boolean rot(World world, BlockPos pos, int soilLife, int radius, java.util.Random rand, boolean worldGen) {
			return false;
		}

		@Override
		public boolean canBoneMeal() {
			return false;
		}

		@Override
		public boolean isBiomePerfect(Biome biome) {
			return BetterEndTreeFamily.isBiome(biome, "betterendforge:neon_oasis");
		}

		@Override
		public boolean transitionToTree(World world, BlockPos pos) {
			TreeFamily tree = getFamily();
			if (world.isAirBlock(pos.up()) && isAcceptableSoil(world, pos.down(), world.getBlockState(pos.down()))) {
				world.setBlockState(pos, tree.getDynamicBranch().getDefaultState());
				placeRootyDirtBlock(world, pos.down(), 15);
				return true;
			}
			return false;
		}

		@Override
		public AxisAlignedBB getSaplingBoundingBox() {
			return new AxisAlignedBB(0.375f, 0.0f, 0.375f, 0.625f, 0.5f, 0.625f);
		}

		@Override
		public JoCode getJoCode(String joCodeString) {
			return new JoCodeCactus(joCodeString);
		}

		private class JoCodeCactus extends JoCode {

			public JoCodeCactus(String code) {
				super(code);
			}

			@Override
			public void generate(World world, Species species, BlockPos rootPos, Biome biome, EnumFacing facing, int radius, SafeChunkBounds safeBounds) {
				IBlockState initialDirtState = world.getBlockState(rootPos);
				species.placeRootyDirtBlock(world, rootPos, 0);

				radius = MathHelper.clamp(radius, 2, 8);
				BlockPos treePos = rootPos.up();

				setFacing(facing);
				generateFork(world, species, 0, rootPos, false);

				BlockBranch branch = TreeHelper.getBranch(world.getBlockState(treePos));
				if (branch != null) {
					NodeFindEnds endFinder = new NodeFindEnds();
					MapSignal signal = new MapSignal(endFinder);
					branch.analyse(world.getBlockState(treePos), world, treePos, EnumFacing.DOWN, signal);
					java.util.List<BlockPos> endPoints = endFinder.getEnds();

					species.postGeneration(world, rootPos, biome, radius, endPoints, safeBounds, initialDirtState);
					MinecraftForge.EVENT_BUS.post(new SpeciesPostGenerationEvent(world, species, rootPos, endPoints, safeBounds, initialDirtState));
				} else {
					world.setBlockState(rootPos, initialDirtState, careful ? 3 : 2);
				}
			}

			@Override
			public boolean setBlockForGeneration(World world, Species species, BlockPos pos, EnumFacing dir, boolean careful) {
				IBlockState defaultBranchState = species.getFamily().getDynamicBranch().getDefaultState();
				if (world.getBlockState(pos).getBlock().isReplaceable(world, pos)) {
					boolean trunk = false;
					if (dir == EnumFacing.UP) {
						IBlockState downState = world.getBlockState(pos.down());
						if (TreeHelper.isRooty(downState) || (downState.getBlock() == defaultBranchState.getBlock()
							&& downState.getValue(BlockBranchCactus.TRUNK)
							&& downState.getValue(BlockBranchCactus.ORIGIN) == EnumFacing.DOWN)) {
							trunk = true;
						}
					}
					return !world.setBlockState(pos, defaultBranchState.withProperty(BlockBranchCactus.TRUNK, trunk)
						.withProperty(BlockBranchCactus.ORIGIN, dir.getOpposite()), careful ? 3 : 2);
				}
				return true;
			}

		}

	}

	private static IBlockState state(String name) {
		net.minecraft.block.Block block = net.minecraft.block.Block.getBlockFromName(name);
		if (block == null) {
			DTBetterEnd.LOGGER.warn("Could not find block {}", name);
			return net.minecraft.init.Blocks.AIR.getDefaultState();
		}
		return block.getDefaultState();
	}

}
