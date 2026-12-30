package io.github.purpleloop.game.galaxia.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents the galaxy to explore. The galaxy is supposed to be a typical
 * spiral.
 */
public class Galaxy {

    /** Global number of stars to generate in the galaxy. */
    private static final int GLOBAL_NUM_STARS = 20_000;

    /** Maximum distance from the galaxy center (in kilo-parsecs). */
    public static final double MAX_RADIUS = 15.0;

    /** Concentration of stars at the center (3-5). */
    public static final double CENTER_CONCENTRATION = 4.0;

    /** Number of spiral arms. */
    public static final int NUM_ARMS = 4;

    /** Standard deviation for the angular width of a spiral arm. */
    public static final double ANGULAR_ARM_STD_DEVIATION = 0.25;

    /**
     * Security factor to avoid zero divide. This factor also adjust the arm
     * formation near / far from the galaxy bulge.
     */
    private static final double ANGULAR_BULGE_FACTOR = 0.2;

    /** Winding of arms in radiant. */
    private static final double ARM_WINDING = 6.0;

    /** Maximal height of the central bulge relative to the total radius. */
    private static final double CENTRAL_BULGE_HEIGHT = 0.12;

    /** Decrease of the bulge thickness relative to the total radius. */
    private static final double CENTRAL_BULGE_HEIGHT_DECREASE = 2.0;

    /**
     * Height of the galaxy disc at the end of the spiral arms (relative to the
     * total radius).
     */
    private static final double MINIMAL_THICKNESS = 0.015;

    /** Global movement increment for update. */
    private static final double GLOBAL_MOVE = 0.005;

    /** Random generator. */
    private RandomGenerator rand;

    /** All the stars. */
    private List<Star> stars;

    /** Notable stars (subset of all stars). */
    private List<Star> notableStars;

    /** Galaxy constructor. */
    public Galaxy() {
        stars = new ArrayList<Star>();
        notableStars = new ArrayList<Star>();

        rand = new RandomGenerator();

        for (int i = 0; i < GLOBAL_NUM_STARS; i++) {

            // Generate a notable star every 100 stars
            addStar(i % 100 == 0);
        }

    }

    /**
     * Add a new star to the galaxy.
     * 
     * @param notable is the star notable ?
     */
    public void addStar(boolean notable) {

        // The radius is determined with an exponential law such that the number
        // of stars decreases exponentially from the center (bulge) to the
        // exterior.
        double radius = MAX_RADIUS
                * (-Math.log(1.0 - rand.nextDouble() * (1.0 - Math.exp(-CENTER_CONCENTRATION)))
                        / CENTER_CONCENTRATION);

        // Choice of the spiral arm, determine the base angle for this arm
        int arm = rand.nextInt(NUM_ARMS);
        double armBaseAngle = arm * (2.0 * Math.PI) / NUM_ARMS;

        // Choice of the angle variation of the star relative to the arm
        double stdDevArmDistance = ANGULAR_ARM_STD_DEVIATION
                / (ANGULAR_BULGE_FACTOR + (radius / MAX_RADIUS));
        double angularNoise = rand.nextGaussian() * stdDevArmDistance;

        // Global angle for the star (sum of all effects).
        double angle = armBaseAngle + ARM_WINDING * (radius / MAX_RADIUS) + angularNoise;

        double thickness = CENTRAL_BULGE_HEIGHT * MAX_RADIUS
                * Math.exp(-CENTRAL_BULGE_HEIGHT_DECREASE * (radius / MAX_RADIUS))
                + MINIMAL_THICKNESS * MAX_RADIUS;
        double altitude = rand.nextGaussian() * thickness;

        StarType starType = generateType(radius);

        Star star = null;

        if (notable) {
            notableStars.add(star);
            star = new NotableStar(starType, radius, angle, altitude);
        } else {
            star = new Star(starType, radius, angle, altitude);
        }
        stars.add(star);
    }

    /**
     * Generates the star type according to the distance to the galaxy center.
     * 
     * @param radius distance to the center
     */
    private StarType generateType(double radius) {

        StarType[] types = StarType.values();
        double[] weights = new double[types.length];
        double totalWeight = 0.0;

        // Compute scores (height under gaussian) for each star type
        for (int i = 0; i < types.length; i++) {
            weights[i] = types[i].getProbabilityScore(radius);
            totalWeight += weights[i];
        }

        // If the distance is extreme (all weights are near 0)
        if (totalWeight <= 0.0) {
            return StarType.RED_DWARF;
        }

        // Weighted random value
        double randomValue = rand.nextDouble() * totalWeight;

        double cummulativeWeight = 0.0;

        for (int i = 0; i < types.length; i++) {
            cummulativeWeight += weights[i];
            if (randomValue <= cummulativeWeight) {
                return types[i];
            }
        }

        return types[types.length - 1];
    }

    /** @return all the stars */
    public List<Star> getStars() {
        return stars;
    }

    /** Update the galaxy. */
    public void update() {

        for (Star star : stars) {
            star.rotate(GLOBAL_MOVE);
        }

    }

}
