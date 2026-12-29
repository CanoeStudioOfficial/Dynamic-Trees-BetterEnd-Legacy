package xueluoanping.dtbetterend.growthlogic;

import com.ferreusveritas.dynamictrees.growthlogic.IGrowthLogicKit;
import com.ferreusveritas.dynamictrees.systems.GrowSignal;
import com.ferreusveritas.dynamictrees.trees.Species;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

/**
 * Simplified port of the 26.1.2 UmbrellaTreeLogic: a tall, slightly leaning trunk that stops at a
 * hash-derived height. The membrane canopy itself is placed by the umbrella tree gen features.
 */
public class UmbrellaTreeLogic implements IGrowthLogicKit {

	private static final int[][] LEAN_VECTORS = {
		{0, -1}, {1, 0}, {0, 1}, {-1, 0}
	};

	private final int maxHeight;

	public UmbrellaTreeLogic(int maxHeight) {
		this.maxHeight = maxHeight;
	}

	@Override
	public int[] directionManipulation(World world, BlockPos pos, Species species, int radius, GrowSignal signal, int[] probMap) {
		int[] map = new int[6];
		int x = signal.delta.getX();
		int y = signal.delta.getY();
		int z = signal.delta.getZ();
		BlockPos rootPos = signal.rootPos;

		long hash = rootPos.getX() * 341873128712L ^ rootPos.getZ() * 132897987541L;
		hash ^= hash >>> 17;
		int topHeight = maxHeight - 10 + Math.floorMod((int) (hash >>> 21), 11);
		int[] lean = LEAN_VECTORS[Math.floorMod((int) (hash >>> 11), LEAN_VECTORS.length)];

		if (y < topHeight) {
			map[EnumFacing.UP.getIndex()] = 32;
			int leanStart = Math.max(10, topHeight / 3);
			if (y >= leanStart) {
				int interval = 6 + Math.floorMod((int) (hash >>> 15), 3);
				int desired = Math.min(5, 1 + (y - leanStart) / interval);
				if (lean[0] != 0 && x * lean[0] < desired) {
					map[EnumFacing.UP.getIndex()] = 0;
					map[(lean[0] > 0 ? EnumFacing.EAST : EnumFacing.WEST).getIndex()] = 32;
				} else if (lean[1] != 0 && z * lean[1] < desired) {
					map[EnumFacing.UP.getIndex()] = 0;
					map[(lean[1] > 0 ? EnumFacing.SOUTH : EnumFacing.NORTH).getIndex()] = 32;
				}
			}
		} else {
			signal.energy = 0;
			map[EnumFacing.UP.getIndex()] = 32;
		}

		map[EnumFacing.DOWN.getIndex()] = 0;
		EnumFacing reverse = signal.dir.getOpposite();
		if (reverse != EnumFacing.UP) {
			map[reverse.getIndex()] = 0;
		}
		return map;
	}

	@Override
	public EnumFacing newDirectionSelected(Species species, EnumFacing newDir, GrowSignal signal) {
		return newDir;
	}

	@Override
	public float getEnergy(World world, BlockPos pos, Species species, float signalEnergy) {
		return signalEnergy * species.biomeSuitability(world, pos);
	}

}
