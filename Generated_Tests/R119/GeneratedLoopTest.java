package org.apache.commons.math.util;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

    public void testDistanceWithZeroIterations() {
        int[] p1 = new int[0];
        int[] p2 = new int[0];
        assertEquals(0.0, MathUtils.distance(p1, p2), 0.0);
    }

    public void testDistanceWithOneIteration() {
        int[] p1 = {1};
        int[] p2 = {2};
        assertEquals(Math.sqrt(1.0), MathUtils.distance(p1, p2), 0.0001);
    }

    public void testDistanceWithMultipleIterations() {
        int[] p1 = {1, 2, 3};
        int[] p2 = {4, 5, 6};
        assertEquals(Math.sqrt(27.0), MathUtils.distance(p1, p2), 0.0001);
    }

    public void testDistanceWithEqualPoints() {
        int[] p1 = {1, 2, 3};
        int[] p2 = {1, 2, 3};
        assertEquals(0.0, MathUtils.distance(p1, p2), 0.0001);
    }

    public void testDistanceWithLargePoints() {
        int[] p1 = {1000, 2000, 3000};
        int[] p2 = {4000, 5000, 6000};
        assertEquals(Math.sqrt(36000000.0), MathUtils.distance(p1, p2), 0.0001);
    }

    public void testDistanceWithNegativePoints() {
        int[] p1 = {-1, -2, -3};
        int[] p2 = {1, 2, 3};
        assertEquals(Math.sqrt(27.0), MathUtils.distance(p1, p2), 0.0001);
    }

    public void testDistanceWithEmptyArray() {
        int[] p1 = {};
        int[] p2 = {};
        assertEquals(0.0, MathUtils.distance(p1, p2), 0.0001);
    }

    public void testDistanceWithMismatchedLengths() {
        int[] p1 = {1, 2, 3};
        int[] p2 = {4, 5};
        try {
            MathUtils.distance(p1, p2);
            fail("Expected IllegalArgumentException for mismatched array lengths");
        } catch (IllegalArgumentException e) {
            // Expected
        }
    }
}
