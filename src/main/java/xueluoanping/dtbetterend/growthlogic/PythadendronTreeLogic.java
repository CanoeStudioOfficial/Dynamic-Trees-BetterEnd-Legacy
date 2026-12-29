package xueluoanping.dtbetterend.growthlogic;

import com.ferreusveritas.dynamictrees.growthlogic.IGrowthLogicKit;
import com.ferreusveritas.dynamictrees.systems.GrowSignal;
import com.ferreusveritas.dynamictrees.trees.Species;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

/**
 * Port of the 26.1.2 PythadendronLogic: alternating paired forks forming a recursive binary crown.
 */
public class PythadendronTreeLogic implements IGrowthLogicKit {

	@Override
	public int[] directionManipulation(World world, BlockPos pos, Species species, int radius, GrowSignal signal, int[] probMap) {
		int[] map = new int[6];
		int y = signal.delta.getY();
		int steps = signal.numSteps;
		int spread = Math.abs(signal.delta.getX()) + Math.abs(signal.delta.getZ());

		if (y < 10 && spread == 0) {
			map[EnumFacing.UP.getIndex()] = 20;
		} else if (isFork(steps) && spread < 14) {
			boolean xAxis = ((steps / 5) & 1) == 0;
			map[(xAxis ? EnumFacing.EAST : EnumFacing.NORTH).getIndex()] = 10;
			map[(xAxis ? EnumFacing.WEST : EnumFacing.SOUTH).getIndex()] = 10;
			map[EnumFacing.UP.getIndex()] = 2;
		} else {
			map[signal.dir.getIndex()] = spread < 18 ? 12 : 0;
			map[EnumFacing.UP.getIndex()] = y < 23 ? 5 : 0;
		}

		map[signal.dir.getOpposite().getIndex()] = 0;
		return map;
	}

	private static boolean isFork(int steps) {
		return steps == 10 || steps == 15 || steps == 20;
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
