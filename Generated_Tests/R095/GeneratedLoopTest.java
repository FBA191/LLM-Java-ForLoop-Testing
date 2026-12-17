package org.apache.commons.math.util;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

    public void testDistanceWithZeroIterations() {
        int[] p1 = {};
        int[] p2 = {};
        assertEquals(0.0, MathUtils.distance(p1, p2));
    }

    public void testDistanceWithOneIteration() {
        int[] p1 = {1};
        int[] p2 = {2};
        assertEquals(Math.sqrt(1), MathUtils.distance(p1, p2));
    }

    public void testDistanceWithMultipleIterations() {
        int[] p1 = {1, 2, 3};
        int[] p2 = {4, 5, 6};
        assertEquals(Math.sqrt(1 + 1 + 1), MathUtils.distance(p1, p2));
    }

    public void testDistanceWithNegativeValues() {
        int[] p1 = {-1, -2, -3};
        int[] p2 = {-4, -5, -6};
        assertEquals(Math.sqrt(1 + 1 + 1), MathUtils.distance(p1, p2));
    }

    public void testDistanceWithLargeValues() {
        int[] p1 = {1000, 2000, 3000};
        int[] p2 = {4000, 5000, 6000};
        assertEquals(Math.sqrt(9000000 + 9000000 + 9000000), MathUtils.distance(p1, p2));
    }

    public void testDistanceWithDifferentLengthArrays() {
        int[] p1 = {1, 2};
        int[] p2 = {3, 4, 5};
        try {
            MathUtils.distance(p1, p2);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            // Expected
        }
    }

    public void testDistanceWithNullArrays() {
        int[] p1 = null;
        int[] p2 = {1, 2};
        try {
            MathUtils.distance(p1, p2);
            fail("Expected NullPointerException");
        } catch (NullPointerException e) {
            // Expected
        }
    }
}
