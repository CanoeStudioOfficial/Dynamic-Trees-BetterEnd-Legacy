package xueluoanping.dtbetterend.mushroom;

/**
 * Port of the 26.1.2 mossy glowshroom shape: a rounded dome curving down towards the rim.
 */
public class MossyGlowshroomProfile implements CapProfile {

	@Override
	public int maxAge() {
		return 8;
	}

	@Override
	public int depth(int radius, int age) {
		float ratio = radius / (float) Math.max(age, 1);
		return Math.round(ratio * ratio * 5.0f);
	}

}
