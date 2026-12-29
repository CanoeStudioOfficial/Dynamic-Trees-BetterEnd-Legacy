package xueluoanping.dtbetterend.blocks;

import com.ferreusveritas.dynamictrees.blocks.BlockBranchThick;
import com.ferreusveritas.dynamictrees.trees.Species;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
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
 * Thick branch that also removes the Better End decoration blocks (giant mushroom caps, umbrella tree
 * canopy, outer leaves) when the dynamic tree is felled.
 */
public class BetterEndBlockBranchThick extends BlockBranchThick {

	private static final Map<String, String[]> DECORATIONS = new HashMap<>();
	private static final Set<String> OUTER_LEAVES = new HashSet<>();

	static {
		OUTER_LEAVES.add("betterendforge:lucernia_outer_leaves");
		OUTER_LEAVES.add("betterendforge:tenanea_outer_leaves");

		DECORATIONS.put("amaranita", new String[] {
			"betterendforge:amaranita_cap", "betterendforge:amaranita_hymenophore",
			"betterendforge:amaranita_lantern", "betterendforge:amaranita_fur"
		});
		DECORATIONS.put("jellyshroom", new String[] {
			"betterendforge:jellyshroom_cap_purple"
		});
		DECORATIONS.put("mossy_glowshroom", new String[] {
			"betterendforge:mossy_glowshroom_cap", "betterendforge:mossy_glowshroom_hymenophore",
			"betterendforge:mossy_glowshroom_fur"
		});
		DECORATIONS.put("umbrella_tree", new String[] {
			"betterendforge:umbrella_tree_membrane", "betterendforge:umbrella_tree_cluster"
		});
	}

	public BetterEndBlockBranchThick(Material material, String name) {
		super(material, name);
		// Replace the default pair block with our subclass so that felling through either half is handled.
		BetterEndBlockBranchThick other = new BetterEndBlockBranchThick(material, name + "x", true);
		this.otherBlock = other;
		other.otherBlock = this;
		this.cacheBranchThickStates();
	}

	protected BetterEndBlockBranchThick(Material material, String name, boolean extended) {
		super(material, name, extended);
	}

	@Override
	protected void destroyLeaves(World world, BlockPos cutPos, Species species, List<BlockPos> endPoints, Map<BlockPos, IBlockState> destroyedLeaves, List<BlockItemStack> drops) {
		super.destroyLeaves(world, cutPos, species, endPoints, destroyedLeaves, drops);
		if (world.isRemote || endPoints.isEmpty() || drops == null) {
			return;
		}
		Random rand = world.rand;

		// Outer leaves attached to the dynamic leaves of lucernia / tenanea.
		Set<Block> outerLeaves = resolve(OUTER_LEAVES);
		if (!outerLeaves.isEmpty()) {
			for (BlockPos end : endPoints) {
				cleanBox(world, cutPos, end.add(-5, -3, -5), end.add(5, 3, 5), outerLeaves, drops, rand, 0.25f);
			}
		}

		// Real decoration blocks placed by gen features (mushroom caps, umbrella tree canopy).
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
		if ("jellyshroom".equals(path)) {
			radius = 12;
			down = 8;
			up = 4;
		} else if ("amaranita".equals(path) || "mossy_glowshroom".equals(path)) {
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

	private void cleanBox(World world, BlockPos cutPos, BlockPos min, BlockPos max, Set<Block> blocks, List<BlockItemStack> drops, Random rand, float dropChance) {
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
							drops.add(new BlockItemStack(new ItemStack(item), pos.subtract(cutPos)));
						}
					}
				}
			}
		}
	}
}
