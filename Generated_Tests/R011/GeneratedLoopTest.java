package org.apache.commons.math.util;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

    public void testDistance() {
        // Normal inputs
        int[] p1 = {1, 2, 3};
        int[] p2 = {4, 5, 6};
        assertEquals(9.16515137, MathUtils.distance(p1, p2), 1e-6);

        // Boundary inputs
        p1 = new int[] {0, 0, 0};
        p2 = new int[] {0, 0, 0};
        assertEquals(0, MathUtils.distance(p1, p2), 1e-6);

        // Exceptional inputs
        p1 = new int[] {1, 2, 3};
        p2 = new int[] {4, 5, 6, 7};
        try {
            MathUtils.distance(p1, p2);
            fail("Expected ArrayIndexOutOfBoundsException");
        } catch (ArrayIndexOutOfBoundsException e) {
            // Expected
        }

        // Zero-length arrays
        p1 = new int[] {};
        p2 = new int[] {1, 2, 3};
        try {
            MathUtils.distance(p1, p2);
            fail("Expected ArrayIndexOutOfBoundsException");
        } catch (ArrayIndexOutOfBoundsException e) {
            // Expected
        }
    }
}
