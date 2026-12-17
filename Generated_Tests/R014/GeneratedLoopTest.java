package com.google.javascript.jscomp;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

  public void testAssignedOnceInLifetime() {
    ReferenceCollectingCallback.ReferenceCollection collection = new ReferenceCollectingCallback.ReferenceCollection();
    Reference ref = new ReferenceCollectingCallback.Reference(
        new Node(), new NodeTraversal(), new BasicBlock());
    collection.add(ref);
    assertTrue(collection.isAssignedOnceInLifetime());
  }

  public void testAssignedTwiceInLifetime() {
    ReferenceCollectingCallback.ReferenceCollection collection = new ReferenceCollectingCallback.ReferenceCollection();
    Reference ref1 = new ReferenceCollectingCallback.Reference(
        new Node(), new NodeTraversal(), new BasicBlock());
    Reference ref2 = new ReferenceCollectingCallback.Reference(
        new Node(), new NodeTraversal(), new BasicBlock());
    collection.add(ref1);
    collection.add(ref2);
    assertFalse(collection.isAssignedOnceInLifetime());
  }

  public void testInLoop() {
    ReferenceCollectingCallback.ReferenceCollection collection = new ReferenceCollectingCallback.ReferenceCollection();
    BasicBlock block = new BasicBlock(new BasicBlock(null, new Node()));
    block.isLoop = true;
    Reference ref = new ReferenceCollectingCallback.Reference(
        new Node(), new NodeTraversal(), block);
    collection.add(ref);
    assertFalse(collection.isAssignedOnceInLifetime());
  }

  public void testInFunction() {
    ReferenceCollectingCallback.ReferenceCollection collection = new ReferenceCollectingCallback.ReferenceCollection();
    BasicBlock block = new BasicBlock(new BasicBlock(null, new Node()));
    block.isFunction = true;
    Reference ref = new ReferenceCollectingCallback.Reference(
        new Node(), new NodeTraversal(), block);
    collection.add(ref);
    assertTrue(collection.isAssignedOnceInLifetime());
  }

  public void testNullReference() {
    ReferenceCollectingCallback.ReferenceCollection collection = new ReferenceCollectingCallback.ReferenceCollection();
    assertFalse(collection.isAssignedOnceInLifetime());
  }
}
