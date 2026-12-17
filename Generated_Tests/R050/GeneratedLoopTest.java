package org.apache.commons.math.util;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

    public void testDistanceWithEqualPoints() {
        int[] p1 = {1, 2, 3};
        int[] p2 = {1, 2, 3};
        assertEquals(0.0, MathUtils.distance(p1, p2));
    }

    public void testDistanceWithDifferentPoints() {
        int[] p1 = {1, 2, 3};
        int[] p2 = {4, 5, 6};
        assertEquals(5.196152422706632, MathUtils.distance(p1, p2), 0.0001);
    }

    public void testDistanceWithSingleElementPoints() {
        int[] p1 = {1};
        int[] p2 = {4};
        assertEquals(3.0, MathUtils.distance(p1, p2));
    }

    public void testDistanceWithNegativePoints() {
        int[] p1 = {-1, -2, -3};
        int[] p2 = {-4, -5, -6};
        assertEquals(5.196152422706632, MathUtils.distance(p1, p2), 0.0001);
    }

    public void testDistanceWithEmptyPoints() {
        int[] p1 = {};
        int[] p2 = {};
        assertEquals(0.0, MathUtils.distance(p1, p2));
    }

    public void testDistanceWithDifferentLengths() {
        int[] p1 = {1, 2, 3};
        int[] p2 = {4, 5};
        try {
            MathUtils.distance(p1, p2);
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            // Expected
        }
    }

    public void testDistanceWithNullPoints() {
        int[] p1 = null;
        int[] p2 = {4, 5, 6};
        try {
            MathUtils.distance(p1, p2);
            fail("Expected NullPointerException");
        } catch (NullPointerException e) {
            // Expected
        }
    }
}
