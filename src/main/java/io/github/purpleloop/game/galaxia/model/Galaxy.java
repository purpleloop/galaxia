package io.github.purpleloop.game.galaxia.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/** Represents the galaxy to explore. */
public class Galaxy {

    /** Random generator. */
    private Random rnd = new Random();

    /** All the stars. */
    private List<Star> stars;

    /** Galaxy constructor. */
    public Galaxy() {
        stars = new ArrayList<Star>();

        for (int i = 0; i < 2000; i++) {
            addStar();
        }

    }

    /** Add a new star to the galaxy. */
    public void addStar() {

        StarType[] types = StarType.values();
        int typeIndex = rnd.nextInt(types.length);

        Star star = new Star(types[typeIndex], rnd.nextInt(400), rnd.nextInt(360));
        stars.add(star);
    }

    /** @return all the stars */
    public List<Star> getStars() {
        return stars;
    }

}
