package io.github.purpleloop.game.galaxia.model;

/** Type of star. */
public enum StarType {

    /**
     * A huge massive intense blue star. Young stars are very rare and reside in
     * external arms.
     */
    MASSIVE_BLUE(0.01, 10.0, 2.0),

    /**
     * A white-yellow big star. They are rare and reside in external and spiral
     * arms of galaxies.
     */
    WHITE_YELLOW(0.04, 9.0, 2.5),

    /** A yellow (sun like) star. Medium disk of galaxies. */
    YELLOW(0.1, 8.0, 3.0),

    /** An orange dwarf star. In middle zones of galaxies. */
    ORANGE_DWARF(0.2, 7.0, 4.0),

    /**
     * A small dark red dwarf star. Abundant, everywhere in a galaxy, peaking near
     * the interior.
     */
    RED_DWARF(0.5, 5.0, 5.0),

    /**
     * An unstable red giant or supergiant star. Concentrated near galaxy
     * bulge.
     */
    GIANT_RED(0.15, 1.5, 2.0);

    /** Base probabilistic weight */
    private final double baseWeight;

    /** Ideal distance of galaxy center in kpc. */
    private final double idealDistance;

    /** Standard deviation (spreading) in kpc. */
    private final double stdDev;

    /**
     * @param baseWeight base probabilistic weight
     * @param idealDistance ideal distance of galaxy center in kpc
     * @param stdDev standard deviation (spreading) in kpc
     */
    StarType(double baseWeight, double idealDistance, double stdDev) {
        this.baseWeight = baseWeight;
        this.idealDistance = idealDistance;
        this.stdDev = stdDev;
    }

    /**
     * Computes the probability score to obtain this type of star according to
     * the distance from the galaxy center.
     * 
     * @param distanceFromGalaxyCenter distance distance from the galaxy center
     * @return probability og this star type
     */
    public double getProbabilityScore(double distanceFromGalaxyCenter) {
        double diff = distanceFromGalaxyCenter - this.idealDistance;
        double exponent = -(diff * diff) / (2.0 * this.stdDev * this.stdDev);

        // Simplified probability,
        // 1/(stdDev*sqrt(2*PI)) factor is omitted
        // distribution is normal, abundance is managed
        // by base weight
        return this.baseWeight * Math.exp(exponent);
    }
}
