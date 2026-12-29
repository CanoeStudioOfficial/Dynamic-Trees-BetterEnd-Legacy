package xueluoanping.dtbetterend;

import com.canoestudio.retrofuturecore.compat.DynamicTrees;
import com.ferreusveritas.dynamictrees.api.TreeRegistry;
import com.ferreusveritas.dynamictrees.api.cells.ICellKit;
import com.ferreusveritas.dynamictrees.blocks.LeavesPaging;
import mod.beethoven92.betterendforge.common.block.template.FurBlock;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import xueluoanping.dtbetterend.leaves.BetterEndLeavesProperties;

import java.util.HashMap;
import java.util.Map;

public class ModLeavesProperties {

	private static final Map<String, BetterEndLeavesProperties> MAP = new HashMap<>();

	public static BetterEndLeavesProperties DRAGON_TREE;
	public static BetterEndLeavesProperties DRAGON_HELIX_TREE;
	public static BetterEndLeavesProperties LACUGROVE;
	public static BetterEndLeavesProperties LUCERNIA;
	public static BetterEndLeavesProperties PYTHADENDRON;
	public static BetterEndLeavesProperties TENANEA;
	public static BetterEndLeavesProperties HELIX_TREE;
	public static BetterEndLeavesProperties UMBRELLA_TREE;

	public static void create() {
		ICellKit deciduous = TreeRegistry.findCellKit(new ResourceLocation("dynamictrees", "deciduous"));
		ICellKit darkOak = TreeRegistry.findCellKit(new ResourceLocation("dynamictrees", "darkoak"));
		ICellKit conifer = TreeRegistry.findCellKit(new ResourceLocation("dynamictrees", "conifer"));

		// The smother values are the 1.20 ones; the hydration thresholds that go with them come from RetroFutureCore.
		DRAGON_TREE = register("dragon_tree", new BetterEndLeavesProperties(deciduous, 0, 4, false));
		DRAGON_HELIX_TREE = register("dragon_helix_tree", new BetterEndLeavesProperties(darkOak, 0, 4, true));
		LACUGROVE = register("lacugrove", new BetterEndLeavesProperties(darkOak, 0, 10, false));
		LUCERNIA = register("lucernia", new BetterEndLeavesProperties(darkOak, 0, 4, true));
		PYTHADENDRON = register("pythadendron", new BetterEndLeavesProperties(deciduous, 0, 4, false));
		TENANEA = register("tenanea", new BetterEndLeavesProperties(darkOak, 0, 4, true));
		HELIX_TREE = register("helix_tree", new BetterEndLeavesProperties(conifer, 0, 4, false));
		UMBRELLA_TREE = register("umbrella_tree", new BetterEndLeavesProperties(darkOak, 0, 4, false));

		LeavesPaging.buildAllForMod(DTBetterEnd.MODID,
			"dragon_tree", DRAGON_TREE,
			"dragon_helix_tree", DRAGON_HELIX_TREE,
			"lacugrove", LACUGROVE,
			"lucernia", LUCERNIA,
			"pythadendron", PYTHADENDRON,
			"tenanea", TENANEA,
			"helix_tree", HELIX_TREE,
			"umbrella_tree", UMBRELLA_TREE
		);
	}

	private static BetterEndLeavesProperties register(String name, BetterEndLeavesProperties properties) {
		MAP.put(name, properties);
		return properties;
	}

	public static BetterEndLeavesProperties forFamily(String name) {
		return MAP.get(name);
	}

	public static void resolvePrimitives() {
		DRAGON_TREE.setPrimitiveLeaves(state("betterendforge:dragon_tree_leaves"));
		DRAGON_HELIX_TREE.setPrimitiveLeaves(state("betterendforge:lucernia_leaves"));
		LACUGROVE.setPrimitiveLeaves(state("betterendforge:lacugrove_leaves"));
		LUCERNIA.setPrimitiveLeaves(state("betterendforge:lucernia_leaves"));
		PYTHADENDRON.setPrimitiveLeaves(state("betterendforge:pythadendron_leaves"));
		TENANEA.setPrimitiveLeaves(state("betterendforge:tenanea_leaves"));
		HELIX_TREE.setPrimitiveLeaves(state("betterendforge:helix_tree_leaves"));
		UMBRELLA_TREE.setPrimitiveLeaves(state("betterendforge:umbrella_tree_membrane"));

		// The outer leaves are placed by RetroFutureCore's hydration rule, so it needs to know their states per side.
		registerOuter("betterendforge:lucernia_outer_leaves");
		registerOuter("betterendforge:tenanea_outer_leaves");
	}

	private static void registerOuter(String name) {
		Block block = block(name);
		if (block == null) {
			return;
		}
		DynamicTrees.outerLeaves(block, dir -> stateWithFacing(block, dir));
	}

	private static IBlockState stateWithFacing(Block block, EnumFacing dir) {
		IBlockState state = block.getDefaultState();
		return state.getPropertyKeys().contains(FurBlock.FACING) ? state.withProperty(FurBlock.FACING, dir) : state;
	}

	private static Block block(String name) {
		Block block = Block.getBlockFromName(name);
		if (block == null) {
			DTBetterEnd.LOGGER.warn("Could not find block {}", name);
		}
		return block;
	}

	private static IBlockState state(String name) {
		Block block = block(name);
		return block == null ? net.minecraft.init.Blocks.AIR.getDefaultState() : block.getDefaultState();
	}

}
