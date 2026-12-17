package org.apache.commons.math3.optimization.linear;

import junit.framework.TestCase;
import org.apache.commons.math3.linear.Array2DRowRealMatrix;
import org.apache.commons.math3.linear.RealVector;
import org.apache.commons.math3.optimization.GoalType;
import org.apache.commons.math3.optimization.linear.LinearObjectiveFunction;
import org.apache.commons.math3.optimization.linear.LinearConstraint;
import org.apache.commons.math3.optimization.linear.Relationship;

import java.util.ArrayList;
import java.util.List;

public class GeneratedLoopTest extends TestCase {

    private SimplexTableau tableau;

    @Override
    protected void setUp() throws Exception {
        super.setUp();
        // Initialize a SimplexTableau with some constraints and objective function
        LinearObjectiveFunction f = new LinearObjectiveFunction(new double[]{1, 2}, 0);
        List<LinearConstraint> constraints = new ArrayList<>();
        constraints.add(new LinearConstraint(new double[]{1, 0}, Relationship.LEQ, 1));
        constraints.add(new LinearConstraint(new double[]{0, 1}, Relationship.LEQ, 1));
        tableau = new SimplexTableau(f, constraints, GoalType.MINIMIZE, true, 1.0);
    }

    public void testDropPhase1ObjectiveNoPhase1Objective() {
        // No phase 1 objective function, should return immediately
        tableau.setNumObjectiveFunctions(0);
        tableau.dropPhase1Objective();
        assertEquals(0, tableau.getNumObjectiveFunctions());
    }

    public void testDropPhase1ObjectiveOneIteration() {
        // One iteration of the loop, positive cost non-artificial variable
        tableau.setNumObjectiveFunctions(1);
        tableau.setEntry(0, 1, 1.0);
        tableau.dropPhase1Objective();
        assertEquals(0, tableau.getNumObjectiveFunctions());
    }

    public void testDropPhase1ObjectiveMultipleIterations() {
        // Multiple iterations of the loop, positive cost non-artificial variables
        tableau.setNumObjectiveFunctions(1);
        tableau.setEntry(0, 1, 1.0);
        tableau.setEntry(0, 2, 1.0);
        tableau.dropPhase1Objective();
        assertEquals(0, tableau.getNumObjectiveFunctions());
    }

    public void testDropPhase1ObjectiveNonBasicArtificialVariables() {
        // Non-basic artificial variables
        tableau.setNumObjectiveFunctions(1);
        tableau.setNumArtificialVariables(1);
        tableau.setEntry(0, 3, 0.0);
        tableau.dropPhase1Objective();
        assertEquals(0, tableau.getNumArtificialVariables());
    }

    public void testDropPhase1ObjectiveAllConditions() {
        // All conditions: positive cost non-artificial variables and non-basic artificial variables
        tableau.setNumObjectiveFunctions(1);
        tableau.setNumArtificialVariables(1);
        tableau.setEntry(0, 1, 1.0);
        tableau.setEntry(0, 3, 0.0);
        tableau.dropPhase1Objective();
        assertEquals(0, tableau.getNumObjectiveFunctions());
        assertEquals(0, tableau.getNumArtificialVariables());
    }
}
