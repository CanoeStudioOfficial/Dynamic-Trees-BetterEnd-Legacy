package xueluoanping.dtbetterend.growthlogic;

import com.ferreusveritas.dynamictrees.growthlogic.IGrowthLogicKit;
import com.ferreusveritas.dynamictrees.systems.GrowSignal;
import com.ferreusveritas.dynamictrees.trees.Species;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

/**
 * Port of the 26.1.2 NeonCactusLogic: saguaro-like arms branching off a central column.
 */
public class NeonCactusLogic implements IGrowthLogicKit {

	@Override
	public int[] directionManipulation(World world, BlockPos pos, Species species, int radius, GrowSignal signal, int[] probMap) {
		int[] map = new int[6];
		int y = signal.delta.getY();
		int spread = Math.abs(signal.delta.getX()) + Math.abs(signal.delta.getZ());

		if (spread == 0 && y < 7) {
			map[EnumFacing.UP.getIndex()] = 34;
			if (y > 3 && y % 3 == 0) {
				for (EnumFacing direction : EnumFacing.HORIZONTALS) {
					map[direction.getIndex()] = 3;
				}
			}
		} else if (signal.dir.getAxis().isHorizontal()) {
			map[signal.dir.getIndex()] = spread < 2 && y >= 3 ? 12 : 0;
			map[EnumFacing.UP.getIndex()] = y < 10 ? 16 : 0;
		} else {
			map[EnumFacing.UP.getIndex()] = y < 10 ? 20 : 0;
			if (y >= 4 && y <= 8 && spread < 2) {
				for (EnumFacing direction : EnumFacing.HORIZONTALS) {
					map[direction.getIndex()] = 2;
				}
			}
		}

		if (signal.dir != EnumFacing.DOWN) {
			map[signal.dir.getOpposite().getIndex()] = 0;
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
