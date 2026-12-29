package xueluoanping.dtbetterend.mushroom;

/**
 * Port of the 26.1.2 jellyshroom shape: a stepped bell shaped cap.
 */
public class JellyshroomProfile implements CapProfile {

	@Override
	public int maxAge() {
		return 7;
	}

	@Override
	public int depth(int radius, int age) {
		if (radius >= age - 1) {
			return 2;
		}
		return radius >= age / 2 ? 1 : 0;
	}

}
