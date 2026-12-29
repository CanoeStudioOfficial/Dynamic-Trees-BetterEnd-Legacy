package xueluoanping.dtbetterend;

import com.ferreusveritas.dynamictrees.systems.DirtHelper;
import net.minecraft.block.Block;

public class ModSoils {

	public static final String MOSS_OR_DUST = "moss_or_dust";
	public static final String SHADOW_GRASS = "shadow_grass";
	public static final String RUTISCUS = "rutiscus";
	public static final String PINK_MOSS = "pink_moss";
	public static final String CHORUS_NYLIUM = "chorus_nylium";
	public static final String AMBER_MOSS = "dtbe_amber_moss";
	public static final String END_MOSS = "dtbe_end_moss";
	public static final String FOGGY_SOIL = "dtbe_foggy_soil";
	public static final String JUNGLE_MOSS = "jungle_moss";
	public static final String SANGNUM = "dtbe_sangnum";

	public static void createAdjectives() {
		create(MOSS_OR_DUST);
		create(SHADOW_GRASS);
		create(RUTISCUS);
		create(PINK_MOSS);
		create(CHORUS_NYLIUM);
		create(AMBER_MOSS);
		create(END_MOSS);
		create(FOGGY_SOIL);
		create(JUNGLE_MOSS);
		create(SANGNUM);
	}

	private static void create(String name) {
		if (DirtHelper.getSoilFlags(name) == 0) {
			DirtHelper.createNewAdjective(name);
		}
	}

	public static void registerSoils() {
		register("betterendforge:end_moss", MOSS_OR_DUST, END_MOSS, FOGGY_SOIL);
		register("betterendforge:endstone_dust", MOSS_OR_DUST);
		register("betterendforge:shadow_grass", SHADOW_GRASS);
		register("betterendforge:rutiscus", RUTISCUS);
		register("betterendforge:pink_moss", PINK_MOSS);
		register("betterendforge:chorus_nylium", CHORUS_NYLIUM);
		register("betterendforge:amber_moss", AMBER_MOSS);
		register("betterendforge:jungle_moss", JUNGLE_MOSS);
		register("betterendforge:sangnum", SANGNUM);
	}

	private static void register(String blockName, String... adjectives) {
		Block block = Block.getBlockFromName(blockName);
		if (block == null) {
			DTBetterEnd.LOGGER.warn("Could not find soil block {}", blockName);
			return;
		}
		for (String adjective : adjectives) {
			DirtHelper.registerSoil(block, adjective);
		}
	}

}
