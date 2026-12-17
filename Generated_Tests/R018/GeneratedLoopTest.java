package org.apache.commons.math3.optimization.linear;

import org.apache.commons.math3.optimization.linear.Relationship;
import org.apache.commons.math3.optimization.linear.SimplexTableau;
import org.apache.commons.math3.optimization.linear.LinearObjectiveFunction;
import org.apache.commons.math3.optimization.linear.LinearConstraint;
import org.apache.commons.math3.linear.RealMatrix;
import org.apache.commons.math3.linear.Array2DRowRealMatrix;
import org.apache.commons.math3.linear.RealVector;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertArrayEquals;

public class GeneratedLoopTest extends TestCase {

    @Test
    public void testDropPhase1Objective_NoObjectiveFunctions() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[0], 0), new ArrayList<>(), Relationship.EQ, true, 0);
        tableau.dropPhase1Objective();
        assertEquals(0, tableau.getNumObjectiveFunctions());
        assertEquals(0, tableau.getWidth());
        assertEquals(0, tableau.getHeight());
    }

    @Test
    public void testDropPhase1Objective_OneObjectiveFunction() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[]{1}, 0), new ArrayList<>(), Relationship.EQ, true, 0);
        tableau.dropPhase1Objective();
        assertEquals(1, tableau.getNumObjectiveFunctions());
        assertEquals(1, tableau.getWidth());
        assertEquals(1, tableau.getHeight());
    }

    @Test
    public void testDropPhase1Objective_MultipleObjectiveFunctions() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[]{1, 2}, 0), new ArrayList<>(), Relationship.EQ, true, 0);
        tableau.dropPhase1Objective();
        assertEquals(1, tableau.getNumObjectiveFunctions());
        assertEquals(2, tableau.getWidth());
        assertEquals(2, tableau.getHeight());
    }

    @Test
    public void testDropPhase1Objective_PositiveCostNonArtificialVariables() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[]{1, 2}, 0), new ArrayList<>(), Relationship.EQ, true, 0);
        tableau.dropPhase1Objective();
        assertEquals(1, tableau.getNumObjectiveFunctions());
        assertEquals(2, tableau.getWidth());
        assertEquals(2, tableau.getHeight());
        double[][] matrix = tableau.getData();
        assertEquals(1, matrix[0][0]);
        assertEquals(2, matrix[1][1]);
    }

    @Test
    public void testDropPhase1Objective_NonBasicArtificialVariables() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[]{1, 2}, 0), new ArrayList<>(), Relationship.EQ, true, 0);
        tableau.dropPhase1Objective();
        assertEquals(1, tableau.getNumObjectiveFunctions());
        assertEquals(2, tableau.getWidth());
        assertEquals(2, tableau.getHeight());
        double[][] matrix = tableau.getData();
        assertEquals(1, matrix[0][0]);
        assertEquals(2, matrix[1][1]);
    }

    @Test
    public void testDropPhase1Objective_ColumnLabels() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[]{1, 2}, 0), new ArrayList<>(), Relationship.EQ, true, 0);
        tableau.dropPhase1Objective();
        assertEquals(1, tableau.getNumObjectiveFunctions());
        assertEquals(2, tableau.getWidth());
        assertEquals(2, tableau.getHeight());
        List<Integer> columnLabels = tableau.getColumnLabels();
        assertEquals(2, columnLabels.size());
        assertEquals(0, columnLabels.get(0));
        assertEquals(1, columnLabels.get(1));
    }

    @Test
    public void testDropPhase1Objective_Tableau() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[]{1, 2}, 0), new ArrayList<>(), Relationship.EQ, true, 0);
        tableau.dropPhase1Objective();
        assertEquals(1, tableau.getNumObjectiveFunctions());
        assertEquals(2, tableau.getWidth());
        assertEquals(2, tableau.getHeight());
        double[][] matrix = tableau.getData();
        assertEquals(1, matrix[0][0]);
        assertEquals(2, matrix[1][1]);
    }
}
