package org.apache.commons.math3.optimization.linear;

import junit.framework.TestCase;
import org.apache.commons.math3.linear.Array2DRowRealMatrix;
import org.apache.commons.math3.linear.RealVector;

import java.util.ArrayList;
import java.util.List;

public class GeneratedLoopTest extends TestCase {

    public void testDropPhase1ObjectiveNoPhase1Objective() {
        LinearObjectiveFunction f = new LinearObjectiveFunction(new double[]{1, 2}, 0);
        List<LinearConstraint> constraints = new ArrayList<>();
        SimplexTableau tableau = new SimplexTableau(f, constraints, GoalType.MINIMIZE, true, 1.0);
        tableau.dropPhase1Objective();
        assertEquals(2, tableau.getWidth());
        assertEquals(1, tableau.getHeight());
    }

    public void testDropPhase1ObjectiveWithPhase1Objective() {
        LinearObjectiveFunction f = new LinearObjectiveFunction(new double[]{1, 2}, 0);
        List<LinearConstraint> constraints = new ArrayList<>();
        constraints.add(new LinearConstraint(new double[]{1, 0, 1}, Relationship.LEQ, 1));
        SimplexTableau tableau = new SimplexTableau(f, constraints, GoalType.MINIMIZE, true, 1.0);
        tableau.dropPhase1Objective();
        assertEquals(2, tableau.getWidth());
        assertEquals(1, tableau.getHeight());
    }

    public void testDropPhase1ObjectiveWithPositiveCostNonArtificialVariables() {
        LinearObjectiveFunction f = new LinearObjectiveFunction(new double[]{1, 2}, 0);
        List<LinearConstraint> constraints = new ArrayList<>();
        constraints.add(new LinearConstraint(new double[]{1, 0, 1}, Relationship.LEQ, 1));
        SimplexTableau tableau = new SimplexTableau(f, constraints, GoalType.MINIMIZE, true, 1.0);
        tableau.setEntry(0, 1, 1.1);
        tableau.dropPhase1Objective();
        assertEquals(1, tableau.getWidth());
        assertEquals(1, tableau.getHeight());
    }

    public void testDropPhase1ObjectiveWithNonBasicArtificialVariables() {
        LinearObjectiveFunction f = new LinearObjectiveFunction(new double[]{1, 2}, 0);
        List<LinearConstraint> constraints = new ArrayList<>();
        constraints.add(new LinearConstraint(new double[]{1, 0, 1}, Relationship.LEQ, 1));
        SimplexTableau tableau = new SimplexTableau(f, constraints, GoalType.MINIMIZE, true, 1.0);
        tableau.setEntry(0, 2, 0);
        tableau.dropPhase1Objective();
        assertEquals(1, tableau.getWidth());
        assertEquals(1, tableau.getHeight());
    }
}
