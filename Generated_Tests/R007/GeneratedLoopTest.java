package com.google.javascript.jscomp;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

  public void testAssignedOnceInLifetime() {
    ReferenceCollectingCallback.ReferenceCollection collection = new ReferenceCollectingCallback.ReferenceCollection();
    Reference ref = new ReferenceCollectingCallback.Reference(null, null, new BasicBlock(null));
    collection.add(ref);
    assertTrue(collection.isAssignedOnceInLifetime());
  }

  public void testAssignedTwiceInLifetime() {
    ReferenceCollectingCallback.ReferenceCollection collection = new ReferenceCollectingCallback.ReferenceCollection();
    Reference ref1 = new ReferenceCollectingCallback.Reference(null, null, new BasicBlock(null));
    Reference ref2 = new ReferenceCollectingCallback.Reference(null, null, new BasicBlock(null));
    collection.add(ref1);
    collection.add(ref2);
    assertFalse(collection.isAssignedOnceInLifetime());
  }

  public void testAssignedInLoop() {
    ReferenceCollectingCallback.ReferenceCollection collection = new ReferenceCollectingCallback.ReferenceCollection();
    BasicBlock block = new BasicBlock(null);
    block.isLoop = true;
    Reference ref = new ReferenceCollectingCallback.Reference(null, null, block);
    collection.add(ref);
    assertFalse(collection.isAssignedOnceInLifetime());
  }

  public void testAssignedInFunction() {
    ReferenceCollectingCallback.ReferenceCollection collection = new ReferenceCollectingCallback.ReferenceCollection();
    BasicBlock block = new BasicBlock(null);
    block.isFunction = true;
    Reference ref = new ReferenceCollectingCallback.Reference(null, null, block);
    collection.add(ref);
    assertTrue(collection.isAssignedOnceInLifetime());
  }

  public void testNullReference() {
    ReferenceCollectingCallback.ReferenceCollection collection = new ReferenceCollectingCallback.ReferenceCollection();
    assertFalse(collection.isAssignedOnceInLifetime());
  }
}
