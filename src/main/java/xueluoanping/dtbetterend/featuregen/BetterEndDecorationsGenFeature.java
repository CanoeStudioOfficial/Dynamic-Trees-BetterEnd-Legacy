package xueluoanping.dtbetterend.featuregen;

import com.ferreusveritas.dynamictrees.api.IPostGenFeature;
import com.ferreusveritas.dynamictrees.trees.Species;
import com.ferreusveritas.dynamictrees.util.SafeChunkBounds;
import mod.beethoven92.betterendforge.common.block.template.FurBlock;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Port of the 26.1.2 BetterEndDecorationsGenFeature for the giant Better End mushrooms. Places the
 * hanging hymenophore/lantern and fur decorations underneath generated caps.
 */
public class BetterEndDecorationsGenFeature implements IPostGenFeature {

	private final boolean mossyStyle;
	private final String targetBlockName;
	private final String targetCenterBlockName;
	private final String undersideBlockName;
	private final String hangingBlockName;
	private final String secondaryBlockName;
	private final int maxCount;
	private final int maxHeight;

	public BetterEndDecorationsGenFeature(boolean mossyStyle, String targetBlockName, String targetCenterBlockName,
										  String undersideBlockName, String hangingBlockName,
										  String secondaryBlockName, int maxCount, int maxHeight) {
		this.mossyStyle = mossyStyle;
		this.targetBlockName = targetBlockName;
		this.targetCenterBlockName = targetCenterBlockName;
		this.undersideBlockName = undersideBlockName;
		this.hangingBlockName = hangingBlockName;
		this.secondaryBlockName = secondaryBlockName;
		this.maxCount = maxCount;
		this.maxHeight = maxHeight;
	}

	@Override
	public boolean postGeneration(World world, BlockPos rootPos, Species species, Biome biome, int radius, List<BlockPos> endPoints, SafeChunkBounds safeBounds, IBlockState initialDirtState) {
		Block target = Block.getBlockFromName(targetBlockName);
		Block targetCenter = Block.getBlockFromName(targetCenterBlockName);
		Block underside = Block.getBlockFromName(undersideBlockName);
		Block hanging = Block.getBlockFromName(hangingBlockName);
		Block secondary = Block.getBlockFromName(secondaryBlockName);
		if (target == null && targetCenter == null) {
			return false;
		}
		if (hanging == null && underside == null) {
			return false;
		}
		if (mossyStyle) {
			return placeMossyDetails(world, rootPos, radius, target, targetCenter, hanging, secondary);
		}
		return placeAmaranitaDetails(world, rootPos, radius, target, targetCenter, underside, hanging, secondary);
	}

	private boolean placeMossyDetails(World world, BlockPos rootPos, int radius, Block target, Block targetCenter, Block hymenophore, Block fur) {
		if (hymenophore == null) {
			return false;
		}
		int placed = 0;
		Random rand = world.rand;
		for (BlockPos pos : findUndersideCandidates(world, rootPos, radius, 3, target, targetCenter)) {
			if (placed >= maxCount) {
				break;
			}
			BlockPos below = pos.down();
			if (world.isAirBlock(below)) {
				world.setBlockState(below, hymenophore.getDefaultState(), 2);
				placed++;
				placeFurAround(world, below, fur, 0.45F, rand);
			}
		}
		return placed > 0;
	}

	private boolean placeAmaranitaDetails(World world, BlockPos rootPos, int radius, Block target, Block targetCenter, Block hymenophore, Block lantern, Block fur) {
		int placed = 0;
		Random rand = world.rand;
		for (BlockPos pos : findUndersideCandidates(world, rootPos, radius, 2, target, targetCenter)) {
			if (placed >= maxCount && hymenophore == null) {
				break;
			}
			BlockPos underside = pos.down();
			if (hymenophore != null && world.isAirBlock(underside)) {
				world.setBlockState(underside, hymenophore.getDefaultState(), 2);
			}
			if (placed >= maxCount || lantern == null || rand.nextFloat() > 0.55F) {
				continue;
			}
			BlockPos cursor = hymenophore == null ? underside : underside.down();
			int length = 1 + rand.nextInt(2);
			for (int index = 0; index < length && world.isAirBlock(cursor); index++) {
				world.setBlockState(cursor, lantern.getDefaultState(), 2);
				cursor = cursor.down();
				placed++;
			}
			if (fur != null && world.isAirBlock(cursor)) {
				world.setBlockState(cursor, withFacing(fur.getDefaultState(), EnumFacing.DOWN), 2);
			}
		}
		return placed > 0;
	}

	private List<BlockPos> findUndersideCandidates(World world, BlockPos rootPos, int radius, int minHeight, Block target, Block targetCenter) {
		List<BlockPos> candidates = new ArrayList<>();
		int horizontalRange = MathHelper.clamp(radius + 8, 10, 24);
		for (int y = minHeight; y <= maxHeight; y++) {
			for (int x = -horizontalRange; x <= horizontalRange; x++) {
				for (int z = -horizontalRange; z <= horizontalRange; z++) {
					BlockPos pos = rootPos.add(x, y, z);
					IBlockState state = world.getBlockState(pos);
					if ((state.getBlock() == target || state.getBlock() == targetCenter) && world.isAirBlock(pos.down())) {
						candidates.add(pos.toImmutable());
					}
				}
			}
		}
		return candidates;
	}

	private void placeFurAround(World world, BlockPos base, Block fur, float chance, Random rand) {
		if (fur == null) {
			return;
		}
		for (EnumFacing direction : EnumFacing.VALUES) {
			if (rand.nextFloat() > chance) {
				continue;
			}
			BlockPos pos = base.offset(direction);
			if (world.isAirBlock(pos)) {
				world.setBlockState(pos, withFacing(fur.getDefaultState(), direction), 2);
			}
		}
	}

	private static IBlockState withFacing(IBlockState state, EnumFacing facing) {
		if (state.getBlock() instanceof FurBlock && state.getPropertyKeys().contains(FurBlock.FACING)) {
			return state.withProperty(FurBlock.FACING, facing);
		}
		return state;
	}

}
