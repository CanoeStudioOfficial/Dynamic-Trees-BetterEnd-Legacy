package xueluoanping.dtbetterend.growthlogic;

import com.ferreusveritas.dynamictrees.growthlogic.IGrowthLogicKit;
import com.ferreusveritas.dynamictrees.systems.GrowSignal;
import com.ferreusveritas.dynamictrees.trees.Species;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

/**
 * Port of the 26.1.2 LucerniaLogic: ascending stems radiating from a shared low base.
 */
public class LucerniaTreeLogic implements IGrowthLogicKit {

	@Override
	public int[] directionManipulation(World world, BlockPos pos, Species species, int radius, GrowSignal signal, int[] probMap) {
		int[] map = new int[6];
		int y = signal.delta.getY();
		int spread = Math.abs(signal.delta.getX()) + Math.abs(signal.delta.getZ());

		if (y < 4 && spread < 2) {
			map[EnumFacing.UP.getIndex()] = 5;
			for (EnumFacing direction : EnumFacing.HORIZONTALS) {
				map[direction.getIndex()] = 8;
			}
		} else if (spread < 10 && y < 18) {
			map[EnumFacing.UP.getIndex()] = 8;
			if (signal.dir.getAxis().isHorizontal()) {
				map[signal.dir.getIndex()] = 11;
			}
		} else {
			map[EnumFacing.UP.getIndex()] = y < 20 ? 4 : 0;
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
