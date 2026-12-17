package org.apache.commons.math.util;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

    public void testDistanceWithNormalInputs() {
        int[] point1 = {1, 2, 3};
        int[] point2 = {4, 5, 6};
        double expected = Math.sqrt(27);
        assertEquals(expected, MathUtils.distance(point1, point2), 0.0001);
    }

    public void testDistanceWithEmptyPoints() {
        int[] point1 = {};
        int[] point2 = {};
        assertEquals(0.0, MathUtils.distance(point1, point2), 0.0001);
    }

    public void testDistanceWithSingleDimensionPoints() {
        int[] point1 = {1};
        int[] point2 = {4};
        double expected = Math.sqrt(9);
        assertEquals(expected, MathUtils.distance(point1, point2), 0.0001);
    }

    public void testDistanceWithEqualPoints() {
        int[] point1 = {1, 2, 3};
        int[] point2 = {1, 2, 3};
        assertEquals(0.0, MathUtils.distance(point1, point2), 0.0001);
    }

    public void testDistanceWithLargeInputs() {
        int[] point1 = {1000, 2000, 3000};
        int[] point2 = {4000, 5000, 6000};
        double expected = Math.sqrt(36000000);
        assertEquals(expected, MathUtils.distance(point1, point2), 0.0001);
    }

    public void testDistanceWithNegativeInputs() {
        int[] point1 = {-1, -2, -3};
        int[] point2 = {4, 5, 6};
        double expected = Math.sqrt(114);
        assertEquals(expected, MathUtils.distance(point1, point2), 0.0001);
    }

    public void testDistanceWithNullInputs() {
        int[] point1 = null;
        int[] point2 = {1, 2, 3};
        try {
            MathUtils.distance(point1, point2);
            fail("Expected NullPointerException");
        } catch (NullPointerException e) {
            // Expected
        }
    }
}
