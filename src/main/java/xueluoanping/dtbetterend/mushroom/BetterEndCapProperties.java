package xueluoanping.dtbetterend.mushroom;

import com.ferreusveritas.dynamictrees.blocks.BlockDynamicCap;
import com.ferreusveritas.dynamictrees.blocks.CapProperties;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import xueluoanping.dtbetterend.DTBetterEnd;

/**
 * Better End 巨型蘑菇的菌盖属性。动态菌盖方块在 dtbetterend 的 preInit 阶段就要创建，而此时的
 * betterendforge 方块（原版菌盖方块、小蘑菇）还没有进注册表，所以这里把它们的解析推迟到第一次使用。
 */
public class BetterEndCapProperties extends CapProperties {

	private final String primitiveCapBlockName;
	private final String mushroomBlockName;
	private IBlockState primitiveCapState;
	private Item mushroomItem = Items.AIR;

	public BetterEndCapProperties(String name, String primitiveCapBlockName, String mushroomBlockName) {
		super(DTBetterEnd.rl(name), Blocks.AIR.getDefaultState(), Items.AIR);
		this.primitiveCapBlockName = primitiveCapBlockName;
		this.mushroomBlockName = mushroomBlockName;
	}

	@Override
	protected BlockDynamicCap createDynamicCapBlock(String name) {
		return new StableDynamicCapBlock(this, name);
	}

	private void resolve() {
		if (primitiveCapState != null) {
			return;
		}

		Block capBlock = Block.getBlockFromName(primitiveCapBlockName);
		if (capBlock == null) {
			DTBetterEnd.LOGGER.warn("Could not find Better End cap block {}", primitiveCapBlockName);
			primitiveCapState = Blocks.AIR.getDefaultState();
		} else {
			primitiveCapState = capBlock.getDefaultState();
		}

		Block mushroomBlock = Block.getBlockFromName(mushroomBlockName);
		Item item = mushroomBlock == null ? null : Item.getItemFromBlock(mushroomBlock);
		if (item == null) {
			DTBetterEnd.LOGGER.warn("Could not find Better End mushroom block {}", mushroomBlockName);
		}
		mushroomItem = item == null ? Items.AIR : item;
	}

	@Override
	public IBlockState getPrimitiveCap() {
		resolve();
		return primitiveCapState;
	}

	@Override
	public ItemStack getPrimitiveCapItemStack() {
		resolve();
		Block block = primitiveCapState.getBlock();
		return block == Blocks.AIR ? ItemStack.EMPTY : new ItemStack(block, 1, block.damageDropped(primitiveCapState));
	}

	@Override
	public ItemStack getMushroomItemStack(int count) {
		resolve();
		return mushroomItem == Items.AIR ? ItemStack.EMPTY : new ItemStack(mushroomItem, count);
	}

	@Override
	public boolean isRed() {
		return false;
	}

}
