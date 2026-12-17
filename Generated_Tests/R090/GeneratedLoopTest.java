package com.google.javascript.jscomp;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

  public void testIsAssignedOnceInLifetime_NoAssignments() {
    ReferenceCollection referenceCollection = new ReferenceCollection();
    assertFalse(referenceCollection.isAssignedOnceInLifetime());
  }

  public void testIsAssignedOnceInLifetime_OneAssignmentOutsideLoop() {
    ReferenceCollection referenceCollection = new ReferenceCollection();
    Reference ref = new Reference(null, null, null);
    referenceCollection.add(ref);
    assertFalse(referenceCollection.isAssignedOnceInLifetime());
  }

  public void testIsAssignedOnceInLifetime_OneAssignmentInsideLoop() {
    ReferenceCollection referenceCollection = new ReferenceCollection();
    Reference ref = new Reference(null, null, null);
    BasicBlock block = new BasicBlock(null, null);
    block.isLoop = true;
    ref.setBasicBlock(block);
    referenceCollection.add(ref);
    assertFalse(referenceCollection.isAssignedOnceInLifetime());
  }

  public void testIsAssignedOnceInLifetime_OneAssignmentInFunction() {
    ReferenceCollection referenceCollection = new ReferenceCollection();
    Reference ref = new Reference(null, null, null);
    BasicBlock block = new BasicBlock(null, null);
    block.isFunction = true;
    ref.setBasicBlock(block);
    referenceCollection.add(ref);
    assertTrue(referenceCollection.isAssignedOnceInLifetime());
  }

  public void testIsAssignedOnceInLifetime_MultipleAssignments() {
    ReferenceCollection referenceCollection = new ReferenceCollection();
    Reference ref1 = new Reference(null, null, null);
    Reference ref2 = new Reference(null, null, null);
    referenceCollection.add(ref1);
    referenceCollection.add(ref2);
    assertFalse(referenceCollection.isAssignedOnceInLifetime());
  }

  public void testIsAssignedOnceInLifetime_NoLoop() {
    ReferenceCollection referenceCollection = new ReferenceCollection();
    Reference ref = new Reference(null, null, null);
    BasicBlock block = new BasicBlock(null, null);
    block.isLoop = false;
    ref.setBasicBlock(block);
    referenceCollection.add(ref);
    assertTrue(referenceCollection.isAssignedOnceInLifetime());
  }

  public void testIsAssignedOnceInLifetime_LoopBeforeAssignment() {
    ReferenceCollection referenceCollection = new ReferenceCollection();
    Reference ref = new Reference(null, null, null);
    BasicBlock block1 = new BasicBlock(null, null);
    block1.isLoop = true;
    BasicBlock block2 = new BasicBlock(block1, null);
    ref.setBasicBlock(block2);
    referenceCollection.add(ref);
    assertFalse(referenceCollection.isAssignedOnceInLifetime());
  }

  public void testIsAssignedOnceInLifetime_LoopAfterAssignment() {
    ReferenceCollection referenceCollection = new ReferenceCollection();
    Reference ref = new Reference(null, null, null);
    BasicBlock block1 = new BasicBlock(null, null);
    ref.setBasicBlock(block1);
    BasicBlock block2 = new BasicBlock(block1, null);
    block2.isLoop = true;
    referenceCollection.add(ref);
    assertTrue(referenceCollection.isAssignedOnceInLifetime());
  }
}
