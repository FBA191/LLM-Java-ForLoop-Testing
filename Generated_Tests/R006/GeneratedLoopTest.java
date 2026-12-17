package com.google.javascript.jscomp;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

    public void testZeroIterations() {
        ReferenceCollection referenceCollection = new ReferenceCollection();
        Reference ref = referenceCollection.getOneAndOnlyAssignment();
        assertTrue(ref == null);
        assertTrue(referenceCollection.isAssignedOnceInLifetime());
    }

    public void testOneIteration() {
        ReferenceCollection referenceCollection = new ReferenceCollection();
        Reference ref = referenceCollection.getOneAndOnlyAssignment();
        BasicBlock block = ref.getBasicBlock();
        assertTrue(block != null);
        assertTrue(block.getParent() == null);
        assertTrue(referenceCollection.isAssignedOnceInLifetime());
    }

    public void testMultipleIterations() {
        ReferenceCollection referenceCollection = new ReferenceCollection();
        Reference ref = referenceCollection.getOneAndOnlyAssignment();
        BasicBlock block = ref.getBasicBlock();
        assertTrue(block != null);
        BasicBlock parent = block.getParent();
        assertTrue(parent != null);
        BasicBlock grandparent = parent.getParent();
        assertTrue(grandparent != null);
        assertTrue(referenceCollection.isAssignedOnceInLifetime());
    }

    public void testLoop() {
        ReferenceCollection referenceCollection = new ReferenceCollection();
        Reference ref = referenceCollection.getOneAndOnlyAssignment();
        BasicBlock block = ref.getBasicBlock();
        assertTrue(block != null);
        block.setIsLoop(true);
        assertFalse(referenceCollection.isAssignedOnceInLifetime());
    }

    public void testFunction() {
        ReferenceCollection referenceCollection = new ReferenceCollection();
        Reference ref = referenceCollection.getOneAndOnlyAssignment();
        BasicBlock block = ref.getBasicBlock();
        assertTrue(block != null);
        block.setIsFunction(true);
        assertTrue(referenceCollection.isAssignedOnceInLifetime());
    }
}
