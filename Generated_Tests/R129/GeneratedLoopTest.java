package com.google.javascript.jscomp;

import com.google.javascript.jscomp.ReferenceCollectingCallback.ReferenceCollection;
import com.google.javascript.jscomp.ReferenceCollectingCallback.Reference;
import com.google.javascript.jscomp.ReferenceCollectingCallback.BasicBlock;
import org.junit.Test;
import static org.junit.Assert.*;

public class GeneratedLoopTest extends TestCase {

    @Test
    public void testIsAssignedOnceInLifetime() {
        ReferenceCollection refCollection = new ReferenceCollection();

        // Test case: Variable assigned once, not in a loop
        Reference ref1 = new Reference(null, null, null);
        ref1.setAssignedValue(null);
        ref1.setBasicBlock(new BasicBlock(null, null));
        ref1.getBasicBlock().setIsLoop(false);
        refCollection.add(ref1);
        assertTrue(refCollection.isAssignedOnceInLifetime());

        // Test case: Variable assigned once, in a loop
        Reference ref2 = new Reference(null, null, null);
        ref2.setAssignedValue(null);
        ref2.getBasicBlock().setIsLoop(true);
        refCollection.add(ref2);
        assertFalse(refCollection.isAssignedOnceInLifetime());

        // Test case: Variable not assigned at all
        Reference ref3 = new Reference(null, null, null);
        ref3.setAssignedValue(null);
        ref3.getBasicBlock().setIsLoop(false);
        refCollection.add(ref3);
        assertFalse(refCollection.isAssignedOnceInLifetime());

        // Test case: Variable assigned multiple times
        Reference ref4 = new Reference(null, null, null);
        ref4.setAssignedValue(null);
        ref4.getBasicBlock().setIsLoop(false);
        refCollection.add(ref4);
        ref4 = new Reference(null, null, null);
        ref4.setAssignedValue(null);
        ref4.getBasicBlock().setIsLoop(false);
        refCollection.add(ref4);
        assertFalse(refCollection.isAssignedOnceInLifetime());
    }
}
