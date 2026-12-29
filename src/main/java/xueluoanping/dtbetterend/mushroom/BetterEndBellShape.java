package xueluoanping.dtbetterend.mushroom;

import com.ferreusveritas.dynamictrees.systems.mushroomlogic.MushroomShapeConfiguration;
import com.ferreusveritas.dynamictrees.systems.mushroomlogic.shapekits.BellShape;
import net.minecraft.util.ResourceLocation;

/**
 * Better End 的钟形/曲线菌盖 Kit：在通用 {@link BellShape} 基础上把每个物种的默认参数固化下来，
 * 这样物种只需引用具名 Kit，参数也可以在 Java 侧继续用 {@code configuration.with(...)} 覆盖。
 */
public class BetterEndBellShape extends BellShape {

	private final int maxCapAge;
	private final float chanceToAge;
	private final float minAgeCurveFactor;
	private final float maxAgeCurveFactor;
	private final float curveFactorVariation;

	public BetterEndBellShape(ResourceLocation registryName, int maxCapAge, float chanceToAge, float minAgeCurveFactor, float maxAgeCurveFactor, float curveFactorVariation) {
		super(registryName);
		this.maxCapAge = maxCapAge;
		this.chanceToAge = chanceToAge;
		this.minAgeCurveFactor = minAgeCurveFactor;
		this.maxAgeCurveFactor = maxAgeCurveFactor;
		this.curveFactorVariation = curveFactorVariation;
	}

	@Override
	protected MushroomShapeConfiguration createDefaultConfiguration() {
		return super.createDefaultConfiguration()
			.with(MAX_CAP_AGE, maxCapAge)
			.with(CHANCE_TO_AGE, chanceToAge)
			.with(MIN_AGE_CURVE_FACTOR, minAgeCurveFactor)
			.with(MAX_AGE_CURVE_FACTOR, maxAgeCurveFactor)
			.with(CURVE_FACTOR_VARIATION, curveFactorVariation);
	}

}
