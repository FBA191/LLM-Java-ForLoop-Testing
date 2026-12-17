package com.google.javascript.jscomp;

import com.google.javascript.jscomp.ReferenceCollectingCallback.ReferenceCollection;
import com.google.javascript.jscomp.ReferenceCollectingCallback.Reference;
import com.google.javascript.jscomp.ReferenceCollectingCallback.BasicBlock;
import org.junit.Test;
import static org.junit.Assert.*;

public class GeneratedLoopTest extends junit.framework.TestCase {

    @Test
    public void testIsAssignedOnceInLifetime() {
        ReferenceCollection refCollection = new ReferenceCollection();
        Reference ref = new Reference(null, null, null);
        refCollection.add(ref);

        // Test with no assignment
        assertFalse(refCollection.isAssignedOnceInLifetime());

        // Test with a global scope block
        BasicBlock block = new BasicBlock(null, null);
        block.isFunction = false;
        block.isLoop = false;
        ref.getBasicBlock().isGlobalScopeBlock = true;
        assertTrue(refCollection.isAssignedOnceInLifetime());

        // Test with a function block
        block.isFunction = true;
        assertFalse(refCollection.isAssignedOnceInLifetime());

        // Test with a loop block
        block.isFunction = false;
        block.isLoop = true;
        assertFalse(refCollection.isAssignedOnceInLifetime());

        // Test with a single iteration loop
        block.isLoop = false;
        BasicBlock parentBlock = new BasicBlock(null, null);
        parentBlock.isFunction = false;
        parentBlock.isLoop = false;
        ref.getBasicBlock().getParent = parentBlock::get;
        assertTrue(refCollection.isAssignedOnceInLifetime());
    }
}
