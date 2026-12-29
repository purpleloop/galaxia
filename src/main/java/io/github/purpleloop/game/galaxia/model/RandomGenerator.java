package io.github.purpleloop.game.galaxia.model;

import java.util.Random;

/** Random generator. */
public class RandomGenerator {

    /** The internal random generator. */
    private Random rnd;

    /** Random generator constructor. */
    public RandomGenerator() {
        this.rnd = new Random();
    }

    /**
     * Generates an integer.
     * 
     * @param bound upper bound
     * @return random value between 0 and the given bound (exclusive)
     */
    public int nextInt(int bound) {
        return rnd.nextInt(bound);
    }

    /**
     * Generates a double.
     * 
     * @param bound upper bound
     * @return random value between 0 and the given bound (exclusive)
     */
    public double nextDouble(double bound) {
        return rnd.nextDouble(bound);
    }

    /**
     * Generates a double.
     * 
     * @return random value between 0 and 1 (exclusive)
     */
    public double nextDouble() {
        return rnd.nextDouble();
    }

    /**
     * Generates a double according to a normal law with mean 0.0 and a standard
     * deviation of 1.0.
     * 
     * @return random value under the normal law.
     */
    public double nextGaussian() {
        return rnd.nextGaussian();
    }

    /**
     * Choose a random value in an enum.
     * 
     * @param enumClass the enum class
     * @param <E> the enumerated type
     * @return a random value in the enumeration
     */
    public <E extends Enum<E>> E nextEnumValue(Class<E> enumClass) {
        E[] enumValues = enumClass.getEnumConstants();
        return enumValues[rnd.nextInt(enumValues.length)];
    }

}
