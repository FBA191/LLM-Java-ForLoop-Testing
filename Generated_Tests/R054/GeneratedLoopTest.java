package com.google.javascript.jscomp;

import com.google.javascript.jscomp.ReferenceCollectingCallback.BasicBlock;
import com.google.javascript.jscomp.ReferenceCollectingCallback.Reference;
import com.google.javascript.jscomp.ReferenceCollectingCallback.ReferenceCollection;
import com.google.javascript.rhino.Node;
import com.google.javascript.rhino.jstype.JSType;
import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

  public void testIsAssignedOnceInLifetime_NoAssignments() {
    ReferenceCollection collection = new ReferenceCollection();
    assertFalse(collection.isAssignedOnceInLifetime());
  }

  public void testIsAssignedOnceInLifetime_SingleAssignment() {
    ReferenceCollection collection = new ReferenceCollection();
    Reference ref = new Reference(new Node(Node.VAR), null, null);
    collection.add(ref);
    assertTrue(collection.isAssignedOnceInLifetime());
  }

  public void testIsAssignedOnceInLifetime_MultipleAssignments() {
    ReferenceCollection collection = new ReferenceCollection();
    Reference ref1 = new Reference(new Node(Node.VAR), null, null);
    Reference ref2 = new Reference(new Node(Node.VAR), null, null);
    collection.add(ref1);
    collection.add(ref2);
    assertFalse(collection.isAssignedOnceInLifetime());
  }

  public void testIsAssignedOnceInLifetime_AssignmentInLoop() {
    ReferenceCollection collection = new ReferenceCollection();
    Reference ref = new Reference(new Node(Node.VAR), null, null);
    BasicBlock block = new BasicBlock(null, new Node(Node.LOOP));
    ref.setBasicBlock(block);
    collection.add(ref);
    assertFalse(collection.isAssignedOnceInLifetime());
  }

  public void testIsAssignedOnceInLifetime_AssignmentInFunction() {
    ReferenceCollection collection = new ReferenceCollection();
    Reference ref = new Reference(new Node(Node.VAR), null, null);
    BasicBlock block = new BasicBlock(null, new Node(Node.FUNCTION));
    ref.setBasicBlock(block);
    collection.add(ref);
    assertTrue(collection.isAssignedOnceInLifetime());
  }
}
