package xueluoanping.dtbetterend.featuregen;

import com.ferreusveritas.dynamictrees.api.IPostGenFeature;
import com.ferreusveritas.dynamictrees.api.IPostGrowFeature;
import com.ferreusveritas.dynamictrees.api.IPreGenFeature;
import com.ferreusveritas.dynamictrees.api.TreeHelper;
import com.ferreusveritas.dynamictrees.blocks.BlockBranch;
import com.ferreusveritas.dynamictrees.trees.Species;
import com.ferreusveritas.dynamictrees.util.SafeChunkBounds;
import com.ferreusveritas.dynamictrees.worldgen.JoCode;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.BlockPos.MutableBlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;

import java.util.List;

/**
 * Port of the 26.1.2 BaseTrunkClearanceGenFeature. Clears the base of the trunk during worldgen and
 * reconciles the trunk radius with the branches directly above it so the base never looks thinner than
 * the trunk.
 */
public class BaseTrunkClearanceGenFeature implements IPreGenFeature, IPostGenFeature, IPostGrowFeature {

	@Override
	public BlockPos preGeneration(World world, BlockPos rootPos, Species species, int radius, EnumFacing facing, SafeChunkBounds safeBounds, JoCode joCode) {
		if (safeBounds != SafeChunkBounds.ANY) {
			for (MutableBlockPos pos : BlockPos.getAllInBoxMutable(rootPos.add(-1, 1, -1), rootPos.add(1, 5, 1))) {
				if (world.getBlockState(pos).getBlock().isReplaceable(world, pos)) {
					world.setBlockToAir(pos);
				}
			}
		}
		return rootPos;
	}

	@Override
	public boolean postGeneration(World world, BlockPos rootPos, Species species, Biome biome, int radius, List<BlockPos> endPoints, SafeChunkBounds safeBounds, IBlockState initialDirtState) {
		return reconcileTrunk(world, rootPos.up(), radius);
	}

	@Override
	public boolean postGrow(World world, BlockPos rootPos, BlockPos treePos, Species species, int soilLife, boolean natural) {
		return reconcileTrunk(world, treePos, 0);
	}

	private static boolean reconcileTrunk(World world, BlockPos pos, int generatedRadius) {
		IBlockState base = world.getBlockState(pos);
		int baseRadius = TreeHelper.getRadius(world, pos);
		int upper = 0;
		for (int y = 0; y <= 4; y++) {
			upper = Math.max(upper, TreeHelper.getRadius(world, pos.up(y)));
		}
		int required = Math.max(generatedRadius, Math.max(baseRadius, upper));
		BlockBranch branch = TreeHelper.getBranch(base);
		if (required > baseRadius && branch != null) {
			branch.setRadius(world, pos, required, null);
			return true;
		}
		return false;
	}

}
