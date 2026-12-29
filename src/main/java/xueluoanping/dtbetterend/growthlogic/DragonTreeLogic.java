package xueluoanping.dtbetterend.growthlogic;

import com.ferreusveritas.dynamictrees.growthlogic.IGrowthLogicKit;
import com.ferreusveritas.dynamictrees.systems.GrowSignal;
import com.ferreusveritas.dynamictrees.trees.Species;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

/**
 * Port of the 26.1.2 DragonTreeLogic: tall trunk followed by a very broad radial crown.
 */
public class DragonTreeLogic implements IGrowthLogicKit {

	private static final EnumFacing[] HORIZONTAL = {
		EnumFacing.NORTH, EnumFacing.EAST, EnumFacing.SOUTH, EnumFacing.WEST
	};

	@Override
	public int[] directionManipulation(World world, BlockPos pos, Species species, int radius, GrowSignal signal, int[] probMap) {
		int[] map = new int[6];
		int y = signal.delta.getY();
		int x = signal.delta.getX();
		int z = signal.delta.getZ();
		int spread = Math.abs(x) + Math.abs(z);

		if (y < 16) {
			map[EnumFacing.UP.getIndex()] = 18;
			if (y > 5) {
				map[HORIZONTAL[y & 3].getIndex()] = 1;
			}
		} else if (spread < 5) {
			map[EnumFacing.UP.getIndex()] = 3;
			for (EnumFacing direction : HORIZONTAL) {
				map[direction.getIndex()] = 9;
			}
		} else {
			map[signal.dir.getIndex()] = spread < 16 ? 13 : 0;
			map[EnumFacing.UP.getIndex()] = spread < 11 ? 3 : 1;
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
