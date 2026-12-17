package org.apache.commons.math.util;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

    public void testDistanceWithEmptyArrays() {
        int[] p1 = {};
        int[] p2 = {};
        assertEquals(0.0, MathUtils.distance(p1, p2));
    }

    public void testDistanceWithOneElementArrays() {
        int[] p1 = {1};
        int[] p2 = {2};
        assertEquals(Math.sqrt(1), MathUtils.distance(p1, p2));
    }

    public void testDistanceWithMultipleElementArrays() {
        int[] p1 = {1, 2, 3};
        int[] p2 = {4, 5, 6};
        assertEquals(Math.sqrt(27), MathUtils.distance(p1, p2));
    }

    public void testDistanceWithNegativeValues() {
        int[] p1 = {-1, -2, -3};
        int[] p2 = {4, 5, 6};
        assertEquals(Math.sqrt(105), MathUtils.distance(p1, p2));
    }

    public void testDistanceWithLargeValues() {
        int[] p1 = {1000000, 2000000, 3000000};
        int[] p2 = {4000000, 5000000, 6000000};
        assertEquals(Math.sqrt(9000000000000L), MathUtils.distance(p1, p2));
    }

    public void testDistanceWithEqualArrays() {
        int[] p1 = {1, 2, 3};
        int[] p2 = {1, 2, 3};
        assertEquals(0.0, MathUtils.distance(p1, p2));
    }

    public void testDistanceWithOneDimensionalArrays() {
        int[] p1 = {1};
        int[] p2 = {2, 3, 4};
        try {
            MathUtils.distance(p1, p2);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            // Expected
        }
    }

    public void testDistanceWithNullArrays() {
        int[] p1 = null;
        int[] p2 = {1, 2, 3};
        try {
            MathUtils.distance(p1, p2);
            fail("Expected NullPointerException");
        } catch (NullPointerException e) {
            // Expected
        }
    }
}
