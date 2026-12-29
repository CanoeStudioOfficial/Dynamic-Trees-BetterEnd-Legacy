package xueluoanping.dtbetterend.drops;

import com.ferreusveritas.dynamictrees.systems.dropcreators.DropCreator;
import com.ferreusveritas.dynamictrees.trees.Species;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import xueluoanping.dtbetterend.DTBetterEnd;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * Makes the dynamic leaves of the Better End species drop their Better End leaf block and sapling
 * when the leaves are broken or destroyed together with a felled tree.
 */
public class DropCreatorBetterEndLeaves extends DropCreator {

	private static final Map<String, String> SAPLING_ITEMS = new HashMap<>();
	private static final Map<String, ItemStack> SAPLING_CACHE = new HashMap<>();

	static {
		SAPLING_ITEMS.put("dragon_tree", "betterendforge:dragon_tree_sapling");
		SAPLING_ITEMS.put("lacugrove", "betterendforge:lacugrove_sapling");
		SAPLING_ITEMS.put("lucernia", "betterendforge:lucernia_sapling");
		SAPLING_ITEMS.put("pythadendron", "betterendforge:pythadendron_sapling");
		SAPLING_ITEMS.put("tenanea", "betterendforge:tenanea_sapling");
		SAPLING_ITEMS.put("helix_tree", "betterendforge:helix_tree_sapling");
		SAPLING_ITEMS.put("umbrella_tree", "betterendforge:umbrella_tree_sapling");
		SAPLING_ITEMS.put("neon_cactus", "betterendforge:neon_cactus");
		SAPLING_ITEMS.put("amaranita", "betterendforge:small_amaranita_mushroom");
		SAPLING_ITEMS.put("jellyshroom", "betterendforge:small_jellyshroom");
		SAPLING_ITEMS.put("mossy_glowshroom", "betterendforge:mossy_glowshroom_sapling");
	}

	public DropCreatorBetterEndLeaves(ResourceLocation name) {
		super(name);
	}

	private static boolean isOurSpecies(Species species) {
		ResourceLocation name = species == null ? null : species.getRegistryName();
		return name != null && DTBetterEnd.MODID.equals(name.getNamespace());
	}

	private static ItemStack getSapling(Species species) {
		String itemName = SAPLING_ITEMS.get(species.getRegistryName().getPath());
		if (itemName == null) {
			return ItemStack.EMPTY;
		}
		ItemStack cached = SAPLING_CACHE.get(itemName);
		if (cached == null) {
			Item item = Item.getByNameOrId(itemName);
			cached = item == null || item == Items.AIR ? ItemStack.EMPTY : new ItemStack(item);
			SAPLING_CACHE.put(itemName, cached);
		}
		return cached;
	}

	private static void addLeafDrops(Species species, Random rand, List<ItemStack> list, float leafChance, float saplingChance) {
		if (!isOurSpecies(species) || list == null) {
			return;
		}
		ItemStack leafStack = species.getLeavesProperties().getPrimitiveLeavesItemStack();
		if (leafStack != null && !leafStack.isEmpty() && rand.nextFloat() < leafChance) {
			list.add(leafStack.copy());
		}
		ItemStack sapling = getSapling(species);
		if (!sapling.isEmpty() && rand.nextFloat() < saplingChance) {
			list.add(sapling.copy());
		}
	}

	@Override
	public List<ItemStack> getLeavesDrop(IBlockAccess access, Species species, BlockPos pos, Random rand, List<ItemStack> list, int fortune) {
		addLeafDrops(species, rand, list, 0.35f, 0.06f);
		return list;
	}

	@Override
	public List<ItemStack> getHarvestDrop(World world, Species species, BlockPos pos, Random rand, List<ItemStack> list, int fortune, int seq) {
		addLeafDrops(species, rand, list, 0.2f, 0.03f);
		return list;
	}
}
