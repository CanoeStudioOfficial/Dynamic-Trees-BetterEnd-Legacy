package xueluoanping.dtbetterend;

import mod.beethoven92.betterendforge.common.init.ModConfiguredFeatures;
import mod.beethoven92.betterendforge.common.world.moderngen.decorator.ConfiguredFeature;
import mod.beethoven92.betterendforge.common.world.moderngen.decorator.EndDecorator;
import net.minecraft.world.biome.Biome;

import java.util.Arrays;
import java.util.List;

/**
 * Removes the Better End tree features from the biomes handled by Dynamic Trees so that only the
 * dynamic versions generate. This mirrors the 26.1.2 addon's feature_cancellers.json.
 * The static bushes (BushWithOuterFeature / BushFeature) are cancelled as well: they are made of
 * ordinary lucernia/pythadendron/dragon tree leaves on a single bark stem, so they look like small
 * trees whose leaves never fall when the stem is broken.
 */
public class ModFeatureCanceller {

	public static void cancel() {
		List<ConfiguredFeature<?, ?>> features = Arrays.asList(
			ModConfiguredFeatures.DRAGON_TREE,
			ModConfiguredFeatures.LACUGROVE,
			ModConfiguredFeatures.LUCERNIA,
			ModConfiguredFeatures.LUCERNIA_BUSH,
			ModConfiguredFeatures.LUCERNIA_BUSH_RARE,
			ModConfiguredFeatures.PYTHADENDRON,
			ModConfiguredFeatures.PYTHADENDRON_BUSH,
			ModConfiguredFeatures.TENANEA,
			ModConfiguredFeatures.TENANEA_BUSH,
			ModConfiguredFeatures.DRAGON_TREE_BUSH,
			ModConfiguredFeatures.HELIX_TREE,
			ModConfiguredFeatures.DRAGON_HELIX_TREE,
			ModConfiguredFeatures.UMBRELLA_TREE,
			ModConfiguredFeatures.MOSSY_GLOWSHROOM,
			ModConfiguredFeatures.JELLYSHROOM,
			ModConfiguredFeatures.GIGANTIC_AMARANITA,
			ModConfiguredFeatures.LARGE_AMARANITA,
			ModConfiguredFeatures.NEON_CACTUS
		);

		for (Biome biome : Biome.REGISTRY) {
			if (biome != null && biome.decorator instanceof EndDecorator) {
				EndDecorator decorator = (EndDecorator) biome.decorator;
				for (List<ConfiguredFeature<?, ?>> stage : decorator.list) {
					stage.removeAll(features);
				}
			}
		}
	}

}
