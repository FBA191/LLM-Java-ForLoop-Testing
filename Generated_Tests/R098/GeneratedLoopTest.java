package org.apache.commons.math.util;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

    public void testDistanceWithEmptyArrays() {
        assertEquals(0.0, MathUtils.distance(new int[]{}, new int[]{}), 0.0);
    }

    public void testDistanceWithSingleElementArrays() {
        assertEquals(0.0, MathUtils.distance(new int[]{1}, new int[]{1}), 0.0);
        assertEquals(1.0, MathUtils.distance(new int[]{1}, new int[]{2}), 0.0);
    }

    public void testDistanceWithMultipleElementsArrays() {
        assertEquals(0.0, MathUtils.distance(new int[]{1, 2, 3}, new int[]{1, 2, 3}), 0.0);
        assertEquals(3.0, MathUtils.distance(new int[]{1, 2, 3}, new int[]{4, 5, 6}), 0.0);
    }

    public void testDistanceWithDifferentLengthArrays() {
        try {
            MathUtils.distance(new int[]{1, 2}, new int[]{1, 2, 3});
            fail("Expected IllegalArgumentException for arrays of different lengths");
        } catch (IllegalArgumentException e) {
            // Expected
        }
    }

    public void testDistanceWithZeroIterations() {
        int[] p1 = new int[0];
        int[] p2 = new int[0];
        assertEquals(0.0, MathUtils.distance(p1, p2), 0.0);
    }

    public void testDistanceWithOneIteration() {
        int[] p1 = {1};
        int[] p2 = {2};
        assertEquals(1.0, MathUtils.distance(p1, p2), 0.0);
    }

    public void testDistanceWithMultipleIterations() {
        int[] p1 = {1, 2, 3};
        int[] p2 = {4, 5, 6};
        assertEquals(Math.sqrt(27.0), MathUtils.distance(p1, p2), 0.0);
    }
}
