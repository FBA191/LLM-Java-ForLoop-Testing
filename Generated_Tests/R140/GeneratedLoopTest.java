package org.apache.commons.math3.optimization.linear;

import org.apache.commons.math3.optimization.GoalType;
import org.apache.commons.math3.optimization.linear.LinearConstraint;
import org.apache.commons.math3.optimization.linear.LinearObjectiveFunction;
import org.apache.commons.math3.optimization.PointValuePair;
import org.apache.commons.math3.optimization.linear.Relationship;
import org.apache.commons.math3.linear.RealVector;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.JUnit4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.apache.commons.math3.optimization.linear.SimplexTableau.getNumObjectiveFunctions;
import static org.apache.commons.math3.optimization.linear.SimplexTableau.getArtificialVariableOffset;
import static org.apache.commons.math3.optimization.linear.SimplexTableau.getHeight;
import static org.apache.commons.math3.optimization.linear.SimplexTableau.getWidth;

@RunWith(JUnit4.class)
public class GeneratedLoopTest extends TestCase {

    @Test
    public void testDropPhase1ObjectiveWithZeroIterations() {
        SimplexTableau tableau = new SimplexTableau(
                new LinearObjectiveFunction(new double[]{1, 2, 3}, 4),
                Arrays.asList(
                        new LinearConstraint(new double[]{1, 2, 3}, Relationship.EQ, 4),
                        new LinearConstraint(new double[]{1, 2, 3}, Relationship.LEQ, 5)
                ),
                GoalType.MINIMIZE, true, 0.0
        );

        // Zero iterations because getNumObjectiveFunctions() == 1
        tableau.dropPhase1Objective();

        // Check that the tableau was not modified
        Assert.assertEquals(3, tableau.getNumDecisionVariables());
        Assert.assertEquals(2, tableau.getNumSlackVariables());
        Assert.assertEquals(2, tableau.getNumArtificialVariables());
        Assert.assertEquals(2, tableau.getArtificialVariableOffset());
        Assert.assertEquals(5, tableau.getHeight());
        Assert.assertEquals(5, tableau.getWidth());
    }

    @Test
    public void testDropPhase1ObjectiveWithOneIteration() {
        SimplexTableau tableau = new SimplexTableau(
                new LinearObjectiveFunction(new double[]{1, 2, 3}, 4),
                Arrays.asList(
                        new LinearConstraint(new double[]{1, 2, 3}, Relationship.EQ, 4),
                        new LinearConstraint(new double[]{1, 2, 3}, Relationship.LEQ, 5)
                ),
                GoalType.MINIMIZE, true, 0.0
        );

        // One iteration because getNumObjectiveFunctions() > 1
        tableau.dropPhase1Objective();

        // Check that the phase 1 objective function was removed
        Assert.assertEquals(2, tableau.getNumObjectiveFunctions());
        Assert.assertEquals(2, tableau.getArtificialVariableOffset());
        Assert.assertEquals(1, tableau.getNumArtificialVariables());
        Assert.assertEquals(4, tableau.getHeight());
        Assert.assertEquals(4, tableau.getWidth());
    }

    @Test
    public void testDropPhase1ObjectiveWithMultipleIterations() {
        SimplexTableau tableau = new SimplexTableau(
                new LinearObjectiveFunction(new double[]{1, 2, 3, 4}, 5),
                Arrays.asList(
                        new LinearConstraint(new double[]{1, 2, 3, 4}, Relationship.EQ, 5),
                        new LinearConstraint(new double[]{1, 2, 3, 4}, Relationship.LEQ, 6)
                ),
                GoalType.MINIMIZE, true, 0.0
        );

        // Multiple iterations because getNumObjectiveFunctions() > 1
        tableau.dropPhase1Objective();

        // Check that the phase 1 objective function was removed
        Assert.assertEquals(3, tableau.getNumObjectiveFunctions());
        Assert.assertEquals(3, tableau.getArtificialVariableOffset());
        Assert.assertEquals(2, tableau.getNumArtificialVariables());
        Assert.assertEquals(4, tableau.getHeight());
        Assert.assertEquals(4, tableau.getWidth());
    }
}
