package xueluoanping.dtbetterend.mushroom;

import com.ferreusveritas.dynamictrees.systems.mushroomlogic.MushroomShape;
import com.ferreusveritas.dynamictrees.systems.mushroomlogic.shapekits.MushroomShapeKit;
import com.ferreusveritas.dynamictrees.systems.mushroomlogic.shapekits.MushroomShapeKits;
import com.ferreusveritas.dynamictrees.systems.mushroomlogic.shapekits.ProfiledMushroomShape;
import net.minecraft.util.ResourceLocation;
import xueluoanping.dtbetterend.DTBetterEnd;

/**
 * Better End 三个巨型蘑菇的具名菌盖形状 Kit，参数与 1.21 版 Better End 附属的
 * {@code GiganticAmaranitaShape / JellyshroomShape / MossyGlowshroomShape} 逐项一致。
 */
public class BetterEndMushroomShapes {

	// 幼年时是圆顶，成年后变成宽而平的菌盖，最外两圈逐级下沉
	public static final MushroomShapeKit AMARANITA = register(new ProfiledMushroomShape(DTBetterEnd.rl("amaranita")) {
		@Override
		protected int getMaximumAge() {
			return 6;
		}

		@Override
		protected int depth(int radius, int age) {
			if (age < 4) {
				return Math.max(0, radius - 1);
			}
			return radius == age ? 2 : (radius > age / 2 ? 1 : 0);
		}

		@Override
		protected float ageingChance() {
			return 0.7f;
		}
	});

	// 宽而浅的伞面，边缘两圈轻微下垂
	public static final MushroomShapeKit JELLYSHROOM = register(new ProfiledMushroomShape(DTBetterEnd.rl("jellyshroom")) {
		@Override
		protected int getMaximumAge() {
			return 7;
		}

		@Override
		protected int depth(int radius, int age) {
			return radius >= age - 1 ? 2 : (radius >= age / 2 ? 1 : 0);
		}

		@Override
		protected float ageingChance() {
			return 0.82f;
		}
	});

	// 深喇叭形：靠近菌柄平缓，越往外下沉越快，形成十二瓣的外沿
	public static final MushroomShapeKit MOSSY_GLOWSHROOM = register(new ProfiledMushroomShape(DTBetterEnd.rl("mossy_glowshroom")) {
		@Override
		protected int getMaximumAge() {
			return 8;
		}

		@Override
		protected int depth(int radius, int age) {
			float ratio = radius / (float) Math.max(age, 1);
			return Math.round(ratio * ratio * 5.0f);
		}

		@Override
		protected float ageingChance() {
			return 0.9f;
		}
	});

	private static MushroomShapeKit register(MushroomShapeKit kit) {
		return MushroomShapeKits.register(kit);
	}

	/** 显式触发类初始化，在 preInit 阶段把三个具名 Kit 注册进 {@link MushroomShapeKits}。 */
	public static void init() {
	}

	public static MushroomShape amaranitaShape() {
		return new MushroomShape(AMARANITA.getDefaultConfiguration());
	}

	public static MushroomShape jellyshroomShape() {
		return new MushroomShape(JELLYSHROOM.getDefaultConfiguration());
	}

	public static MushroomShape mossyGlowshroomShape() {
		return new MushroomShape(MOSSY_GLOWSHROOM.getDefaultConfiguration());
	}

}
