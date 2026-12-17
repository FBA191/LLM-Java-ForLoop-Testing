package com.google.javascript.jscomp;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

  public void testIsAssignedOnceInLifetime_NoReferences() {
    ReferenceCollection referenceCollection = new ReferenceCollection();
    assertFalse(referenceCollection.isAssignedOnceInLifetime());
  }

  public void testIsAssignedOnceInLifetime_OneReferenceNotInLoop() {
    ReferenceCollection referenceCollection = new ReferenceCollection();
    Reference ref = new Reference(null, null, null);
    referenceCollection.add(ref);
    assertFalse(referenceCollection.isAssignedOnceInLifetime());
  }

  public void testIsAssignedOnceInLifetime_OneReferenceInLoop() {
    ReferenceCollection referenceCollection = new ReferenceCollection();
    Reference ref = new Reference(null, null, null);
    BasicBlock block = new BasicBlock(null, null);
    block.isLoop = true;
    ref.setBasicBlock(block);
    referenceCollection.add(ref);
    assertFalse(referenceCollection.isAssignedOnceInLifetime());
  }

  public void testIsAssignedOnceInLifetime_OneReferenceInFunction() {
    ReferenceCollection referenceCollection = new ReferenceCollection();
    Reference ref = new Reference(null, null, null);
    BasicBlock block = new BasicBlock(null, null);
    block.isFunction = true;
    ref.setBasicBlock(block);
    referenceCollection.add(ref);
    assertTrue(referenceCollection.isAssignedOnceInLifetime());
  }

  public void testIsAssignedOnceInLifetime_MultipleReferencesNotInLoop() {
    ReferenceCollection referenceCollection = new ReferenceCollection();
    Reference ref1 = new Reference(null, null, null);
    Reference ref2 = new Reference(null, null, null);
    referenceCollection.add(ref1);
    referenceCollection.add(ref2);
    assertFalse(referenceCollection.isAssignedOnceInLifetime());
  }

  public void testIsAssignedOnceInLifetime_MultipleReferencesInLoop() {
    ReferenceCollection referenceCollection = new ReferenceCollection();
    Reference ref1 = new Reference(null, null, null);
    Reference ref2 = new Reference(null, null, null);
    BasicBlock block = new BasicBlock(null, null);
    block.isLoop = true;
    ref1.setBasicBlock(block);
    ref2.setBasicBlock(block);
    referenceCollection.add(ref1);
    referenceCollection.add(ref2);
    assertFalse(referenceCollection.isAssignedOnceInLifetime());
  }

  public void testIsAssignedOnceInLifetime_MultipleReferencesInFunction() {
    ReferenceCollection referenceCollection = new ReferenceCollection();
    Reference ref1 = new Reference(null, null, null);
    Reference ref2 = new Reference(null, null, null);
    BasicBlock block = new BasicBlock(null, null);
    block.isFunction = true;
    ref1.setBasicBlock(block);
    ref2.setBasicBlock(block);
    referenceCollection.add(ref1);
    referenceCollection.add(ref2);
    assertTrue(referenceCollection.isAssignedOnceInLifetime());
  }
}
