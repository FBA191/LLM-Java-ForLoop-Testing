package com.google.javascript.jscomp;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

  public void testNoAssignments() {
    ReferenceCollection collection = new ReferenceCollection();
    assertFalse(collection.isAssignedOnceInLifetime());
  }

  public void testSingleAssignment() {
    ReferenceCollection collection = new ReferenceCollection();
    Reference ref = ReferenceCollectingCallback.Reference.createRefForTest(new CompilerInput());
    collection.add(ref);
    assertTrue(collection.isAssignedOnceInLifetime());
  }

  public void testMultipleAssignments() {
    ReferenceCollection collection = new ReferenceCollection();
    Reference ref1 = ReferenceCollectingCallback.Reference.createRefForTest(new CompilerInput());
    Reference ref2 = ReferenceCollectingCallback.Reference.createRefForTest(new CompilerInput());
    collection.add(ref1);
    collection.add(ref2);
    assertFalse(collection.isAssignedOnceInLifetime());
  }

  public void testLoop() {
    ReferenceCollection collection = new ReferenceCollection();
    Reference ref = ReferenceCollectingCallback.Reference.createRefForTest(new CompilerInput());
    BasicBlock block = new BasicBlock(ref.getBasicBlock());
    block.setLoop(true);
    collection.add(ref);
    assertFalse(collection.isAssignedOnceInLifetime());
  }

  public void testLoopWithFunction() {
    ReferenceCollection collection = new ReferenceCollection();
    Reference ref = ReferenceCollectingCallback.Reference.createRefForTest(new CompilerInput());
    BasicBlock block = new BasicBlock(ref.getBasicBlock());
    block.setFunction(true);
    collection.add(ref);
    assertTrue(collection.isAssignedOnceInLifetime());
  }

  public void testLoopWithFunctionAndAssignment() {
    ReferenceCollection collection = new ReferenceCollection();
    Reference ref = ReferenceCollectingCallback.Reference.createRefForTest(new CompilerInput());
    BasicBlock block = new BasicBlock(ref.getBasicBlock());
    block.setFunction(true);
    Reference ref2 = ReferenceCollectingCallback.Reference.createRefForTest(new CompilerInput());
    collection.add(ref);
    collection.add(ref2);
    assertFalse(collection.isAssignedOnceInLifetime());
  }
}
