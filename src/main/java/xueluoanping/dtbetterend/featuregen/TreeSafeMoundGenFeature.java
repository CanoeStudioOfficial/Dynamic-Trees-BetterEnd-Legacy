package xueluoanping.dtbetterend.featuregen;

import com.ferreusveritas.dynamictrees.api.TreeHelper;
import com.ferreusveritas.dynamictrees.blocks.BlockBranch;
import com.ferreusveritas.dynamictrees.blocks.BlockSurfaceRoot;
import com.ferreusveritas.dynamictrees.blocks.BlockTrunkShell;
import com.ferreusveritas.dynamictrees.systems.featuregen.FeatureGenMound;
import com.ferreusveritas.dynamictrees.trees.Species;
import com.ferreusveritas.dynamictrees.util.SafeChunkBounds;
import com.ferreusveritas.dynamictrees.worldgen.JoCode;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;

import java.util.List;

/**
 * Port of the 26.1.2 TreeSafeMoundGenFeature. Avoids raising or filling a mound when another tree is
 * already occupying the space.
 */
public class TreeSafeMoundGenFeature extends FeatureGenMound {

	public TreeSafeMoundGenFeature(int moundCutoffRadius) {
		super(moundCutoffRadius);
	}

	@Override
	public BlockPos preGeneration(World world, BlockPos rootPos, Species species, int radius, EnumFacing facing, SafeChunkBounds safeBounds, JoCode joCode) {
		for (BlockPos pos : BlockPos.getAllInBox(rootPos.add(-2, -3, -2), rootPos.add(2, 1, 2))) {
			if (isTreeStructure(world.getBlockState(pos))) {
				return rootPos;
			}
		}
		return super.preGeneration(world, rootPos, species, radius, facing, safeBounds, joCode);
	}

	@Override
	public boolean postGeneration(World world, BlockPos rootPos, Species species, Biome biome, int radius, List<BlockPos> endPoints, SafeChunkBounds safeBounds, IBlockState initialDirtState) {
		for (BlockPos pos : BlockPos.getAllInBox(rootPos.add(-1, -1, -1), rootPos.add(1, 0, 1))) {
			if (!pos.equals(rootPos) && isTreeStructure(world.getBlockState(pos))) {
				return false;
			}
		}
		return super.postGeneration(world, rootPos, species, biome, radius, endPoints, safeBounds, initialDirtState);
	}

	private static boolean isTreeStructure(IBlockState state) {
		Block block = state.getBlock();
		return block instanceof BlockBranch || block instanceof BlockTrunkShell || block instanceof BlockSurfaceRoot || TreeHelper.isRooty(state);
	}

}
