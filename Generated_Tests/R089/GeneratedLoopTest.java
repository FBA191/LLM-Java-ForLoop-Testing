package com.google.javascript.jscomp;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

  public void testIsAssignedOnceInLifetime_NoAssignments() {
    ReferenceCollection referenceCollection = new ReferenceCollection();
    assertFalse(referenceCollection.isAssignedOnceInLifetime());
  }

  public void testIsAssignedOnceInLifetime_SingleAssignment() {
    ReferenceCollection referenceCollection = new ReferenceCollection();
    Reference reference = new Reference(/* node, traversal, block */);
    referenceCollection.add(reference);
    assertTrue(referenceCollection.isAssignedOnceInLifetime());
  }

  public void testIsAssignedOnceInLifetime_MultipleAssignments() {
    ReferenceCollection referenceCollection = new ReferenceCollection();
    Reference reference1 = new Reference(/* node, traversal, block */);
    Reference reference2 = new Reference(/* node, traversal, block */);
    referenceCollection.add(reference1);
    referenceCollection.add(reference2);
    assertFalse(referenceCollection.isAssignedOnceInLifetime());
  }

  public void testIsAssignedOnceInLifetime_AssignmentInLoop() {
    ReferenceCollection referenceCollection = new ReferenceCollection();
    Reference reference = new Reference(/* node, traversal, block */);
    referenceCollection.add(reference);
    BasicBlock block = new BasicBlock(/* parent, node */);
    block.isLoop = true;
    reference.setBasicBlock(block);
    assertFalse(referenceCollection.isAssignedOnceInLifetime());
  }

  public void testIsAssignedOnceInLifetime_AssignmentInFunction() {
    ReferenceCollection referenceCollection = new ReferenceCollection();
    Reference reference = new Reference(/* node, traversal, block */);
    referenceCollection.add(reference);
    BasicBlock block = new BasicBlock(/* parent, node */);
    block.isFunction = true;
    reference.setBasicBlock(block);
    assertTrue(referenceCollection.isAssignedOnceInLifetime());
  }
}
