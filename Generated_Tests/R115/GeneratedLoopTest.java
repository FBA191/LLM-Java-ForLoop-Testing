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

        // Normal case: variable is assigned once and not in a loop
        Reference ref1 = new Reference(null, null, null);
        ref1.setAssignedValue(new Node(Node.EMPTY_BLOCK));
        ref1.setBasicBlock(new BasicBlock(null, null));
        ref1.setIsLoop(false);
        refCollection.add(ref1);
        assertEquals(true, refCollection.isAssignedOnceInLifetime());

        // Normal case: variable is assigned once but in a loop
        Reference ref2 = new Reference(null, null, null);
        ref2.setAssignedValue(new Node(Node.EMPTY_BLOCK));
        ref2.setBasicBlock(new BasicBlock(null, null));
        ref2.setIsLoop(true);
        refCollection.add(ref2);
        assertEquals(false, refCollection.isAssignedOnceInLifetime());

        // Normal case: variable is not assigned at all
        Reference ref3 = new Reference(null, null, null);
        ref3.setAssignedValue(null);
        refCollection.add(ref3);
        assertEquals(false, refCollection.isAssignedOnceInLifetime());

        // Boundary case: variable is assigned multiple times
        Reference ref4 = new Reference(null, null, null);
        ref4.setAssignedValue(new Node(Node.EMPTY_BLOCK));
        ref4.setBasicBlock(new BasicBlock(null, null));
        ref4.setIsLoop(false);
        refCollection.add(ref4);
        refCollection.add(ref4.cloneWithNewScope(new Scope(null)));
        assertEquals(false, refCollection.isAssignedOnceInLifetime());
    }
}
