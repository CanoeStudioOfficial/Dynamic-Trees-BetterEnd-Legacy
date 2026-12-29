package xueluoanping.dtbetterend.growthlogic;

import com.ferreusveritas.dynamictrees.growthlogic.IGrowthLogicKit;
import com.ferreusveritas.dynamictrees.systems.GrowSignal;
import com.ferreusveritas.dynamictrees.trees.Species;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

/**
 * Port of the 26.1.2 DragonHelixTreeLogic: twisting dragon tree trunk that fans out near the top.
 */
public class DragonHelixTreeLogic implements IGrowthLogicKit {

	private static final EnumFacing[] TURN = {
		EnumFacing.NORTH, EnumFacing.EAST, EnumFacing.SOUTH, EnumFacing.WEST
	};

	@Override
	public int[] directionManipulation(World world, BlockPos pos, Species species, int radius, GrowSignal signal, int[] probMap) {
		int[] map = new int[6];
		int height = signal.delta.getY();
		int spread = Math.abs(signal.delta.getX()) + Math.abs(signal.delta.getZ());
		int phase = Math.floorMod((int) Math.round(height * 1.15), 4);

		if (height < 11) {
			map[EnumFacing.UP.getIndex()] = 18;
			if (height >= 2 && spread < 4) {
				map[TURN[phase].getIndex()] = 3;
			}
		} else if (height < 17) {
			map[EnumFacing.UP.getIndex()] = spread < 3 ? 6 : 2;
			map[TURN[phase].getIndex()] = 12;
			map[TURN[(phase + 1) & 3].getIndex()] = 5;
		} else if (spread < 5) {
			map[TURN[phase].getIndex()] = 8;
			map[TURN[(phase + 1) & 3].getIndex()] = 4;
			map[EnumFacing.UP.getIndex()] = 1;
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
