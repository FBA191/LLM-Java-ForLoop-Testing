package org.apache.commons.math3.optimization.linear;

import org.apache.commons.math3.optimization.GoalType;
import org.apache.commons.math3.optimization.linear.LinearConstraint;
import org.apache.commons.math3.optimization.linear.LinearObjectiveFunction;
import org.apache.commons.math3.optimization.linear.Relationship;
import org.apache.commons.math3.linear.Array2DRowRealMatrix;
import org.apache.commons.math3.linear.RealVector;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.JUnit4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RunWith(JUnit4.class)
public class GeneratedLoopTest extends TestCase {

    @Test
    public void testDropPhase1Objective() {
        // Arrange
        SimplexTableau tableau = new SimplexTableau(
                new LinearObjectiveFunction(new double[]{1, 2, 3}, 4),
                Arrays.asList(
                        new LinearConstraint(new double[]{1, 0, 0}, Relationship.LEQ, 1),
                        new LinearConstraint(new double[]{0, 1, 0}, Relationship.LEQ, 1),
                        new LinearConstraint(new double[]{0, 0, 1}, Relationship.LEQ, 1)
                ),
                GoalType.MINIMIZE,
                true,
                0.0
        );

        // Act
        tableau.dropPhase1Objective();

        // Assert
        Assert.assertEquals(2, tableau.getWidth(), 0.0);
        Assert.assertEquals(3, tableau.getHeight(), 0.0);
        Assert.assertEquals(0, tableau.getNumArtificialVariables(), 0.0);
        Assert.assertEquals(2, tableau.getNumDecisionVariables(), 0.0);
        Assert.assertEquals(2, tableau.getNumSlackVariables(), 0.0);
        Assert.assertEquals(4, tableau.getEntry(0, 0), 0.0);
        Assert.assertEquals(2, tableau.getEntry(0, 1), 0.0);
        Assert.assertEquals(1, tableau.getEntry(1, 0), 0.0);
        Assert.assertEquals(1, tableau.getEntry(1, 1), 0.0);
        Assert.assertEquals(1, tableau.getEntry(2, 0), 0.0);
        Assert.assertEquals(1, tableau.getEntry(2, 1), 0.0);
    }
}
