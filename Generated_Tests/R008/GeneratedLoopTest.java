package com.google.javascript.jscomp;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

  public void testNoAssignments() {
    ReferenceCollection refCollection = new ReferenceCollection();
    assertFalse(refCollection.isAssignedOnceInLifetime());
  }

  public void testSingleAssignment() {
    ReferenceCollection refCollection = new ReferenceCollection();
    Reference ref = ReferenceCollectingCallback.Reference.createRefForTest(new CompilerInput());
    refCollection.add(ref);
    assertTrue(refCollection.isAssignedOnceInLifetime());
  }

  public void testMultipleAssignments() {
    ReferenceCollection refCollection = new ReferenceCollection();
    Reference ref1 = ReferenceCollectingCallback.Reference.createRefForTest(new CompilerInput());
    Reference ref2 = ReferenceCollectingCallback.Reference.createRefForTest(new CompilerInput());
    refCollection.add(ref1);
    refCollection.add(ref2);
    assertFalse(refCollection.isAssignedOnceInLifetime());
  }

  public void testLoop() {
    ReferenceCollection refCollection = new ReferenceCollection();
    Reference ref = ReferenceCollectingCallback.Reference.createRefForTest(new CompilerInput());
    BasicBlock block = new BasicBlock(null, null);
    block.setIsLoop(true);
    ref.setBasicBlock(block);
    refCollection.add(ref);
    assertFalse(refCollection.isAssignedOnceInLifetime());
  }

  public void testLoopWithFunction() {
    ReferenceCollection refCollection = new ReferenceCollection();
    Reference ref = ReferenceCollectingCallback.Reference.createRefForTest(new CompilerInput());
    BasicBlock block = new BasicBlock(null, null);
    block.setIsFunction(true);
    ref.setBasicBlock(block);
    refCollection.add(ref);
    assertTrue(refCollection.isAssignedOnceInLifetime());
  }

  public void testLoopWithFunctionAndAssignment() {
    ReferenceCollection refCollection = new ReferenceCollection();
    Reference ref = ReferenceCollectingCallback.Reference.createRefForTest(new CompilerInput());
    BasicBlock block = new BasicBlock(null, null);
    block.setIsFunction(true);
    ref.setBasicBlock(block);
    refCollection.add(ref);
    Reference ref2 = ReferenceCollectingCallback.Reference.createRefForTest(new CompilerInput());
    BasicBlock block2 = new BasicBlock(null, null);
    block2.setIsLoop(true);
    ref2.setBasicBlock(block2);
    refCollection.add(ref2);
    assertFalse(refCollection.isAssignedOnceInLifetime());
  }
}
