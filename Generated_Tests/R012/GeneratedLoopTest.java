package org.apache.commons.math.util;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

    public void testZeroIterations() {
        int[] p1 = new int[0];
        int[] p2 = new int[0];
        double result = MathUtils.distance(p1, p2);
        assertTrue(result == 0);
    }

    public void testOneIteration() {
        int[] p1 = { 1 };
        int[] p2 = { 1 };
        double result = MathUtils.distance(p1, p2);
        assertTrue(result == 0);
    }

    public void testMultipleIterations() {
        int[] p1 = { 1, 2, 3 };
        int[] p2 = { 4, 5, 6 };
        double result = MathUtils.distance(p1, p2);
        assertTrue(result > 0);
    }

    public void testNullInput() {
        try {
            MathUtils.distance(null, new int[] { 1 });
            fail("Expected NullPointerException");
        } catch (NullPointerException e) {
            // expected
        }
    }

    public void testEmptyArrayInput() {
        int[] p1 = new int[0];
        int[] p2 = new int[0];
        double result = MathUtils.distance(p1, p2);
        assertTrue(result == 0);
    }

    public void testDifferentLengthArrays() {
        int[] p1 = new int[] { 1, 2 };
        int[] p2 = new int[] { 1, 2, 3 };
        try {
            MathUtils.distance(p1, p2);
            fail("Expected ArrayIndexOutOfBoundsException");
        } catch (ArrayIndexOutOfBoundsException e) {
            // expected
        }
    }
}
