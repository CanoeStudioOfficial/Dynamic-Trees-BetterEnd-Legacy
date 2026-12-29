package xueluoanping.dtbetterend.mushroom;

/**
 * Height profile of a Better End mushroom cap, ported from the 26.1.2 mushroom shapes.
 */
public interface CapProfile {

	int maxAge();

	/**
	 * @param radius current ring radius (1..age)
	 * @param age    current cap age (== max radius)
	 * @return depth below the cap center for this ring
	 */
	int depth(int radius, int age);

}
