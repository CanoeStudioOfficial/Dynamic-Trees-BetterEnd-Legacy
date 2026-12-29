package xueluoanping.dtbetterend.growthlogic;

import com.ferreusveritas.dynamictrees.growthlogic.IGrowthLogicKit;
import com.ferreusveritas.dynamictrees.systems.GrowSignal;
import com.ferreusveritas.dynamictrees.trees.Species;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

/**
 * Port of the 26.1.2 MushroomStemLogic: tall stems with a small lateral spread once above the base.
 */
public class MushroomStemLogic implements IGrowthLogicKit {

	private final int upward;
	private final int lateral;

	public MushroomStemLogic(int upward, int lateral) {
		this.upward = upward;
		this.lateral = lateral;
	}

	@Override
	public int[] directionManipulation(World world, BlockPos pos, Species species, int radius, GrowSignal signal, int[] probMap) {
		int[] map = new int[6];
		map[EnumFacing.UP.getIndex()] = upward;
		if (signal.delta.getY() > 1) {
			for (EnumFacing direction : EnumFacing.HORIZONTALS) {
				map[direction.getIndex()] = lateral;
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
		return signalEnergy;
	}

}
