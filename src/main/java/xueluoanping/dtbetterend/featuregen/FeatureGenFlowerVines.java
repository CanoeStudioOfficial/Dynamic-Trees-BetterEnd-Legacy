package xueluoanping.dtbetterend.featuregen;

import com.ferreusveritas.dynamictrees.api.IPostGenFeature;
import com.ferreusveritas.dynamictrees.api.IPostGrowFeature;
import com.ferreusveritas.dynamictrees.trees.Species;
import com.ferreusveritas.dynamictrees.util.CoordUtils;
import com.ferreusveritas.dynamictrees.util.SafeChunkBounds;
import mod.beethoven92.betterendforge.common.block.BlockProperties;
import mod.beethoven92.betterendforge.common.block.BlockProperties.TripleShape;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;

import java.util.List;
import java.util.Random;

/**
 * Hangs Better End flowers (filalux / tenanea flowers) below the branches of a generated tree.
 * Port of the 26.1.2 FlowerVinesGenFeature (ceiling vines, quantity 4, max length 6).
 */
public class FeatureGenFlowerVines implements IPostGenFeature, IPostGrowFeature {

	private final String blockName;
	private final String tipBlockName;
	private final int quantity;
	private final int maxLength;

	public FeatureGenFlowerVines(String blockName, String tipBlockName, int quantity, int maxLength) {
		this.blockName = blockName;
		this.tipBlockName = tipBlockName;
		this.quantity = quantity;
		this.maxLength = maxLength;
	}

	@Override
	public boolean postGeneration(World world, BlockPos rootPos, Species species, Biome biome, int radius, List<BlockPos> endPoints, SafeChunkBounds safeBounds, IBlockState initialDirtState) {
		if (safeBounds == SafeChunkBounds.ANY || endPoints.isEmpty()) {
			return false;
		}
		Block block = Block.getBlockFromName(blockName);
		Block tip = Block.getBlockFromName(tipBlockName);
		if (block == null) {
			return false;
		}
		if (tip == null) {
			tip = block;
		}

		Random rand = world.rand;
		for (int i = 0; i < quantity; i++) {
			BlockPos branchPos = endPoints.get(rand.nextInt(endPoints.size()));
			addVine(world, species, rootPos, branchPos, block, tip, true, safeBounds, rand);
		}
		return true;
	}

	@Override
	public boolean postGrow(World world, BlockPos rootPos, BlockPos treePos, Species species, int soilLife, boolean natural) {
		if (natural) {
			Block block = Block.getBlockFromName(blockName);
			Block tip = Block.getBlockFromName(tipBlockName);
			if (block != null) {
				if (tip == null) {
					tip = block;
				}
				addVine(world, species, rootPos, treePos, block, tip, false, SafeChunkBounds.ANY, world.rand);
			}
		}
		return false;
	}

	private void addVine(World world, Species species, BlockPos rootPos, BlockPos branchPos, Block block, Block tip, boolean worldgen, SafeChunkBounds safeBounds, Random rand) {
		BlockPos pos = CoordUtils.getRayTraceFruitPos(world, species, rootPos, branchPos, safeBounds);
		if (pos == BlockPos.ORIGIN) {
			return;
		}
		while (world.getBlockState(pos).getBlock() == block) {
			pos = pos.down();
		}
		if (!world.isAirBlock(pos)) {
			return;
		}
		long seed = CoordUtils.coordHashCode(pos, 3) + world.getWorldInfo().getSeed();
		if (new Random(seed).nextFloat() <= 0.75F && !worldgen) {
			return;
		}
		if (safeBounds != SafeChunkBounds.ANY && !safeBounds.inBounds(pos, true)) {
			return;
		}

		world.setBlockState(pos, block.getDefaultState().withProperty(BlockProperties.TRIPLE_SHAPE, TripleShape.TOP), 2);

		int length = MathHelper.clamp(rand.nextInt(maxLength) + 1, 1, maxLength);
		for (int index = 0; index < length; index++) {
			BlockPos vinePos = pos.down(index + 1);
			if (!world.isAirBlock(vinePos)) {
				if (index > 0) {
					BlockPos tipPos = pos.down(index);
					if (world.getBlockState(tipPos).getBlock() == block) {
						world.setBlockState(tipPos, block.getDefaultState().withProperty(BlockProperties.TRIPLE_SHAPE, TripleShape.BOTTOM), 2);
					}
				}
				break;
			}
			if (safeBounds != SafeChunkBounds.ANY && !safeBounds.inBounds(vinePos, true)) {
				break;
			}
			boolean last = index == length - 1;
			IBlockState state = (last ? tip : block).getDefaultState()
				.withProperty(BlockProperties.TRIPLE_SHAPE, last ? TripleShape.BOTTOM : TripleShape.MIDDLE);
			world.setBlockState(vinePos, state, 2);
		}
	}

}
