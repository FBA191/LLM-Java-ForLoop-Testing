package org.apache.commons.math.util;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

    public void testEmptyArrays() {
        int[] p1 = new int[0];
        int[] p2 = new int[0];
        assertEquals(0, MathUtils.distance(p1, p2));
    }

    public void testSameArrays() {
        int[] p1 = {1, 2, 3};
        int[] p2 = {1, 2, 3};
        assertEquals(0, MathUtils.distance(p1, p2));
    }

    public void testDifferentArrays() {
        int[] p1 = {1, 2, 3};
        int[] p2 = {4, 5, 6};
        assertEquals(Math.sqrt(74), MathUtils.distance(p1, p2), 1e-9);
    }

    public void testNullArrays() {
        try {
            MathUtils.distance(null, new int[] {1, 2, 3});
            fail("Expected NullPointerException");
        } catch (NullPointerException e) {
            // expected
        }
    }

    public void testNullArrays2() {
        try {
            MathUtils.distance(new int[] {1, 2, 3}, null);
            fail("Expected NullPointerException");
        } catch (NullPointerException e) {
            // expected
        }
    }
}
