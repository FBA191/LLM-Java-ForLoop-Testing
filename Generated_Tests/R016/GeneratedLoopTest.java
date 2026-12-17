package org.apache.commons.math3.optimization.linear;

import org.apache.commons.math3.optimization.linear.Relationship;
import org.apache.commons.math3.optimization.linear.SimplexTableau;
import org.apache.commons.math3.linear.Array2DRowRealMatrix;
import org.apache.commons.math3.linear.RealMatrix;
import org.apache.commons.math3.linear.RealVector;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class GeneratedLoopTest extends junit.framework.TestCase {

    @Test
    public void testDropPhase1Objective_NoObjectiveFunctions() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[0], 0), new ArrayList<>(), GoalType.MAXIMIZE, false, 0);
        tableau.dropPhase1Objective();
        assertEquals(0, tableau.getNumObjectiveFunctions());
    }

    @Test
    public void testDropPhase1Objective_OneObjectiveFunction() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[] {1}, 0), new ArrayList<>(), GoalType.MAXIMIZE, false, 0);
        tableau.dropPhase1Objective();
        assertEquals(1, tableau.getNumObjectiveFunctions());
    }

    @Test
    public void testDropPhase1Objective_MultipleObjectiveFunctions() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[] {1, 2}, 0), new ArrayList<>(), GoalType.MAXIMIZE, false, 0);
        tableau.dropPhase1Objective();
        assertEquals(1, tableau.getNumObjectiveFunctions());
    }

    @Test
    public void testDropPhase1Objective_PositiveCostNonArtificialVariables() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[] {1, 2}, 0), new ArrayList<>(), GoalType.MAXIMIZE, false, 0);
        tableau.dropPhase1Objective();
        assertEquals(1, tableau.getNumObjectiveFunctions());
        assertEquals(2, tableau.getWidth());
        assertEquals(1, tableau.getHeight());
        assertEquals(0, tableau.getEntry(0, 0));
        assertEquals(2, tableau.getEntry(0, 1));
    }

    @Test
    public void testDropPhase1Objective_NonBasicArtificialVariables() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[] {1, 2}, 0), new ArrayList<>(), GoalType.MAXIMIZE, false, 0);
        tableau.dropPhase1Objective();
        assertEquals(1, tableau.getNumObjectiveFunctions());
        assertEquals(2, tableau.getWidth());
        assertEquals(1, tableau.getHeight());
        assertEquals(0, tableau.getEntry(0, 0));
        assertEquals(2, tableau.getEntry(0, 1));
    }

    @Test
    public void testDropPhase1Objective_ColumnLabels() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[] {1, 2}, 0), new ArrayList<>(), GoalType.MAXIMIZE, false, 0);
        tableau.dropPhase1Objective();
        assertEquals(1, tableau.getNumObjectiveFunctions());
        assertEquals(2, tableau.getWidth());
        assertEquals(1, tableau.getHeight());
        assertEquals(0, tableau.getEntry(0, 0));
        assertEquals(2, tableau.getEntry(0, 1));
        assertEquals(0, tableau.getColumnLabels().size());
    }

    @Test
    public void testDropPhase1Objective_Tableau() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[] {1, 2}, 0), new ArrayList<>(), GoalType.MAXIMIZE, false, 0);
        tableau.dropPhase1Objective();
        assertEquals(1, tableau.getNumObjectiveFunctions());
        assertEquals(2, tableau.getWidth());
        assertEquals(1, tableau.getHeight());
        assertEquals(0, tableau.getEntry(0, 0));
        assertEquals(2, tableau.getEntry(0, 1));
        RealMatrix matrix = tableau.getData();
        assertEquals(1, matrix.getRowDimension());
        assertEquals(2, matrix.getColumnDimension());
        assertEquals(0, matrix.getEntry(0, 0));
        assertEquals(2, matrix.getEntry(0, 1));
    }
}
