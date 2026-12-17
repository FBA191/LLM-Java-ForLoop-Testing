package org.apache.commons.math.util;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

    public void testZeroIterations() {
        int[] p1 = new int[0];
        int[] p2 = new int[0];
        double result = MathUtils.distance(p1, p2);
        assertEquals(0, result);
    }

    public void testOneIteration() {
        int[] p1 = { 1, 2, 3 };
        int[] p2 = { 1, 2, 3 };
        double result = MathUtils.distance(p1, p2);
        assertEquals(0, result);
    }

    public void testMultipleIterations() {
        int[] p1 = { 1, 2, 3, 4, 5 };
        int[] p2 = { 2, 3, 4, 5, 6 };
        double result = MathUtils.distance(p1, p2);
        assertTrue(result > 0);
    }

    public void testBoundaryValues() {
        int[] p1 = { Integer.MIN_VALUE, Integer.MAX_VALUE };
        int[] p2 = { Integer.MIN_VALUE, Integer.MAX_VALUE };
        double result = MathUtils.distance(p1, p2);
        assertEquals(0, result);
    }

    public void testEarlyExit() {
        int[] p1 = { 1, 2, 3 };
        int[] p2 = { 1, 2, 3, 4, 5 };
        double result = MathUtils.distance(p1, p2);
        assertTrue(result > 0);
    }

    public void testValuesProcessedInsideLoop() {
        int[] p1 = { 1, 2, 3, 4, 5 };
        int[] p2 = { 2, 3, 4, 5, 6 };
        double result = MathUtils.distance(p1, p2);
        assertTrue(result > 0);
    }
}
