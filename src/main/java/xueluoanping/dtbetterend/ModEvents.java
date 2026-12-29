package xueluoanping.dtbetterend;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import java.util.List;

/**
 * Removes the sapling drops from the attached Better End outer leaves / mushroom fur, matching the
 * 26.1.2 mod's AttachedLeafDropEvents, while keeping the block's own drops.
 */
public class ModEvents {

	private static Block lucerniaOuterLeaves;
	private static Block tenaneaOuterLeaves;
	private static Block mossyGlowshroomFur;
	private static Item lucerniaSapling;
	private static Item tenaneaSapling;
	private static Item mossyGlowshroomSapling;

	public static void register() {
		lucerniaOuterLeaves = Block.getBlockFromName("betterendforge:lucernia_outer_leaves");
		tenaneaOuterLeaves = Block.getBlockFromName("betterendforge:tenanea_outer_leaves");
		mossyGlowshroomFur = Block.getBlockFromName("betterendforge:mossy_glowshroom_fur");
		lucerniaSapling = Item.getByNameOrId("betterendforge:lucernia_sapling");
		tenaneaSapling = Item.getByNameOrId("betterendforge:tenanea_sapling");
		mossyGlowshroomSapling = Item.getByNameOrId("betterendforge:mossy_glowshroom_sapling");
		net.minecraftforge.common.MinecraftForge.EVENT_BUS.register(new ModEvents());
	}

	@SubscribeEvent(priority = EventPriority.HIGH)
	public void onHarvestDrops(BlockEvent.HarvestDropsEvent event) {
		IBlockState state = event.getState();
		Block block = state.getBlock();
		if (block == lucerniaOuterLeaves) {
			removeSapling(event.getDrops(), lucerniaSapling);
		} else if (block == tenaneaOuterLeaves) {
			removeSapling(event.getDrops(), tenaneaSapling);
		} else if (block == mossyGlowshroomFur) {
			removeSapling(event.getDrops(), mossyGlowshroomSapling);
		}
	}

	private static void removeSapling(List<ItemStack> drops, Item sapling) {
		if (sapling == null || sapling == Items.AIR) {
			return;
		}
		drops.removeIf(stack -> stack.getItem() == sapling);
	}

}
