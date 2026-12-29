package xueluoanping.dtbetterend.mushroom;

import com.ferreusveritas.dynamictrees.systems.mushroomlogic.MushroomShape;
import com.ferreusveritas.dynamictrees.systems.mushroomlogic.shapekits.MushroomShapeKit;
import com.ferreusveritas.dynamictrees.systems.mushroomlogic.shapekits.MushroomShapeKits;
import xueluoanping.dtbetterend.DTBetterEnd;

/**
 * Better End 三个巨型蘑菇的具名菌盖形状 Kit。
 */
public class BetterEndMushroomShapes {

	// 宽而平的菌盖，幼年时更接近圆顶
	public static final MushroomShapeKit AMARANITA = register(new BetterEndBellShape(DTBetterEnd.rl("amaranita"), 6, 0.75f, 2.0f, 0.15f, 0.1f));

	// 钟形：中心平缓、边缘下垂更多
	public static final MushroomShapeKit JELLYSHROOM = register(new BetterEndBellShape(DTBetterEnd.rl("jellyshroom"), 7, 0.75f, 2.0f, 0.25f, 0.1f));

	// 圆顶形：越靠近边缘垂得越深
	public static final MushroomShapeKit MOSSY_GLOWSHROOM = register(new BetterEndBellShape(DTBetterEnd.rl("mossy_glowshroom"), 8, 0.75f, 2.5f, 0.3f, 0.1f));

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
