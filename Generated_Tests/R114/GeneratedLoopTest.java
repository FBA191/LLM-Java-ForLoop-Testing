package org.apache.commons.math3.optimization.linear;

import org.apache.commons.math3.optimization.GoalType;
import org.apache.commons.math3.optimization.linear.LinearConstraint;
import org.apache.commons.math3.optimization.linear.LinearObjectiveFunction;
import org.apache.commons.math3.optimization.linear.Relationship;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.JUnit4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.apache.commons.math3.optimization.linear.Relationship.EQ;
import static org.apache.commons.math3.optimization.linear.Relationship.LEQ;
import static org.apache.commons.math3.optimization.linear.Relationship.GEQ;

@RunWith(JUnit4.class)
public class GeneratedLoopTest extends TestCase {

    @Test
    public void testDropPhase1Objective() {
        // Create a SimplexTableau with a phase 1 objective function
        LinearObjectiveFunction objective = new LinearObjectiveFunction(new double[]{1, 2, 3}, 4);
        List<LinearConstraint> constraints = Arrays.asList(
                new LinearConstraint(new double[]{1, 0, 0}, LEQ, 1),
                new LinearConstraint(new double[]{0, 1, 0}, LEQ, 1),
                new LinearConstraint(new double[]{0, 0, 1}, LEQ, 1)
        );
        SimplexTableau tableau = new SimplexTableau(objective, constraints, GoalType.MINIMIZE, true, 0);

        // Call the method to drop the phase 1 objective
        tableau.dropPhase1Objective();

        // Check the number of columns after dropping the phase 1 objective
        int numColumns = tableau.getWidth();
        int numArtificialVariables = tableau.getNumArtificialVariables();
        Assert.assertEquals("Number of columns should be reduced by the number of artificial variables", numColumns - numArtificialVariables, tableau.getWidth());

        // Check that the phase 1 objective function is no longer present
        Assert.assertEquals("Number of objective functions should be 1 after dropping phase 1", 1, tableau.getNumObjectiveFunctions());

        // Check that the artificial variables are removed
        for (int i = 0; i < numArtificialVariables; i++) {
            int col = i + tableau.getArtificialVariableOffset();
            Assert.assertNull("Basic row for artificial variable should be null", tableau.getBasicRow(col));
        }
    }
}
