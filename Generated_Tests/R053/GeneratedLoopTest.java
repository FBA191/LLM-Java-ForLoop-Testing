package com.google.javascript.jscomp;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

  public void testIsAssignedOnceInLifetime_NoAssignments() {
    ReferenceCollection rc = new ReferenceCollection();
    assertFalse(rc.isAssignedOnceInLifetime());
  }

  public void testIsAssignedOnceInLifetime_OneAssignment() {
    ReferenceCollection rc = new ReferenceCollection();
    Reference ref = new Reference(null, null, null);
    rc.add(ref);
    assertTrue(rc.isAssignedOnceInLifetime());
  }

  public void testIsAssignedOnceInLifetime_MultipleAssignments() {
    ReferenceCollection rc = new ReferenceCollection();
    Reference ref1 = new Reference(null, null, null);
    Reference ref2 = new Reference(null, null, null);
    rc.add(ref1);
    rc.add(ref2);
    assertFalse(rc.isAssignedOnceInLifetime());
  }

  public void testIsAssignedOnceInLifetime_AssignmentInLoop() {
    ReferenceCollection rc = new ReferenceCollection();
    Reference ref = new Reference(null, null, null);
    ref.getBasicBlock().setIsLoop(true);
    rc.add(ref);
    assertFalse(rc.isAssignedOnceInLifetime());
  }

  public void testIsAssignedOnceInLifetime_AssignmentInFunction() {
    ReferenceCollection rc = new ReferenceCollection();
    Reference ref = new Reference(null, null, null);
    ref.getBasicBlock().setIsFunction(true);
    rc.add(ref);
    assertTrue(rc.isAssignedOnceInLifetime());
  }

  public void testIsAssignedOnceInLifetime_NoBasicBlock() {
    ReferenceCollection rc = new ReferenceCollection();
    Reference ref = new Reference(null, null, null);
    ref.setBasicBlock(null);
    rc.add(ref);
    assertFalse(rc.isAssignedOnceInLifetime());
  }
}
