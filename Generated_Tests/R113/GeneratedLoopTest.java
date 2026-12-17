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
import static org.apache.commons.math3.optimization.linear.SimplexTableau.getBasicRow;
import static org.apache.commons.math3.optimization.linear.SimplexTableau.getWidth;
import static org.apache.commons.math3.optimization.linear.SimplexTableau.getHeight;

@RunWith(JUnit4.class)
public class GeneratedLoopTest extends TestCase {

    @Test
    public void testDropPhase1ObjectiveWithNoObjectiveFunctions() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[]{0}, 0),
                Arrays.asList(new LinearConstraint(new double[]{0}, Relationship.EQ, 0)),
                GoalType.MINIMIZE, false, 0);
        tableau.dropPhase1Objective();
        Assert.assertEquals(0, tableau.getNumObjectiveFunctions(), 0.0);
    }

    @Test
    public void testDropPhase1ObjectiveWithOneObjectiveFunction() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[]{1}, 0),
                Arrays.asList(new LinearConstraint(new double[]{0}, Relationship.EQ, 0)),
                GoalType.MINIMIZE, false, 0);
        tableau.dropPhase1Objective();
        Assert.assertEquals(1, tableau.getNumObjectiveFunctions(), 0.0);
    }

    @Test
    public void testDropPhase1ObjectiveWithMultipleObjectiveFunctions() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[]{1, 2}, 0),
                Arrays.asList(new LinearConstraint(new double[]{0, 0}, Relationship.EQ, 0)),
                GoalType.MINIMIZE, false, 0);
        tableau.dropPhase1Objective();
        Assert.assertEquals(2, tableau.getNumObjectiveFunctions(), 0.0);
    }

    @Test
    public void testDropPhase1ObjectiveWithPositiveCostNonArtificialVariables() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[]{1, 2}, 0),
                Arrays.asList(new LinearConstraint(new double[]{0, 0}, Relationship.EQ, 0)),
                GoalType.MINIMIZE, false, 2);
        tableau.dropPhase1Objective();
        Assert.assertEquals(2, tableau.getNumObjectiveFunctions(), 0.0);
    }

    @Test
    public void testDropPhase1ObjectiveWithNonBasicArtificialVariables() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[]{1, 2}, 0),
                Arrays.asList(new LinearConstraint(new double[]{0, 0}, Relationship.EQ, 0)),
                GoalType.MINIMIZE, false, 2);
        tableau.dropPhase1Objective();
        Assert.assertEquals(0, tableau.getNumArtificialVariables(), 0.0);
    }

    @Test
    public void testDropPhase1ObjectiveWithNoArtificialVariables() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[]{1, 2}, 0),
                Arrays.asList(new LinearConstraint(new double[]{0, 0}, Relationship.EQ, 0)),
                GoalType.MINIMIZE, false, 1);
        tableau.dropPhase1Objective();
        Assert.assertEquals(2, tableau.getNumObjectiveFunctions(), 0.0);
    }

    @Test
    public void testDropPhase1ObjectiveWithAllArtificialVariablesBasic() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[]{1, 2}, 0),
                Arrays.asList(new LinearConstraint(new double[]{0, 0}, Relationship.EQ, 0)),
                GoalType.MINIMIZE, false, 2);
        for (int i = 0; i < 2; i++) {
            tableau.getBasicRow(i + 2) = i;
        }
        tableau.dropPhase1Objective();
        Assert.assertEquals(2, tableau.getNumObjectiveFunctions(), 0.0);
    }

    @Test
    public void testDropPhase1ObjectiveWithZeroIterations() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[]{1, 2}, 0),
                Arrays.asList(new LinearConstraint(new double[]{0, 0}, Relationship.EQ, 0)),
                GoalType.MINIMIZE, false, 1);
        tableau.dropPhase1Objective();
        Assert.assertEquals(2, tableau.getNumObjectiveFunctions(), 0.0);
    }

    @Test
    public void testDropPhase1ObjectiveWithOneIteration() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[]{1, 2}, 0),
                Arrays.asList(new LinearConstraint(new double[]{0, 0}, Relationship.EQ, 0)),
                GoalType.MINIMIZE, false, 2);
        tableau.dropPhase1Objective();
        Assert.assertEquals(2, tableau.getNumObjectiveFunctions(), 0.0);
    }

    @Test
    public void testDropPhase1ObjectiveWithMultipleIterations() {
        SimplexTableau tableau = new SimplexTableau(new LinearObjectiveFunction(new double[]{1, 2, 3}, 0),
                Arrays.asList(new LinearConstraint(new double[]{0, 0, 0}, Relationship.EQ, 0)),
                GoalType.MINIMIZE, false, 3);
        tableau.dropPhase1Objective();
        Assert.assertEquals(3, tableau.getNumObjectiveFunctions(), 0.0);
    }
}
