package org.apache.commons.math.util;

import org.apache.commons.math.util.MathUtils;
import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

    public void testZeroIterations() {
        int[] p1 = new int[0];
        int[] p2 = new int[0];
        double result = MathUtils.distance(p1, p2);
        assertEquals(0.0, result);
    }

    public void testOneIteration() {
        int[] p1 = new int[] { 1 };
        int[] p2 = new int[] { 1 };
        double result = MathUtils.distance(p1, p2);
        assertEquals(0.0, result);
    }

    public void testMultipleIterations() {
        int[] p1 = new int[] { 1, 2, 3 };
        int[] p2 = new int[] { 1, 2, 3 };
        double result = MathUtils.distance(p1, p2);
        assertEquals(0.0, result);
    }

    public void testBoundaryValues() {
        int[] p1 = new int[] { Integer.MIN_VALUE, Integer.MAX_VALUE };
        int[] p2 = new int[] { Integer.MIN_VALUE, Integer.MAX_VALUE };
        double result = MathUtils.distance(p1, p2);
        assertEquals(0.0, result);
    }

    public void testEarlyExit() {
        int[] p1 = new int[] { 1, 2, 3 };
        int[] p2 = new int[] { 1, 2, 3 };
        p1[1] = 0;
        double result = MathUtils.distance(p1, p2);
        assertEquals(0.0, result);
    }

    public void testValuesProcessedInsideLoop() {
        int[] p1 = new int[] { 1, 2, 3 };
        int[] p2 = new int[] { 1, 2, 3 };
        double result = MathUtils.distance(p1, p2);
        assertTrue(result >= 0.0);
    }
}
