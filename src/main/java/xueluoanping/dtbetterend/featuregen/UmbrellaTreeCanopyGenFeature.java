package xueluoanping.dtbetterend.featuregen;

import com.ferreusveritas.dynamictrees.api.IPostGenFeature;
import com.ferreusveritas.dynamictrees.api.IPostGrowFeature;
import com.ferreusveritas.dynamictrees.api.TreeHelper;
import com.ferreusveritas.dynamictrees.api.network.MapSignal;
import com.ferreusveritas.dynamictrees.blocks.BlockBranch;
import com.ferreusveritas.dynamictrees.systems.nodemappers.NodeFindEnds;
import com.ferreusveritas.dynamictrees.trees.Species;
import com.ferreusveritas.dynamictrees.util.SafeChunkBounds;
import mod.beethoven92.betterendforge.common.block.UmbrellaTreeMembraneBlock;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Port of the 26.1.2 UmbrellaTreeCanopyGenFeature. Builds the umbrella tree's membrane dome around the
 * crown and clears the dynamic leaves inside it. Uses the real Better End membrane block in 1.12.2.
 */
public class UmbrellaTreeCanopyGenFeature implements IPostGenFeature, IPostGrowFeature {

	private final String membraneBlockName;
	private final int minRadius;
	private final int maxRadius;

	public UmbrellaTreeCanopyGenFeature(String membraneBlockName, int minRadius, int maxRadius) {
		this.membraneBlockName = membraneBlockName;
		this.minRadius = minRadius;
		this.maxRadius = maxRadius;
	}

	@Override
	public boolean postGeneration(World world, BlockPos rootPos, Species species, Biome biome, int radius, List<BlockPos> endPoints, SafeChunkBounds safeBounds, IBlockState initialDirtState) {
		Block membrane = Block.getBlockFromName(membraneBlockName);
		Block target = species.getLeavesProperties().getDynamicLeavesState().getBlock();
		if (membrane == null || endPoints.isEmpty()) {
			return false;
		}
		BlockPos crownEnd = null;
		int bestScore = Integer.MIN_VALUE;
		for (BlockPos endPoint : endPoints) {
			int score = endPoint.getY() * 32 + TreeHelper.getRadius(world, endPoint);
			if (score > bestScore) {
				bestScore = score;
				crownEnd = endPoint;
			}
		}
		if (crownEnd == null) {
			return false;
		}
		int trunkRadius = TreeHelper.getRadius(world, rootPos.up());
		int baseRadius = MathHelper.clamp(minRadius + trunkRadius * 3 / 4, minRadius, maxRadius);
		int desiredRadius = MathHelper.clamp(baseRadius + Math.floorMod(Long.hashCode(crownEnd.toLong()), 5) - 2, minRadius, maxRadius);
		boolean placed = placeDome(world, crownEnd, desiredRadius, membrane, target) > 0;
		if (target != null) {
			for (BlockPos endPoint : endPoints) {
				clearDynamicCanopy(world, endPoint, target, 6);
			}
		}
		return placed;
	}

	@Override
	public boolean postGrow(World world, BlockPos rootPos, BlockPos treePos, Species species, int soilLife, boolean natural) {
		if (soilLife <= 0) {
			return false;
		}
		Block membrane = Block.getBlockFromName(membraneBlockName);
		Block target = species.getLeavesProperties().getDynamicLeavesState().getBlock();
		if (membrane == null) {
			return false;
		}
		NodeFindEnds endFinder = new NodeFindEnds();
		TreeHelper.startAnalysisFromRoot(world, rootPos, new MapSignal(endFinder));
		List<BlockPos> endPoints = endFinder.getEnds();
		if (endPoints.isEmpty()) {
			return false;
		}
		BlockPos crownEnd = null;
		int bestScore = Integer.MIN_VALUE;
		for (BlockPos endPoint : endPoints) {
			int score = endPoint.getY() * 32 + TreeHelper.getRadius(world, endPoint);
			if (score > bestScore) {
				bestScore = score;
				crownEnd = endPoint;
			}
		}
		if (crownEnd == null) {
			return false;
		}
		if (world.getBlockState(crownEnd.up()).getBlock() == membrane
			|| world.getBlockState(crownEnd.up(2)).getBlock() == membrane) {
			return false;
		}
		int trunkRadius = TreeHelper.getRadius(world, treePos);
		int height = Math.max(1, crownEnd.getY() - rootPos.getY());
		int growRadius = MathHelper.clamp(2 + height / 9 + Math.max(0, trunkRadius - 8) / 8, 2, maxRadius);
		return placeDome(world, crownEnd.down(), growRadius, membrane, target) > 0;
	}

	private static int placeDome(World world, BlockPos center, int radius, Block membrane, Block target) {
		double phase = Math.floorMod(Long.hashCode(center.toLong()), 628) / 100.0;
		int minimumRays = Math.max(5, radius / 2);
		int rayCount = minimumRays + Math.floorMod(Long.hashCode(center.toLong() * 31L), Math.max(1, radius - minimumRays + 1));
		int verticalRange = radius + 3;
		Set<BlockPos> placedPositions = new HashSet<>();

		for (int x = -radius - 2; x <= radius + 2; x++) {
			for (int z = -radius - 2; z <= radius + 2; z++) {
				double angle = Math.atan2(z, x);
				double localRadius = radius + Math.sin(angle * rayCount + phase) * 0.6;
				double radialSq = (double) x * x + (double) z * z;
				double radiusSq = localRadius * localRadius;
				if (radialSq > radiusSq) {
					continue;
				}
				double normalizedRadius = Math.sqrt(radialSq) / localRadius;
				int peakHeight = Math.max(3, MathHelper.ceil(radius * 0.4));
				int rimDrop = Math.max(4, MathHelper.ceil(radius * 0.8));
				int surfaceY = peakHeight - MathHelper.floor(rimDrop * Math.pow(normalizedRadius, 1.65));
				int thickness = normalizedRadius < 0.72 ? 2 : 1;
				int color = Math.sqrt(radialSq) <= 2.5 ? 0 : MathHelper.clamp(MathHelper.floor(normalizedRadius * 7.0), 1, 7);
				for (int y = -verticalRange; y <= verticalRange; y++) {
					boolean inUmbrella = y <= surfaceY && y > surfaceY - thickness;
					BlockPos pos = center.add(x, y, z);
					IBlockState state = world.getBlockState(pos);
					if (inUmbrella && !(x == 0 && z == 0 && y == 1)) {
						if (!(state.getBlock() instanceof BlockBranch) && state.getBlock() != membrane) {
							world.setBlockState(pos, withColor(membrane.getDefaultState(), color), 2);
							placedPositions.add(pos.toImmutable());
						}
					} else if (target != null && state.getBlock() == target) {
						world.setBlockToAir(pos);
					}
				}
			}
		}

		for (int x = -1; x <= 1; x++) {
			for (int z = -1; z <= 1; z++) {
				BlockPos socket = center.add(x, 2, z);
				IBlockState state = world.getBlockState(socket);
				if (!(state.getBlock() instanceof BlockBranch) && state.getBlock() != membrane) {
					world.setBlockState(socket, membrane.getDefaultState(), 2);
					placedPositions.add(socket.toImmutable());
				}
			}
		}
		int[][] collar = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
		for (int[] offset : collar) {
			BlockPos socket = center.add(offset[0], 1, offset[1]);
			IBlockState state = world.getBlockState(socket);
			if (!(state.getBlock() instanceof BlockBranch) && state.getBlock() != membrane) {
				world.setBlockState(socket, membrane.getDefaultState(), 2);
				placedPositions.add(socket.toImmutable());
			}
		}
		return removeDisconnectedMembrane(world, center.up(), placedPositions);
	}

	private static IBlockState withColor(IBlockState state, int color) {
		if (state.getPropertyKeys().contains(UmbrellaTreeMembraneBlock.COLOR)) {
			return state.withProperty(UmbrellaTreeMembraneBlock.COLOR, MathHelper.clamp(color, 0, 7));
		}
		return state;
	}

	private static int removeDisconnectedMembrane(World world, BlockPos branchTip, Set<BlockPos> placedPositions) {
		Set<BlockPos> connected = new HashSet<>();
		ArrayDeque<BlockPos> open = new ArrayDeque<>();
		for (EnumFacing direction : EnumFacing.VALUES) {
			BlockPos seed = branchTip.offset(direction).toImmutable();
			if (placedPositions.contains(seed)) {
				open.addLast(seed);
			}
		}
		while (!open.isEmpty()) {
			BlockPos pos = open.removeFirst();
			if (!connected.add(pos)) {
				continue;
			}
			for (int dx = -1; dx <= 1; dx++) {
				for (int dy = -1; dy <= 1; dy++) {
					for (int dz = -1; dz <= 1; dz++) {
						if (dx == 0 && dy == 0 && dz == 0) {
							continue;
						}
						BlockPos next = pos.add(dx, dy, dz).toImmutable();
						if (placedPositions.contains(next) && !connected.contains(next)) {
							open.addLast(next);
						}
					}
				}
			}
		}
		for (BlockPos pos : placedPositions) {
			if (!connected.contains(pos)) {
				world.setBlockToAir(pos);
			}
		}
		return connected.size();
	}

	private static void clearDynamicCanopy(World world, BlockPos center, Block target, int radius) {
		int verticalRadius = Math.max(4, radius / 2 + 2);
		for (int x = -radius; x <= radius; x++) {
			for (int z = -radius; z <= radius; z++) {
				if (x * x + z * z > radius * radius) {
					continue;
				}
				for (int y = -verticalRadius; y <= verticalRadius; y++) {
					BlockPos pos = center.add(x, y, z);
					if (world.getBlockState(pos).getBlock() == target) {
						world.setBlockToAir(pos);
					}
				}
			}
		}
	}

}
