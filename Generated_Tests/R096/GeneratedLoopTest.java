package org.apache.commons.math.util;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

    public void testDistanceWithNormalInputs() {
        int[] p1 = {1, 2, 3};
        int[] p2 = {4, 5, 6};
        double expected = Math.sqrt(3 * 3 + 3 * 3 + 3 * 3);
        assertEquals(expected, MathUtils.distance(p1, p2), 0.0001);
    }

    public void testDistanceWithZeroInputs() {
        int[] p1 = {0, 0, 0};
        int[] p2 = {0, 0, 0};
        double expected = 0.0;
        assertEquals(expected, MathUtils.distance(p1, p2), 0.0001);
    }

    public void testDistanceWithNegativeInputs() {
        int[] p1 = {-1, -2, -3};
        int[] p2 = {4, 5, 6};
        double expected = Math.sqrt(25 * 2 + 25 * 2 + 25 * 2);
        assertEquals(expected, MathUtils.distance(p1, p2), 0.0001);
    }

    public void testDistanceWithLargeInputs() {
        int[] p1 = {1000, 1000, 1000};
        int[] p2 = {2000, 2000, 2000};
        double expected = Math.sqrt(1000 * 1000 + 1000 * 1000 + 1000 * 1000);
        assertEquals(expected, MathUtils.distance(p1, p2), 0.0001);
    }

    public void testDistanceWithEmptyArrays() {
        int[] p1 = {};
        int[] p2 = {};
        try {
            MathUtils.distance(p1, p2);
            fail("Expected IllegalArgumentException for empty arrays");
        } catch (IllegalArgumentException e) {
            // Expected exception
        }
    }

    public void testDistanceWithDifferentLengthArrays() {
        int[] p1 = {1, 2};
        int[] p2 = {3, 4, 5};
        try {
            MathUtils.distance(p1, p2);
            fail("Expected IllegalArgumentException for arrays of different lengths");
        } catch (IllegalArgumentException e) {
            // Expected exception
        }
    }

    public void testDistanceWithNaNInputs() {
        int[] p1 = {1, 2, Double.NaN};
        int[] p2 = {4, 5, 6};
        try {
            MathUtils.distance(p1, p2);
            fail("Expected IllegalArgumentException for NaN inputs");
        } catch (IllegalArgumentException e) {
            // Expected exception
        }
    }

    public void testDistanceWithInfinityInputs() {
        int[] p1 = {1, 2, Double.POSITIVE_INFINITY};
        int[] p2 = {4, 5, 6};
        try {
            MathUtils.distance(p1, p2);
            fail("Expected IllegalArgumentException for infinity inputs");
        } catch (IllegalArgumentException e) {
            // Expected exception
        }
    }
}
