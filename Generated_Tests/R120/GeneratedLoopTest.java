package org.apache.commons.math.util;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

    public void testDistanceWithNormalInputs() {
        int[] p1 = {1, 2, 3};
        int[] p2 = {4, 5, 6};
        double expected = Math.sqrt(27);
        assertEquals(expected, MathUtils.distance(p1, p2), 0.0001);
    }

    public void testDistanceWithEmptyArrays() {
        int[] p1 = {};
        int[] p2 = {};
        assertEquals(0.0, MathUtils.distance(p1, p2), 0.0001);
    }

    public void testDistanceWithSingleElementArrays() {
        int[] p1 = {1};
        int[] p2 = {2};
        double expected = Math.sqrt(1);
        assertEquals(expected, MathUtils.distance(p1, p2), 0.0001);
    }

    public void testDistanceWithEqualArrays() {
        int[] p1 = {1, 2, 3};
        int[] p2 = {1, 2, 3};
        assertEquals(0.0, MathUtils.distance(p1, p2), 0.0001);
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
