package com.example.androidexample;

/**
 * The Utils class contains methods used amongst the gameplay classes.
 */
public class Utils {

    /**
     * This method returns the distance as a double between two objects given in x and y coordinates.
     * @param p1x point 1 x coordinate
     * @param p1y point 1 y coordinate
     * @param p2x point 2 x coordinate
     * @param p2y point 2 y coordinate
     * @return the distance between the two points
     */
    public static double getDistanceBetweenPoints(double p1x, double p1y, double p2x, double p2y) {
        return Math.sqrt(
                Math.pow(p1x - p2x, 2) +
                        Math.pow(p1y - p2y, 2)
        );
    }
}
