package io.github.purpleloop.game.galaxia.model;

/** Represents a star. */
public class Star {

    /** Type of star. */
    private StarType type;

    /** Radius in the galaxy. */
    private double radius;

    /** Angle in the galaxy in degrees. */
    private double angle;

    /** Altitude relative to the galaxy disk plane. */
    private double altitude;

    /**
     * Creates a new star.
     * 
     * @param type the type of star
     * @param radius radius in the galaxy.
     * @param angle angle in the galaxy in degrees.
     * @param altitude altitude
     */
    public Star(StarType type, double radius, double angle, double altitude) {
        this.type = type;
        this.radius = radius;
        this.angle = angle;
        this.altitude = altitude;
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

    /** @return star altitude */
    public double getAltitude() {
        return altitude;
    }

    /**
     * Rotates the star relatively to the galaxy center.
     * 
     * @param delta angle rotation in radiant
     */
    public void rotate(double delta) {
        angle = angle + delta;
        if (angle > 2.0 * Math.PI) {
            angle = angle - 2.0 * Math.PI;
        }
        if (angle < 0) {
            angle = angle + 2.0 * Math.PI;
        }
    }

    /**
     * Concentrate the star (radius) relatively to the galaxy center.
     * 
     * @param delta radius delta
     */
    public void concentrate(double delta) {
        radius = radius - delta;
        if (radius <= 0.0) {
            radius += Galaxy.MAX_RADIUS;
        }

        if (radius >= Galaxy.MAX_RADIUS) {
            radius -= Galaxy.MAX_RADIUS;
        }
    }

}
