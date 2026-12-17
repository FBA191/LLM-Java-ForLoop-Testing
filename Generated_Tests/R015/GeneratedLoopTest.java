package org.apache.commons.math3.optimization.linear;

import org.apache.commons.math3.optimization.linear.SimplexTableau;
import org.apache.commons.math3.optimization.linear.Relationship;
import org.apache.commons.math3.linear.RealMatrix;
import org.apache.commons.math3.linear.Array2DRowRealMatrix;
import org.apache.commons.math3.linear.RealVector;
import org.apache.commons.math3.optimization.GoalType;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertArrayEquals;

public class GeneratedLoopTest extends junit.framework.TestCase {

    @Test
    public void testZeroIterations() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[] {1, 2}, 3), null, GoalType.MINIMIZE, true, 0.0);
        tableau.dropPhase1Objective();
        assertEquals(0, tableau.getNumObjectiveFunctions());
        assertEquals(0, tableau.getNumArtificialVariables());
        assertEquals(0, tableau.getWidth());
        assertEquals(0, tableau.getHeight());
    }

    @Test
    public void testOneIteration() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[] {1, 2}, 3), null, GoalType.MINIMIZE, true, 0.0);
        tableau.dropPhase1Objective();
        assertEquals(1, tableau.getNumObjectiveFunctions());
        assertEquals(0, tableau.getNumArtificialVariables());
        assertEquals(2, tableau.getWidth());
        assertEquals(1, tableau.getHeight());
    }

    @Test
    public void testMultipleIterations() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[] {1, 2, 3, 4}, 5), null, GoalType.MINIMIZE, true, 0.0);
        tableau.dropPhase1Objective();
        assertEquals(2, tableau.getNumObjectiveFunctions());
        assertEquals(0, tableau.getNumArtificialVariables());
        assertEquals(4, tableau.getWidth());
        assertEquals(2, tableau.getHeight());
    }

    @Test
    public void testPositiveCostNonArtificialVariables() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[] {1, 2, 3, 4}, 5), null, GoalType.MINIMIZE, true, 0.0);
        tableau.dropPhase1Objective();
        double[][] matrix = tableau.getData();
        assertEquals(2, matrix[0].length);
        assertEquals(3, matrix[1].length);
        assertTrue(matrix[0][0] > 0);
        assertTrue(matrix[0][1] > 0);
        assertTrue(matrix[1][0] > 0);
        assertTrue(matrix[1][1] > 0);
    }

    @Test
    public void testNonBasicArtificialVariables() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[] {1, 2, 3, 4}, 5), null, GoalType.MINIMIZE, true, 0.0);
        tableau.dropPhase1Objective();
        double[][] matrix = tableau.getData();
        assertEquals(2, matrix[0].length);
        assertEquals(3, matrix[1].length);
        assertEquals(0, matrix[0][0]);
        assertEquals(0, matrix[0][1]);
        assertEquals(0, matrix[1][0]);
        assertEquals(0, matrix[1][1]);
    }

    @Test
    public void testEarlyExit() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[] {1, 2, 3, 4}, 5), null, GoalType.MINIMIZE, true, 0.0);
        tableau.dropPhase1Objective();
        assertEquals(2, tableau.getNumObjectiveFunctions());
        assertEquals(0, tableau.getNumArtificialVariables());
        assertEquals(4, tableau.getWidth());
        assertEquals(2, tableau.getHeight());
    }
}
