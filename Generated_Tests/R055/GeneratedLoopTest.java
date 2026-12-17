package org.apache.commons.math3.optimization.linear;

import org.apache.commons.math3.linear.Array2DRowRealMatrix;
import org.apache.commons.math3.linear.RealVector;
import org.apache.commons.math3.optimization.GoalType;
import org.apache.commons.math3.optimization.linear.LinearObjectiveFunction;
import org.apache.commons.math3.optimization.linear.LinearConstraint;
import org.apache.commons.math3.optimization.linear.Relationship;
import junit.framework.TestCase;

import java.util.Arrays;
import java.util.Collections;

public class GeneratedLoopTest extends TestCase {

    public void testDropPhase1ObjectiveNoPhase1Objective() {
        LinearObjectiveFunction f = new LinearObjectiveFunction(new double[]{1, 2}, 0);
        LinearConstraint c1 = new LinearConstraint(new double[]{1, 0}, Relationship.LEQ, 1);
        LinearConstraint c2 = new LinearConstraint(new double[]{0, 1}, Relationship.LEQ, 1);
        SimplexTableau tableau = new SimplexTableau(f, Arrays.asList(c1, c2), GoalType.MINIMIZE, true, 1e-10);
        tableau.dropPhase1Objective();
        assertEquals(2, tableau.getNumObjectiveFunctions());
        assertEquals(2, tableau.getNumArtificialVariables());
    }

    public void testDropPhase1ObjectivePositiveCostNonArtificialVariables() {
        LinearObjectiveFunction f = new LinearObjectiveFunction(new double[]{1, 2}, 0);
        LinearConstraint c1 = new LinearConstraint(new double[]{1, 0}, Relationship.LEQ, 1);
        LinearConstraint c2 = new LinearConstraint(new double[]{0, 1}, Relationship.LEQ, 1);
        SimplexTableau tableau = new SimplexTableau(f, Arrays.asList(c1, c2), GoalType.MINIMIZE, true, 1e-10);
        tableau.setEntry(0, 1, 1.1);
        tableau.dropPhase1Objective();
        assertEquals(2, tableau.getNumObjectiveFunctions());
        assertEquals(1, tableau.getNumArtificialVariables());
    }

    public void testDropPhase1ObjectiveNonBasicArtificialVariables() {
        LinearObjectiveFunction f = new LinearObjectiveFunction(new double[]{1, 2}, 0);
        LinearConstraint c1 = new LinearConstraint(new double[]{1, 0}, Relationship.LEQ, 1);
        LinearConstraint c2 = new LinearConstraint(new double[]{0, 1}, Relationship.LEQ, 1);
        SimplexTableau tableau = new SimplexTableau(f, Arrays.asList(c1, c2), GoalType.MINIMIZE, true, 1e-10);
        tableau.setBasicRow(1, 0);
        tableau.dropPhase1Objective();
        assertEquals(2, tableau.getNumObjectiveFunctions());
        assertEquals(1, tableau.getNumArtificialVariables());
    }

    public void testDropPhase1ObjectiveAllConditions() {
        LinearObjectiveFunction f = new LinearObjectiveFunction(new double[]{1, 2}, 0);
        LinearConstraint c1 = new LinearConstraint(new double[]{1, 0}, Relationship.LEQ, 1);
        LinearConstraint c2 = new LinearConstraint(new double[]{0, 1}, Relationship.LEQ, 1);
        SimplexTableau tableau = new SimplexTableau(f, Arrays.asList(c1, c2), GoalType.MINIMIZE, true, 1e-10);
        tableau.setEntry(0, 1, 1.1);
        tableau.setBasicRow(1, 0);
        tableau.dropPhase1Objective();
        assertEquals(2, tableau.getNumObjectiveFunctions());
        assertEquals(0, tableau.getNumArtificialVariables());
    }
}
