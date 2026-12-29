package io.github.purpleloop.game.galaxia.model;

/** A notable star is a star that has a specific role in the game. */
public class NotableStar extends Star {

    /**
     * Creates a new notable star.
     * 
     * @param type the type of star
     * @param radius radius in the galaxy.
     * @param angle angle in the galaxy in degrees.
     * @param altitude altitude
     */
    public NotableStar(StarType starType, double radius, double angle, double altitude) {
        super(starType, radius, angle, altitude);
    }

}
