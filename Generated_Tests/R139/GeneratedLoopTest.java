package org.apache.commons.math3.optimization.linear;

import org.apache.commons.math3.optimization.GoalType;
import org.apache.commons.math3.optimization.linear.LinearConstraint;
import org.apache.commons.math3.optimization.linear.LinearObjectiveFunction;
import org.apache.commons.math3.optimization.linear.Relationship;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.JUnit4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;

@RunWith(JUnit4.class)
public class GeneratedLoopTest extends TestCase {

    @Test
    public void testDropPhase1ObjectiveNoArtificialVariables() {
        SimplexTableau tableau = new SimplexTableau(
                new LinearObjectiveFunction(new double[]{1, 2}, 3),
                Arrays.asList(
                        new LinearConstraint(new double[]{1, 1}, Relationship.LEQ, 2),
                        new LinearConstraint(new double[]{1, -1}, Relationship.LEQ, 2)
                ),
                GoalType.MINIMIZE,
                false,
                0
        );

        tableau.dropPhase1Objective();

        assertEquals(2, tableau.getNumArtificialVariables());
        assertEquals(2, tableau.getNumSlackVariables());
        assertEquals(2, tableau.getNumDecisionVariables());
        assertEquals(2, tableau.getWidth());
        assertEquals(2, tableau.getHeight());
    }

    @Test
    public void testDropPhase1ObjectiveWithArtificialVariables() {
        SimplexTableau tableau = new SimplexTableau(
                new LinearObjectiveFunction(new double[]{1, 2}, 3),
                Arrays.asList(
                        new LinearConstraint(new double[]{1, 1}, Relationship.LEQ, 2),
                        new LinearConstraint(new double[]{1, -1}, Relationship.LEQ, 2)
                ),
                GoalType.MINIMIZE,
                true,
                0
        );

        tableau.dropPhase1Objective();

        assertEquals(0, tableau.getNumArtificialVariables());
        assertEquals(2, tableau.getNumSlackVariables());
        assertEquals(2, tableau.getNumDecisionVariables());
        assertEquals(2, tableau.getWidth());
        assertEquals(2, tableau.getHeight());
    }

    @Test
    public void testDropPhase1ObjectiveWithPositiveCostNonArtificialVariables() {
        SimplexTableau tableau = new SimplexTableau(
                new LinearObjectiveFunction(new double[]{1, 2, 3}, 4),
                Arrays.asList(
                        new LinearConstraint(new double[]{1, 1, 0}, Relationship.LEQ, 2),
                        new LinearConstraint(new double[]{1, -1, 0}, Relationship.LEQ, 2)
                ),
                GoalType.MINIMIZE,
                true,
                0
        );

        tableau.dropPhase1Objective();

        assertEquals(1, tableau.getNumArtificialVariables());
        assertEquals(2, tableau.getNumSlackVariables());
        assertEquals(2, tableau.getNumDecisionVariables());
        assertEquals(2, tableau.getWidth());
        assertEquals(2, tableau.getHeight());
    }

    @Test
    public void testDropPhase1ObjectiveWithNonBasicArtificialVariables() {
        SimplexTableau tableau = new SimplexTableau(
                new LinearObjectiveFunction(new double[]{1, 2, 3}, 4),
                Arrays.asList(
                        new LinearConstraint(new double[]{1, 1, 0}, Relationship.LEQ, 2),
                        new LinearConstraint(new double[]{1, -1, 0}, Relationship.LEQ, 2)
                ),
                GoalType.MINIMIZE,
                true,
                0
        );

        tableau.dropPhase1Objective();

        assertEquals(0, tableau.getNumArtificialVariables());
        assertEquals(2, tableau.getNumSlackVariables());
        assertEquals(2, tableau.getNumDecisionVariables());
        assertEquals(2, tableau.getWidth());
        assertEquals(2, tableau.getHeight());
    }
}
