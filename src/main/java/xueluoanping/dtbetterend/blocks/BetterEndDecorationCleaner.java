package xueluoanping.dtbetterend.blocks;

import com.ferreusveritas.dynamictrees.blocks.BlockBranch;
import com.ferreusveritas.dynamictrees.trees.Species;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

/**
 * 砍伐时清理 Better End 附属方块（外侧树叶、伞树薄膜、菌盖下方的菌褶/灯笼/绒毛）。
 * 动态菌盖本身由 {@link com.ferreusveritas.dynamictrees.blocks.BlockBranchMushroom} 的菌盖逻辑处理。
 */
public class BetterEndDecorationCleaner {

	private static final Map<String, String[]> DECORATIONS = new HashMap<>();
	private static final Set<String> OUTER_LEAVES = new HashSet<>();

	static {
		OUTER_LEAVES.add("betterendforge:lucernia_outer_leaves");
		OUTER_LEAVES.add("betterendforge:tenanea_outer_leaves");

		DECORATIONS.put("amaranita", new String[] {
			"betterendforge:amaranita_hymenophore", "betterendforge:amaranita_lantern", "betterendforge:amaranita_fur"
		});
		DECORATIONS.put("mossy_glowshroom", new String[] {
			"betterendforge:mossy_glowshroom_hymenophore", "betterendforge:mossy_glowshroom_fur"
		});
		DECORATIONS.put("umbrella_tree", new String[] {
			"betterendforge:umbrella_tree_membrane", "betterendforge:umbrella_tree_cluster"
		});
	}

	public static void clean(World world, BlockPos cutPos, Species species, List<BlockPos> endPoints, List<BlockBranch.BlockItemStack> drops) {
		if (world.isRemote || endPoints == null || endPoints.isEmpty() || drops == null) {
			return;
		}
		Random rand = world.rand;

		Set<Block> outerLeaves = resolve(OUTER_LEAVES);
		if (!outerLeaves.isEmpty()) {
			for (BlockPos end : endPoints) {
				cleanBox(world, cutPos, end.add(-5, -3, -5), end.add(5, 3, 5), outerLeaves, drops, rand, 0.25f);
			}
		}

		String path = species.getRegistryName() == null ? "" : species.getRegistryName().getPath();
		String[] decorationNames = DECORATIONS.get(path);
		if (decorationNames == null) {
			return;
		}
		Set<Block> decorations = new HashSet<>();
		for (String name : decorationNames) {
			Block block = Block.getBlockFromName(name);
			if (block != null && block != Blocks.AIR) {
				decorations.add(block);
			}
		}
		if (decorations.isEmpty()) {
			return;
		}

		BlockPos top = endPoints.get(0);
		for (BlockPos end : endPoints) {
			if (end.getY() > top.getY()) {
				top = end;
			}
		}
		int radius = 16;
		int down = 36;
		int up = 16;
		if ("amaranita".equals(path) || "mossy_glowshroom".equals(path)) {
			radius = 14;
			down = 36;
			up = 4;
		}
		cleanBox(world, cutPos, top.add(-radius, -down, -radius), top.add(radius, up, radius), decorations, drops, rand, 0.35f);
	}

	private static Set<Block> resolve(Set<String> names) {
		Set<Block> blocks = new HashSet<>();
		for (String name : names) {
			Block block = Block.getBlockFromName(name);
			if (block != null && block != Blocks.AIR) {
				blocks.add(block);
			}
		}
		return blocks;
	}

	private static void cleanBox(World world, BlockPos cutPos, BlockPos min, BlockPos max, Set<Block> blocks, List<BlockBranch.BlockItemStack> drops, Random rand, float dropChance) {
		BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
		for (int x = min.getX(); x <= max.getX(); x++) {
			for (int z = min.getZ(); z <= max.getZ(); z++) {
				for (int y = min.getY(); y <= max.getY(); y++) {
					pos.setPos(x, y, z);
					IBlockState state = world.getBlockState(pos);
					Block block = state.getBlock();
					if (!blocks.contains(block)) {
						continue;
					}
					world.setBlockState(pos, Blocks.AIR.getDefaultState(), 2);
					if (rand.nextFloat() < dropChance) {
						Item item = Item.getItemFromBlock(block);
						if (item != Items.AIR) {
							drops.add(new BlockBranch.BlockItemStack(new ItemStack(item), pos.subtract(cutPos)));
						}
					}
				}
			}
		}
	}

}
