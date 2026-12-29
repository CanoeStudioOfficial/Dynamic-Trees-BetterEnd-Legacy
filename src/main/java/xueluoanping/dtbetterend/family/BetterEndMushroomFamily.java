package xueluoanping.dtbetterend.family;

import com.ferreusveritas.dynamictrees.api.treedata.ILeavesProperties;
import com.ferreusveritas.dynamictrees.blocks.BlockBranch;
import com.ferreusveritas.dynamictrees.blocks.CapProperties;
import com.ferreusveritas.dynamictrees.blocks.LeavesProperties;
import com.ferreusveritas.dynamictrees.trees.SpeciesMushroom;
import com.ferreusveritas.dynamictrees.trees.TreeFamily;
import com.ferreusveritas.dynamictrees.util.BranchDestructionData;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import xueluoanping.dtbetterend.DTBetterEnd;
import xueluoanping.dtbetterend.blocks.BetterEndBlockBranchMushroom;
import xueluoanping.dtbetterend.mushroom.BetterEndCapProperties;

import java.util.HashMap;
import java.util.List;

/**
 * Tree family for the Better End giant mushrooms. The stem is a mushroom dynamic trunk and the cap uses
 * the Dynamic Trees dynamic cap system, so it expands while the tree grows and collapses as one piece
 * when the tree is felled.
 */
public abstract class BetterEndMushroomFamily extends TreeFamily {

	private final String logBlockName;
	private final CapProperties capProperties;
	private boolean capPropertiesReady;

	public BetterEndMushroomFamily(String name, String logBlockName, String primitiveCapBlockName, String mushroomBlockName) {
		super(DTBetterEnd.rl(name));
		this.logBlockName = logBlockName;
		setPrimitiveLog(Blocks.AIR.getDefaultState(), ItemStack.EMPTY);
		setStick(ItemStack.EMPTY);
		this.capProperties = new BetterEndCapProperties(name, primitiveCapBlockName, mushroomBlockName).setFamily(this);
		// TreeFamily 的构造器会先调用一次 createSpecies()，那时菌盖属性还不存在，需要重新创建物种
		this.capPropertiesReady = true;
		createSpecies();
	}

	public CapProperties getCapProperties() {
		return capProperties;
	}

	protected boolean isCapPropertiesReady() {
		return capPropertiesReady;
	}

	@Override
	public BlockBranch createBranch() {
		return new BetterEndBlockBranchMushroom(Material.WOOD, DTBetterEnd.MODID + ":" + getName().getPath() + "_branch");
	}

	@Override
	public boolean isThick() {
		return true;
	}

	// 与 1.21 版 HugeMushroomFamily 一致：末梢半径 2、次级半径 3。这个值决定生长/世界生成时
	// 菌盖在哪个半径触发，以及 NodeMushroomInflator 的推算年龄。
	@Override
	public float getPrimaryThickness() {
		return 2.0f;
	}

	@Override
	public float getSecondaryThickness() {
		return 3.0f;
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

	@Override
	public List<Block> getRegisterableBlocks(List<Block> blockList) {
		super.getRegisterableBlocks(blockList);
		blockList.addAll(capProperties.getRegisterableBlocks());
		return blockList;
	}

	@Override
	public List<Item> getRegisterableItems(List<Item> itemList) {
		super.getRegisterableItems(itemList);
		itemList.add(new ItemBlock(capProperties.getDynamicCapBlock()).setRegistryName(capProperties.getDynamicCapBlock().getRegistryName()));
		itemList.add(new ItemBlock(capProperties.getDynamicCapCenterBlock()).setRegistryName(capProperties.getDynamicCapCenterBlock().getRegistryName()));
		return itemList;
	}

	@Override
	public HashMap<BlockPos, IBlockState> getFellingLeavesClusters(BranchDestructionData destructionData) {
		if (!(destructionData.species instanceof SpeciesMushroom)) {
			return null;
		}

		SpeciesMushroom species = (SpeciesMushroom) destructionData.species;
		CapProperties caps = species.getCapProperties();
		HashMap<BlockPos, IBlockState> map = new HashMap<>();

		for (int i = 0; i < destructionData.getNumLeaves(); i++) {
			if (!destructionData.isMushroomCap(i)) {
				continue;
			}

			IBlockState state;
			if (destructionData.isMushroomCapCenter(i)) {
				state = caps.getDynamicCapState(true, destructionData.getMushroomCapAge(i));
			} else {
				state = caps.getDynamicCapState(destructionData.getMushroomCapDistance(i), destructionData.getMushroomCapDirections(i));
			}
			map.put(destructionData.getLeavesRelPos(i), state);
		}

		return map.isEmpty() ? null : map;
	}

}
