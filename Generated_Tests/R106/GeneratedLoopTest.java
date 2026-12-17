package org.apache.commons.math.util;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

    public void testDistanceWithNormalInputs() {
        int[] p1 = {1, 2, 3};
        int[] p2 = {4, 5, 6};
        double expected = Math.sqrt(27);
        assertEquals(expected, MathUtils.distance(p1, p2), 0.0001);
    }

    public void testDistanceWithZeroVectors() {
        int[] p1 = {0, 0, 0};
        int[] p2 = {0, 0, 0};
        assertEquals(0.0, MathUtils.distance(p1, p2), 0.0001);
    }

    public void testDistanceWithSingleElementVectors() {
        int[] p1 = {1};
        int[] p2 = {4};
        double expected = Math.sqrt(9);
        assertEquals(expected, MathUtils.distance(p1, p2), 0.0001);
    }

    public void testDistanceWithLargeVectors() {
        int[] p1 = {100, 200, 300, 400, 500};
        int[] p2 = {500, 400, 300, 200, 100};
        double expected = Math.sqrt(1000000);
        assertEquals(expected, MathUtils.distance(p1, p2), 0.0001);
    }

    public void testDistanceWithEmptyVectors() {
        int[] p1 = {};
        int[] p2 = {};
        assertEquals(0.0, MathUtils.distance(p1, p2), 0.0001);
    }

    public void testDistanceWithNullVectors() {
        int[] p1 = {1, 2, 3};
        int[] p2 = null;
        try {
            MathUtils.distance(p1, p2);
            fail("Expected NullPointerException");
        } catch (NullPointerException e) {
            // Expected
        }
    }
}
