package xueluoanping.dtbetterend.featuregen;

import com.ferreusveritas.dynamictrees.api.IPostGenFeature;
import com.ferreusveritas.dynamictrees.trees.Species;
import com.ferreusveritas.dynamictrees.util.SafeChunkBounds;
import mod.beethoven92.betterendforge.common.block.UmbrellaTreeClusterBlock;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;

import java.util.List;

/**
 * Port of the 26.1.2 UmbrellaTreeClustersGenFeature. Hangs umbrella tree clusters underneath the
 * membrane canopy placed by UmbrellaTreeCanopyGenFeature.
 */
public class UmbrellaTreeClustersGenFeature implements IPostGenFeature {

	private final String targetBlockName;
	private final String clusterBlockName;
	private final int maxCount;
	private final int maxHeight;

	public UmbrellaTreeClustersGenFeature(String targetBlockName, String clusterBlockName, int maxCount, int maxHeight) {
		this.targetBlockName = targetBlockName;
		this.clusterBlockName = clusterBlockName;
		this.maxCount = maxCount;
		this.maxHeight = maxHeight;
	}

	@Override
	public boolean postGeneration(World world, BlockPos rootPos, Species species, Biome biome, int radius, List<BlockPos> endPoints, SafeChunkBounds safeBounds, IBlockState initialDirtState) {
		Block target = Block.getBlockFromName(targetBlockName);
		Block cluster = Block.getBlockFromName(clusterBlockName);
		if (target == null || cluster == null) {
			return false;
		}
		int horizontalRange = MathHelper.clamp(radius + 8, 10, 24);
		int placed = 0;
		for (int y = 1; y <= maxHeight && placed < maxCount; y++) {
			for (int x = -horizontalRange; x <= horizontalRange && placed < maxCount; x++) {
				for (int z = -horizontalRange; z <= horizontalRange && placed < maxCount; z++) {
					BlockPos pos = rootPos.add(x, y, z);
					if (world.getBlockState(pos).getBlock() != target) {
						continue;
					}
					BlockPos below = pos.down();
					if (world.isAirBlock(below)) {
						world.setBlockState(below, naturalState(cluster), 2);
						placed++;
						continue;
					}
					if (world.rand.nextFloat() < 0.25F) {
						for (EnumFacing dir : EnumFacing.HORIZONTALS) {
							BlockPos side = pos.offset(dir);
							if (world.isAirBlock(side) && world.getBlockState(side.up()).getBlock() == target) {
								world.setBlockState(side, naturalState(cluster), 2);
								placed++;
								break;
							}
						}
					}
				}
			}
		}
		return placed > 0;
	}

	private static IBlockState naturalState(Block cluster) {
		IBlockState state = cluster.getDefaultState();
		if (state.getPropertyKeys().contains(UmbrellaTreeClusterBlock.NATURAL)) {
			return state.withProperty(UmbrellaTreeClusterBlock.NATURAL, true);
		}
		return state;
	}

}
