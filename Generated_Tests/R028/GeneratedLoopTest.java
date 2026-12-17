package org.apache.commons.math.util;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

    public void testDistance() {
        // Test normal inputs
        int[] p1 = {1, 2, 3};
        int[] p2 = {4, 5, 6};
        assertEquals(9.48683298, MathUtils.distance(p1, p2), 1e-5);

        // Test boundary inputs
        int[] p3 = {0, 0, 0};
        int[] p4 = {0, 0, 0};
        assertEquals(0, MathUtils.distance(p3, p4), 1e-5);

        // Test exceptional inputs
        int[] p5 = {1, 2, 3};
        int[] p6 = {4, 5, 6};
        try {
            MathUtils.distance(null, p6);
            fail("Expected NullPointerException");
        } catch (NullPointerException e) {
            // Expected
        }
        try {
            MathUtils.distance(p5, null);
            fail("Expected NullPointerException");
        } catch (NullPointerException e) {
            // Expected
        }
    }

    public void testDistanceInf() {
        // Test normal inputs
        int[] p1 = {1, 2, 3};
        int[] p2 = {4, 5, 6};
        assertEquals(9, MathUtils.distanceInf(p1, p2));

        // Test boundary inputs
        int[] p3 = {0, 0, 0};
        int[] p4 = {0, 0, 0};
        assertEquals(0, MathUtils.distanceInf(p3, p4));

        // Test exceptional inputs
        int[] p5 = {1, 2, 3};
        int[] p6 = {4, 5, 6};
        try {
            MathUtils.distanceInf(null, p6);
            fail("Expected NullPointerException");
        } catch (NullPointerException e) {
            // Expected
        }
        try {
            MathUtils.distanceInf(p5, null);
            fail("Expected NullPointerException");
        } catch (NullPointerException e) {
            // Expected
        }
    }
}
