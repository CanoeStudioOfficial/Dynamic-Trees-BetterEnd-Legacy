package xueluoanping.dtbetterend.family;

import com.ferreusveritas.dynamictrees.api.treedata.ILeavesProperties;
import com.ferreusveritas.dynamictrees.blocks.BlockBranch;
import com.ferreusveritas.dynamictrees.blocks.BlockBranchThick;
import com.ferreusveritas.dynamictrees.blocks.LeavesProperties;
import com.ferreusveritas.dynamictrees.trees.TreeFamily;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import xueluoanping.dtbetterend.DTBetterEnd;
import xueluoanping.dtbetterend.blocks.BetterEndBlockBranchThick;

/**
 * Tree family for the Better End giant mushrooms. Dynamic Trees 0.13.6 has no dynamic cap system, so
 * the stem is a regular thick dynamic trunk and the cap is placed by a gen feature.
 */
public abstract class BetterEndMushroomFamily extends TreeFamily {

	private final String logBlockName;

	public BetterEndMushroomFamily(String name, String logBlockName) {
		super(DTBetterEnd.rl(name));
		this.logBlockName = logBlockName;
		setPrimitiveLog(Blocks.AIR.getDefaultState(), ItemStack.EMPTY);
		setStick(ItemStack.EMPTY);
	}

	@Override
	public BlockBranch createBranch() {
		return new BetterEndBlockBranchThick(Material.WOOD, DTBetterEnd.MODID + ":" + getName().getPath() + "_branch");
	}

	@Override
	public boolean isThick() {
		return true;
	}

	@Override
	public int getMaxSignalDepth() {
		return maxSignalDepth();
	}

	protected abstract int maxSignalDepth();

	@Override
	public ILeavesProperties getCommonLeaves() {
		return LeavesProperties.NULLPROPERTIES;
	}

	public void resolvePrimitives() {
		IBlockState log = state(logBlockName);
		if (log.getBlock() != Blocks.AIR) {
			setPrimitiveLog(log, new ItemStack(log.getBlock()));
		}
	}

	private static IBlockState state(String name) {
		Block block = Block.getBlockFromName(name);
		if (block == null) {
			DTBetterEnd.LOGGER.warn("Could not find block {}", name);
			return Blocks.AIR.getDefaultState();
		}
		return block.getDefaultState();
	}

}
