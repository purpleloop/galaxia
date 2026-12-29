package io.github.purpleloop.game.galaxia.model;

/** Represents a star. */
public class Star {

    /** Type of star. */
    private StarType type;

    /** Radius in the galaxy. */
    private double radius;

    /** Angle in the galaxy in degrees. */
    private double angle;

    /**
     * Creates a new star.
     * 
     * @param type the type of star
     * @param radius radius in the galaxy.
     * @param angle angle in the galaxy in degrees.
     */
    public Star(StarType type, double radius, double angle) {
        this.type = type;
        this.radius = radius;
        this.angle = angle;
    }

    /** @return the type of star */
    public StarType getType() {
        return type;
    }

    /** @return radius in the galaxy */
    public double getRadius() {
        return radius;
    }

    /** @return angle angle in the galaxy in degrees */
    public double getAngle() {
        return angle;
    }

}
