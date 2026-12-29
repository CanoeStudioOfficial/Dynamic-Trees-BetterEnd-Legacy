package xueluoanping.dtbetterend.mushroom;

/**
 * Port of the 26.1.2 gigantic amaranita shape: a flat cap with a raised rim once it matures.
 */
public class AmaranitaProfile implements CapProfile {

	@Override
	public int maxAge() {
		return 6;
	}

	@Override
	public int depth(int radius, int age) {
		if (age < 4) {
			return Math.max(0, radius - 1);
		}
		if (radius == age) {
			return 2;
		}
		return radius > age / 2 ? 1 : 0;
	}

}
