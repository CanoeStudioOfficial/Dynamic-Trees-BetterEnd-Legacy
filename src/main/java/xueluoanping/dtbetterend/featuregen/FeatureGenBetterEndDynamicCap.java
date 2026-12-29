package xueluoanping.dtbetterend.featuregen;

import com.ferreusveritas.dynamictrees.api.IPostGenFeature;
import com.ferreusveritas.dynamictrees.api.TreeHelper;
import com.ferreusveritas.dynamictrees.blocks.CapProperties;
import com.ferreusveritas.dynamictrees.trees.Species;
import com.ferreusveritas.dynamictrees.trees.SpeciesMushroom;
import com.ferreusveritas.dynamictrees.util.SafeChunkBounds;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;

import java.util.List;

/**
 * 世界生成时在树干顶端铺设动态菌盖（菌盖中心 + 菌环），之后菌盖会随生长信号继续扩张。
 */
public class FeatureGenBetterEndDynamicCap implements IPostGenFeature {

	@Override
	public boolean postGeneration(World world, BlockPos rootPos, Species species, Biome biome, int radius, List<BlockPos> endPoints, SafeChunkBounds safeBounds, IBlockState initialDirtState) {
		if (!(species instanceof SpeciesMushroom) || endPoints.isEmpty()) {
			return false;
		}

		SpeciesMushroom mushroom = (SpeciesMushroom) species;
		CapProperties caps = mushroom.getCapProperties();
		if (caps.getDynamicCapCenterBlock() == null) {
			return false;
		}

		BlockPos topEnd = null;
		int bestY = Integer.MIN_VALUE;
		for (BlockPos endPoint : endPoints) {
			if (endPoint.getY() > bestY) {
				bestY = endPoint.getY();
				topEnd = endPoint;
			}
		}
		if (topEnd == null) {
			return false;
		}

		int trunkRadius = TreeHelper.getRadius(world, topEnd);
		int age = MathHelper.clamp(trunkRadius + 2, 3, mushroom.getMushroomShape().getMaxCapAge());
		BlockPos center = topEnd.up();
		world.setBlockState(center, caps.getDynamicCapState(true, age), 2);
		mushroom.getMushroomShape().generateMushroomCap(world, center, mushroom, age);
		return true;
	}

}
