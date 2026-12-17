package com.google.javascript.jscomp;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

  public void testIsAssignedOnceInLifetime_NoAssignments() {
    ReferenceCollection refCollection = new ReferenceCollection();
    assertFalse(refCollection.isAssignedOnceInLifetime());
  }

  public void testIsAssignedOnceInLifetime_SingleAssignment() {
    ReferenceCollection refCollection = new ReferenceCollection();
    Reference ref = new Reference(/* node */ null, /* traversal */ null, /* block */ null);
    refCollection.add(ref);
    assertTrue(refCollection.isAssignedOnceInLifetime());
  }

  public void testIsAssignedOnceInLifetime_MultipleAssignments() {
    ReferenceCollection refCollection = new ReferenceCollection();
    Reference ref1 = new Reference(/* node */ null, /* traversal */ null, /* block */ null);
    Reference ref2 = new Reference(/* node */ null, /* traversal */ null, /* block */ null);
    refCollection.add(ref1);
    refCollection.add(ref2);
    assertFalse(refCollection.isAssignedOnceInLifetime());
  }

  public void testIsAssignedOnceInLifetime_AssignmentInLoop() {
    ReferenceCollection refCollection = new ReferenceCollection();
    Reference ref = new Reference(/* node */ null, /* traversal */ null, /* block */ null);
    refCollection.add(ref);
    BasicBlock block = new BasicBlock(/* parent */ null, /* node */ null);
    block.isLoop = true;
    ref.setBasicBlock(block);
    assertFalse(refCollection.isAssignedOnceInLifetime());
  }

  public void testIsAssignedOnceInLifetime_AssignmentInFunction() {
    ReferenceCollection refCollection = new ReferenceCollection();
    Reference ref = new Reference(/* node */ null, /* traversal */ null, /* block */ null);
    refCollection.add(ref);
    BasicBlock block = new BasicBlock(/* parent */ null, /* node */ null);
    block.isFunction = true;
    ref.setBasicBlock(block);
    assertTrue(refCollection.isAssignedOnceInLifetime());
  }
}
