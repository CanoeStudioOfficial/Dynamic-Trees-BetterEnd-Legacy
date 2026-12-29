package xueluoanping.dtbetterend.growthlogic;

import com.ferreusveritas.dynamictrees.growthlogic.IGrowthLogicKit;
import com.ferreusveritas.dynamictrees.systems.GrowSignal;
import com.ferreusveritas.dynamictrees.trees.Species;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

/**
 * Port of the 26.1.2 HelixTreeLogic: two opposed strands winding around a tall central stem.
 */
public class HelixTreeLogic implements IGrowthLogicKit {

	private static final EnumFacing[] TURN = {
		EnumFacing.NORTH, EnumFacing.EAST, EnumFacing.SOUTH, EnumFacing.WEST
	};

	@Override
	public int[] directionManipulation(World world, BlockPos pos, Species species, int radius, GrowSignal signal, int[] probMap) {
		int[] map = new int[6];
		int height = signal.delta.getY();
		int step = signal.numSteps;
		int spread = Math.abs(signal.delta.getX()) + Math.abs(signal.delta.getZ());

		if (height < 18) {
			int phase = (height / 2) & 3;
			map[TURN[phase].getIndex()] = 12;
			map[TURN[(phase + 2) & 3].getIndex()] = 12;
			map[EnumFacing.UP.getIndex()] = spread > 8 ? 16 : 7;
		} else {
			map[EnumFacing.UP.getIndex()] = height < 38 ? 20 : 0;
			if (height > 22 && height < 36 && (step & 1) == 0) {
				int phase = (height / 2) & 3;
				map[TURN[phase].getIndex()] = 5;
			}
		}

		map[signal.dir.getOpposite().getIndex()] = 0;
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
