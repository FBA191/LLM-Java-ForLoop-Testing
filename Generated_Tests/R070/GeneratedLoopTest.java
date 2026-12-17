package org.apache.commons.math.util;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

    public void testDistanceWithEmptyArrays() {
        int[] p1 = {};
        int[] p2 = {};
        assertEquals(0.0, MathUtils.distance(p1, p2));
    }

    public void testDistanceWithSingleElementArrays() {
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
        assertEquals(Math.sqrt(123), MathUtils.distance(p1, p2));
    }

    public void testDistanceWithZeroValues() {
        int[] p1 = {0, 0, 0};
        int[] p2 = {0, 0, 0};
        assertEquals(0.0, MathUtils.distance(p1, p2));
    }

    public void testDistanceWithLargeValues() {
        int[] p1 = {1000000, 1000000, 1000000};
        int[] p2 = {2000000, 2000000, 2000000};
        assertEquals(Math.sqrt(3000000000), MathUtils.distance(p1, p2));
    }

    public void testDistanceWithEqualArrays() {
        int[] p1 = {1, 2, 3};
        int[] p2 = {1, 2, 3};
        assertEquals(0.0, MathUtils.distance(p1, p2));
    }

    public void testDistanceWithDifferentLengthArrays() {
        int[] p1 = {1, 2, 3};
        int[] p2 = {4, 5};
        try {
            MathUtils.distance(p1, p2);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            // Expected
        }
    }
}
