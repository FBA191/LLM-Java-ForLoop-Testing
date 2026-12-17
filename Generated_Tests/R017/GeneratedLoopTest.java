package org.apache.commons.math3.optimization.linear;

import org.apache.commons.math3.optimization.linear.SimplexTableau;
import org.apache.commons.math3.linear.Array2DRowRealMatrix;
import org.apache.commons.math3.linear.RealMatrix;
import org.apache.commons.math3.optimization.linear.Relationship;
import org.apache.commons.math3.optimization.GoalType;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;

public class GeneratedLoopTest extends TestCase {

    @Test
    public void testZeroIterations() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[] {1, 2}, 3), null, GoalType.MINIMIZE, false, 1.0);
        tableau.dropPhase1Objective();
        assertEquals(1, tableau.getNumObjectiveFunctions());
        assertEquals(0, tableau.getNumArtificialVariables());
    }

    @Test
    public void testOneIteration() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[] {1, 2}, 3), null, GoalType.MINIMIZE, false, 1.0);
        tableau.dropPhase1Objective();
        assertEquals(1, tableau.getNumObjectiveFunctions());
        assertEquals(0, tableau.getNumArtificialVariables());
        assertTrue(tableau.getBasicRow(0) == null);
    }

    @Test
    public void testMultipleIterations() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[] {1, 2, 3}, 4), null, GoalType.MINIMIZE, false, 1.0);
        tableau.dropPhase1Objective();
        assertEquals(1, tableau.getNumObjectiveFunctions());
        assertEquals(0, tableau.getNumArtificialVariables());
        assertTrue(tableau.getBasicRow(0) == null);
        assertTrue(tableau.getBasicRow(1) == null);
    }

    @Test
    public void testEarlyExit() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[] {1, 2}, 3), null, GoalType.MINIMIZE, false, 1.0);
        tableau.setEntry(0, 0, 0.0);
        tableau.dropPhase1Objective();
        assertEquals(1, tableau.getNumObjectiveFunctions());
        assertEquals(0, tableau.getNumArtificialVariables());
    }

    @Test
    public void testBoundaryValues() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[] {1, 2}, 3), null, GoalType.MINIMIZE, false, 1.0);
        tableau.setEntry(0, 1, 0.0);
        tableau.dropPhase1Objective();
        assertEquals(1, tableau.getNumObjectiveFunctions());
        assertEquals(0, tableau.getNumArtificialVariables());
    }
}
