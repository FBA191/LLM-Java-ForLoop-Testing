package com.google.javascript.jscomp;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

  public void testAssignedOnceInLifetime() {
    ReferenceCollection referenceCollection = new ReferenceCollection();
    Reference reference = ReferenceCollectingCallback.Reference.createRefForTest(new CompilerInput());
    referenceCollection.add(reference);
    assertTrue(referenceCollection.isAssignedOnceInLifetime());
  }

  public void testAssignedTwiceInLifetime() {
    ReferenceCollection referenceCollection = new ReferenceCollection();
    Reference reference1 = ReferenceCollectingCallback.Reference.createRefForTest(new CompilerInput());
    Reference reference2 = ReferenceCollectingCallback.Reference.createRefForTest(new CompilerInput());
    referenceCollection.add(reference1);
    referenceCollection.add(reference2);
    assertFalse(referenceCollection.isAssignedOnceInLifetime());
  }

  public void testInLoop() {
    ReferenceCollection referenceCollection = new ReferenceCollection();
    Reference reference = ReferenceCollectingCallback.Reference.createRefForTest(new CompilerInput());
    BasicBlock basicBlock = new BasicBlock(reference.getBasicBlock());
    basicBlock.setLoop(true);
    referenceCollection.add(reference);
    assertFalse(referenceCollection.isAssignedOnceInLifetime());
  }

  public void testNullReference() {
    ReferenceCollection referenceCollection = new ReferenceCollection();
    assertFalse(referenceCollection.isAssignedOnceInLifetime());
  }
}
