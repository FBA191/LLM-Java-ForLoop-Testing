package org.apache.commons.math3.optimization.linear;

import junit.framework.TestCase;
import org.apache.commons.math3.linear.Array2DRowRealMatrix;
import org.apache.commons.math3.linear.RealVector;
import org.apache.commons.math3.optimization.GoalType;
import org.apache.commons.math3.optimization.linear.LinearObjectiveFunction;
import org.apache.commons.math3.optimization.linear.LinearConstraint;
import org.apache.commons.math3.optimization.linear.Relationship;

import java.util.Arrays;
import java.util.List;

public class GeneratedLoopTest extends TestCase {

    public void testDropPhase1ObjectiveNoPhase1Objective() {
        LinearObjectiveFunction f = new LinearObjectiveFunction(new double[]{1, 2}, 0);
        List<LinearConstraint> constraints = Arrays.asList(
            new LinearConstraint(new double[]{1, 0}, Relationship.LEQ, 1),
            new LinearConstraint(new double[]{0, 1}, Relationship.LEQ, 1)
        );
        SimplexTableau tableau = new SimplexTableau(f, constraints, GoalType.MINIMIZE, true, 1.0e-10);
        tableau.dropPhase1Objective();
        assertEquals(2, tableau.getWidth());
        assertEquals(3, tableau.getHeight());
    }

    public void testDropPhase1ObjectiveWithPhase1Objective() {
        LinearObjectiveFunction f = new LinearObjectiveFunction(new double[]{1, 2}, 0);
        List<LinearConstraint> constraints = Arrays.asList(
            new LinearConstraint(new double[]{1, 0}, Relationship.LEQ, 1),
            new LinearConstraint(new double[]{0, 1}, Relationship.LEQ, 1)
        );
        SimplexTableau tableau = new SimplexTableau(f, constraints, GoalType.MINIMIZE, true, 1.0e-10, 1);
        tableau.dropPhase1Objective();
        assertEquals(2, tableau.getWidth());
        assertEquals(2, tableau.getHeight());
    }

    public void testDropPhase1ObjectiveWithPositiveCostNonArtificialVariables() {
        LinearObjectiveFunction f = new LinearObjectiveFunction(new double[]{1, 2}, 0);
        List<LinearConstraint> constraints = Arrays.asList(
            new LinearConstraint(new double[]{1, 0}, Relationship.LEQ, 1),
            new LinearConstraint(new double[]{0, 1}, Relationship.LEQ, 1)
        );
        SimplexTableau tableau = new SimplexTableau(f, constraints, GoalType.MINIMIZE, true, 1.0e-10, 1);
        tableau.setEntry(0, 1, 1.0);
        tableau.dropPhase1Objective();
        assertEquals(1, tableau.getWidth());
        assertEquals(2, tableau.getHeight());
    }

    public void testDropPhase1ObjectiveWithNonBasicArtificialVariables() {
        LinearObjectiveFunction f = new LinearObjectiveFunction(new double[]{1, 2}, 0);
        List<LinearConstraint> constraints = Arrays.asList(
            new LinearConstraint(new double[]{1, 0}, Relationship.LEQ, 1),
            new LinearConstraint(new double[]{0, 1}, Relationship.LEQ, 1)
        );
        SimplexTableau tableau = new SimplexTableau(f, constraints, GoalType.MINIMIZE, true, 1.0e-10, 1);
        tableau.setEntry(1, 2, 0.0);
        tableau.dropPhase1Objective();
        assertEquals(2, tableau.getWidth());
        assertEquals(2, tableau.getHeight());
    }
}
