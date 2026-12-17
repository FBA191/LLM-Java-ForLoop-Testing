package org.apache.commons.math3.optimization.linear;

import java.util.ArrayList;
import java.util.List;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

    public void testDropPhase1ObjectiveZeroIterations() {
        SimplexTableau tableau = new SimplexTableau(
            new LinearObjectiveFunction(new double[]{1, 1}, 0),
            new ArrayList<>(),
            GoalType.MINIMIZE,
            true,
            1.0,
            2
        );
        tableau.initializeColumnLabels();
        tableau.dropPhase1Objective();
        assertEquals(2, tableau.getWidth());
        assertEquals(1, tableau.getHeight());
    }

    public void testDropPhase1ObjectiveOneIteration() {
        SimplexTableau tableau = new SimplexTableau(
            new LinearObjectiveFunction(new double[]{1, 1}, 0),
            new ArrayList<>(),
            GoalType.MINIMIZE,
            true,
            1.0,
            3
        );
        tableau.initializeColumnLabels();
        tableau.setEntry(0, 2, 1.0);
        tableau.dropPhase1Objective();
        assertEquals(2, tableau.getWidth());
        assertEquals(1, tableau.getHeight());
    }

    public void testDropPhase1ObjectiveMultipleIterations() {
        SimplexTableau tableau = new SimplexTableau(
            new LinearObjectiveFunction(new double[]{1, 1, 1}, 0),
            new ArrayList<>(),
            GoalType.MINIMIZE,
            true,
            1.0,
            4
        );
        tableau.initializeColumnLabels();
        tableau.setEntry(0, 2, 1.0);
        tableau.setEntry(0, 3, 1.0);
        tableau.dropPhase1Objective();
        assertEquals(2, tableau.getWidth());
        assertEquals(1, tableau.getHeight());
    }

    public void testDropPhase1ObjectiveWithArtificialVariables() {
        SimplexTableau tableau = new SimplexTableau(
            new LinearObjectiveFunction(new double[]{1, 1, 1}, 0),
            new ArrayList<>(),
            GoalType.MINIMIZE,
            true,
            1.0,
            5
        );
        tableau.initializeColumnLabels();
        tableau.setEntry(0, 2, 1.0);
        tableau.setEntry(0, 3, 1.0);
        tableau.setEntry(0, 4, 1.0);
        tableau.setBasicRow(4, 0);
        tableau.dropPhase1Objective();
        assertEquals(2, tableau.getWidth());
        assertEquals(1, tableau.getHeight());
    }
}
