package xueluoanping.dtbetterend.featuregen;

import com.ferreusveritas.dynamictrees.api.IPostGenFeature;
import com.ferreusveritas.dynamictrees.api.TreeHelper;
import com.ferreusveritas.dynamictrees.trees.Species;
import com.ferreusveritas.dynamictrees.util.SafeChunkBounds;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import xueluoanping.dtbetterend.mushroom.CapProfile;

import java.util.List;

/**
 * Builds the Better End mushroom cap on top of a generated dynamic mushroom stem. The 26.1.2 addon
 * uses the Dynamic Trees Plus mushroom cap system; in 1.12.2 the cap is placed with the real Better
 * End cap blocks following the same height profiles.
 */
public class FeatureGenBetterEndMushroom implements IPostGenFeature {

	private final String capBlockName;
	private final CapProfile profile;

	public FeatureGenBetterEndMushroom(String capBlockName, CapProfile profile) {
		this.capBlockName = capBlockName;
		this.profile = profile;
	}

	@Override
	public boolean postGeneration(World world, BlockPos rootPos, Species species, Biome biome, int radius, List<BlockPos> endPoints, SafeChunkBounds safeBounds, IBlockState initialDirtState) {
		Block cap = Block.getBlockFromName(capBlockName);
		if (cap == null || endPoints.isEmpty()) {
			return false;
		}
		BlockPos topEnd = null;
		int bestY = Integer.MIN_VALUE;
		for (BlockPos endPoint : endPoints) {
			if (endPoint.getY() > bestY) {
				bestY = endPoint.getY();
				topEnd = endPoint;
			}
		}
		if (topEnd == null) {
			return false;
		}

		int trunkRadius = TreeHelper.getRadius(world, topEnd);
		int age = MathHelper.clamp(trunkRadius + 2, 3, profile.maxAge());
		BlockPos center = topEnd.up();
		IBlockState capState = cap.getDefaultState();
		boolean placed = false;

		for (int x = -age; x <= age; x++) {
			for (int z = -age; z <= age; z++) {
				double dist = Math.sqrt((double) x * x + (double) z * z);
				if (dist > age + 0.5) {
					continue;
				}
				int ring = MathHelper.clamp((int) Math.ceil(dist), 1, age);
				int depth = profile.depth(ring, age);
				BlockPos pos = center.add(x, -depth, z);
				if (canReplace(world, pos)) {
					world.setBlockState(pos, capState, 2);
					placed = true;
				}
			}
		}
		if (canReplace(world, center)) {
			world.setBlockState(center, capState, 2);
			placed = true;
		}
		return placed;
	}

	private static boolean canReplace(World world, BlockPos pos) {
		IBlockState state = world.getBlockState(pos);
		if (TreeHelper.isBranch(state)) {
			return false;
		}
		Block block = state.getBlock();
		return block.isAir(state, world, pos) || block.isReplaceable(world, pos) || TreeHelper.isLeaves(state);
	}

}
