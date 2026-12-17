package org.apache.commons.math.util;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

    public void testDistanceWithZeroIterations() {
        int[] p1 = {};
        int[] p2 = {};
        assertEquals(0.0, MathUtils.distance(p1, p2), 0.0);
    }

    public void testDistanceWithOneIteration() {
        int[] p1 = {1, 0};
        int[] p2 = {0, 0};
        assertEquals(1.0, MathUtils.distance(p1, p2), 0.0);
    }

    public void testDistanceWithMultipleIterations() {
        int[] p1 = {1, 2, 3};
        int[] p2 = {4, 5, 6};
        assertEquals(Math.sqrt(27), MathUtils.distance(p1, p2), 0.0001);
    }

    public void testDistanceWithAllZeroDifferences() {
        int[] p1 = {0, 0, 0};
        int[] p2 = {0, 0, 0};
        assertEquals(0.0, MathUtils.distance(p1, p2), 0.0);
    }

    public void testDistanceWithLargeValues() {
        int[] p1 = {1000, 2000, 3000};
        int[] p2 = {1001, 2001, 3001};
        assertEquals(Math.sqrt(3), MathUtils.distance(p1, p2), 0.0001);
    }

    public void testDistanceWithNegativeValues() {
        int[] p1 = {-1, -2, -3};
        int[] p2 = {1, 2, 3};
        assertEquals(Math.sqrt(27), MathUtils.distance(p1, p2), 0.0001);
    }

    public void testDistanceWithAllNegativeValues() {
        int[] p1 = {-1, -2, -3};
        int[] p2 = {-4, -5, -6};
        assertEquals(Math.sqrt(27), MathUtils.distance(p1, p2), 0.0001);
    }

    public void testDistanceWithEmptyArrays() {
        int[] p1 = {};
        int[] p2 = {};
        assertEquals(0.0, MathUtils.distance(p1, p2), 0.0);
    }

    public void testDistanceWithUnequalLengthArrays() {
        int[] p1 = {1, 2, 3};
        int[] p2 = {4, 5};
        try {
            MathUtils.distance(p1, p2);
            fail("Expected IllegalArgumentException for unequal length arrays");
        } catch (IllegalArgumentException e) {
            // Expected
        }
    }
}
