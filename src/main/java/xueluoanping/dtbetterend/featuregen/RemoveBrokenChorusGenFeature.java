package xueluoanping.dtbetterend.featuregen;

import com.ferreusveritas.dynamictrees.api.IPostGenFeature;
import com.ferreusveritas.dynamictrees.api.IPreGenFeature;
import com.ferreusveritas.dynamictrees.trees.Species;
import com.ferreusveritas.dynamictrees.util.SafeChunkBounds;
import com.ferreusveritas.dynamictrees.worldgen.JoCode;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Port of the 26.1.2 RemoveBrokenChorusGenFeature. Records the chorus components around a new tree
 * before generation and removes any component that the tree broke apart.
 */
public class RemoveBrokenChorusGenFeature implements IPreGenFeature, IPostGenFeature {

	private static final int HORIZONTAL_RANGE = 18;
	private static final int DOWN_RANGE = 3;
	private static final int UP_RANGE = 72;
	private static final int MAX_COMPONENT_SIZE = 2048;
	private static final Map<String, List<Set<BlockPos>>> PENDING = new ConcurrentHashMap<>();

	@Override
	public BlockPos preGeneration(World world, BlockPos rootPos, Species species, int radius, EnumFacing facing, SafeChunkBounds safeBounds, JoCode joCode) {
		if (safeBounds == SafeChunkBounds.ANY) {
			return rootPos;
		}
		List<Set<BlockPos>> components = findChorusComponents(world, rootPos);
		if (!components.isEmpty()) {
			PENDING.put(key(world, rootPos), components);
		}
		return rootPos;
	}

	@Override
	public boolean postGeneration(World world, BlockPos rootPos, Species species, Biome biome, int radius, List<BlockPos> endPoints, SafeChunkBounds safeBounds, IBlockState initialDirtState) {
		List<Set<BlockPos>> components = PENDING.remove(key(world, rootPos));
		if (components == null || components.isEmpty()) {
			return false;
		}
		boolean changed = false;
		for (Set<BlockPos> component : components) {
			boolean broken = false;
			for (BlockPos pos : component) {
				if (!isChorus(world.getBlockState(pos))) {
					broken = true;
					break;
				}
			}
			if (broken) {
				removeRemainingComponent(world, component);
				changed = true;
			}
		}
		return changed;
	}

	private static List<Set<BlockPos>> findChorusComponents(World world, BlockPos origin) {
		List<Set<BlockPos>> components = new ArrayList<>();
		Set<BlockPos> visited = new HashSet<>();
		for (BlockPos pos : BlockPos.getAllInBox(origin.add(-HORIZONTAL_RANGE, -DOWN_RANGE, -HORIZONTAL_RANGE),
			origin.add(HORIZONTAL_RANGE, UP_RANGE, HORIZONTAL_RANGE))) {
			BlockPos immutable = pos.toImmutable();
			if (!visited.contains(immutable) && isChorus(world.getBlockState(immutable))) {
				components.add(collectComponent(world, immutable, visited));
			}
		}
		return components;
	}

	private static Set<BlockPos> collectComponent(World world, BlockPos start, Set<BlockPos> visited) {
		Set<BlockPos> component = new HashSet<>();
		ArrayDeque<BlockPos> queue = new ArrayDeque<>();
		queue.add(start);
		visited.add(start);
		while (!queue.isEmpty() && component.size() < MAX_COMPONENT_SIZE) {
			BlockPos pos = queue.removeFirst();
			component.add(pos);
			for (EnumFacing direction : EnumFacing.VALUES) {
				BlockPos next = pos.offset(direction);
				if (!visited.contains(next) && isChorus(world.getBlockState(next))) {
					visited.add(next);
					queue.add(next);
				}
			}
		}
		return component;
	}

	private static void removeRemainingComponent(World world, Set<BlockPos> originalComponent) {
		Set<BlockPos> removed = new HashSet<>();
		for (BlockPos pos : originalComponent) {
			if (isChorus(world.getBlockState(pos))) {
				removeConnected(world, pos, removed);
			}
		}
	}

	private static void removeConnected(World world, BlockPos start, Set<BlockPos> removed) {
		ArrayDeque<BlockPos> queue = new ArrayDeque<>();
		queue.add(start);
		removed.add(start);
		while (!queue.isEmpty() && removed.size() < MAX_COMPONENT_SIZE) {
			BlockPos pos = queue.removeFirst();
			if (!isChorus(world.getBlockState(pos))) {
				continue;
			}
			world.setBlockToAir(pos);
			for (EnumFacing direction : EnumFacing.VALUES) {
				BlockPos next = pos.offset(direction);
				if (!removed.contains(next) && isChorus(world.getBlockState(next))) {
					removed.add(next);
					queue.add(next);
				}
			}
		}
	}

	private static boolean isChorus(IBlockState state) {
		return state.getBlock() == Blocks.CHORUS_PLANT || state.getBlock() == Blocks.CHORUS_FLOWER;
	}

	private static String key(World world, BlockPos pos) {
		return System.identityHashCode(world) + ":" + pos.toLong();
	}

}
