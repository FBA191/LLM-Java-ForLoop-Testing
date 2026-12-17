package org.apache.commons.math3.optimization.linear;

import org.apache.commons.math3.optimization.linear.Relationship;
import org.apache.commons.math3.optimization.linear.GoalType;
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
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[0], 0), new Collection<LinearConstraint>(), GoalType.MAXIMIZE, true, 0);
        tableau.dropPhase1Objective();
        assertEquals(0, tableau.getNumObjectiveFunctions());
    }

    @Test
    public void testDropPhase1Objective_OneObjectiveFunction() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[1], 0), new Collection<LinearConstraint>(), GoalType.MAXIMIZE, true, 0);
        tableau.dropPhase1Objective();
        assertEquals(1, tableau.getNumObjectiveFunctions());
    }

    @Test
    public void testDropPhase1Objective_MultipleObjectiveFunctions() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[2], 0), new Collection<LinearConstraint>(), GoalType.MAXIMIZE, true, 0);
        tableau.dropPhase1Objective();
        assertEquals(1, tableau.getNumObjectiveFunctions());
    }

    @Test
    public void testDropPhase1Objective_PositiveCostNonArtificialVariables() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[2], 0), new Collection<LinearConstraint>(), GoalType.MAXIMIZE, true, 0);
        tableau.tableau = new Array2DRowRealMatrix(new double[][] {{1, 2}, {3, 4}});
        tableau.dropPhase1Objective();
        assertEquals(1, tableau.tableau.getRowDimension());
        assertEquals(1, tableau.tableau.getColumnDimension());
    }

    @Test
    public void testDropPhase1Objective_NonBasicArtificialVariables() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[2], 0), new Collection<LinearConstraint>(), GoalType.MAXIMIZE, true, 0);
        tableau.tableau = new Array2DRowRealMatrix(new double[][] {{1, 2}, {3, 4}});
        tableau.numArtificialVariables = 2;
        tableau.dropPhase1Objective();
        assertEquals(1, tableau.tableau.getRowDimension());
        assertEquals(1, tableau.tableau.getColumnDimension());
    }

    @Test
    public void testDropPhase1Objective_ColumnLabels() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[2], 0), new Collection<LinearConstraint>(), GoalType.MAXIMIZE, true, 0);
        tableau.columnLabels = new ArrayList<Integer>();
        tableau.columnLabels.add(0);
        tableau.columnLabels.add(1);
        tableau.dropPhase1Objective();
        assertEquals(1, tableau.columnLabels.size());
    }

    @Test
    public void testDropPhase1Objective_Tableau() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[2], 0), new Collection<LinearConstraint>(), GoalType.MAXIMIZE, true, 0);
        tableau.tableau = new Array2DRowRealMatrix(new double[][] {{1, 2}, {3, 4}});
        tableau.dropPhase1Objective();
        assertEquals(1, tableau.tableau.getRowDimension());
        assertEquals(1, tableau.tableau.getColumnDimension());
    }
}
