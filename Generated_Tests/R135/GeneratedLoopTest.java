package org.apache.commons.math3.optimization.linear;

import org.apache.commons.math3.optimization.GoalType;
import org.apache.commons.math3.optimization.linear.LinearConstraint;
import org.apache.commons.math3.optimization.linear.LinearObjectiveFunction;
import org.apache.commons.math3.optimization.linear.Relationship;
import org.apache.commons.math3.linear.Array2DRowRealMatrix;
import org.apache.commons.math3.linear.RealVector;
import org.junit.Assert;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GeneratedLoopTest extends junit.framework.TestCase {

    @Test
    public void testDropPhase1ObjectiveWithZeroIterations() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[]{1, 2, 3}, 0),
                Arrays.asList(new LinearConstraint(new double[]{1, 0, 0}, Relationship.LEQ, 1),
                              new LinearConstraint(new double[]{0, 1, 0}, Relationship.LEQ, 1),
                              new LinearConstraint(new double[]{0, 0, 1}, Relationship.LEQ, 1)),
                GoalType.MINIMIZE, true, 0);

        tableau.dropPhase1Objective();

        // Check that the phase 1 objective function is not present
        Assert.assertEquals(1, tableau.getNumObjectiveFunctions());
        // Check that the artificial variables are not present
        Assert.assertEquals(0, tableau.getNumArtificialVariables());
    }

    @Test
    public void testDropPhase1ObjectiveWithOneIteration() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[]{1, 2, 3}, 0),
                Arrays.asList(new LinearConstraint(new double[]{1, 0, 0}, Relationship.LEQ, 1),
                              new LinearConstraint(new double[]{0, 1, 0}, Relationship.LEQ, 1),
                              new LinearConstraint(new double[]{0, 0, 1}, Relationship.LEQ, 1),
                              new LinearConstraint(new double[]{0, 0, 1}, Relationship.LEQ, 1)),
                GoalType.MINIMIZE, true, 0);

        tableau.dropPhase1Objective();

        // Check that the phase 1 objective function is not present
        Assert.assertEquals(1, tableau.getNumObjectiveFunctions());
        // Check that the artificial variables are not present
        Assert.assertEquals(0, tableau.getNumArtificialVariables());
        // Check that the matrix has the correct number of columns
        Assert.assertEquals(3, tableau.getWidth());
    }

    @Test
    public void testDropPhase1ObjectiveWithMultipleIterations() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[]{1, 2, 3}, 0),
                Arrays.asList(new LinearConstraint(new double[]{1, 0, 0}, Relationship.LEQ, 1),
                              new LinearConstraint(new double[]{0, 1, 0}, Relationship.LEQ, 1),
                              new LinearConstraint(new double[]{0, 0, 1}, Relationship.LEQ, 1),
                              new LinearConstraint(new double[]{0, 0, 1}, Relationship.LEQ, 1),
                              new LinearConstraint(new double[]{0, 0, 1}, Relationship.LEQ, 1)),
                GoalType.MINIMIZE, true, 0);

        tableau.dropPhase1Objective();

        // Check that the phase 1 objective function is not present
        Assert.assertEquals(1, tableau.getNumObjectiveFunctions());
        // Check that the artificial variables are not present
        Assert.assertEquals(0, tableau.getNumArtificialVariables());
        // Check that the matrix has the correct number of columns
        Assert.assertEquals(3, tableau.getWidth());
    }
}
