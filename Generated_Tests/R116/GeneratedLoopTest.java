package com.google.javascript.jscomp;

import com.google.javascript.jscomp.ReferenceCollectingCallback.ReferenceCollection;
import com.google.javascript.jscomp.ReferenceCollectingCallback.BasicBlock;
import com.google.javascript.rhino.Node;
import com.google.javascript.rhino.jstype.StaticSourceFile;
import org.junit.Test;
import static org.junit.Assert.*;

public class GeneratedLoopTest extends TestCase {

    @Test
    public void testIsAssignedOnceInLifetime() {
        ReferenceCollection refCollection = new ReferenceCollection();

        // Test case: No assignment
        refCollection.add(null);
        assertFalse(refCollection.isAssignedOnceInLifetime());

        // Test case: Assignment in global scope
        BasicBlock globalBlock = new BasicBlock(null, null);
        globalBlock.isFunction = false;
        globalBlock.isLoop = false;
        Node globalNode = new Node(Node.SYMBOL);
        globalNode.putProp(Node.IS_GLOBAL_STATE_UNMODIFIED, true);
        Reference ref = new Reference(globalNode, null, null);
        ref.getBasicBlock = () -> globalBlock;
        refCollection.add(ref);
        assertTrue(refCollection.isAssignedOnceInLifetime());

        // Test case: Assignment in function scope
        BasicBlock functionBlock = new BasicBlock(null, null);
        functionBlock.isFunction = true;
        functionBlock.isLoop = false;
        Node functionNode = new Node(Node.SYMBOL);
        functionNode.putProp(Node.IS_GLOBAL_STATE_UNMODIFIED, false);
        ref = new Reference(functionNode, null, null);
        ref.getBasicBlock = () -> functionBlock;
        refCollection.add(ref);
        assertFalse(refCollection.isAssignedOnceInLifetime());

        // Test case: Assignment in loop
        BasicBlock loopBlock = new BasicBlock(null, null);
        loopBlock.isFunction = false;
        loopBlock.isLoop = true;
        ref = new Reference(globalNode, null, null);
        ref.getBasicBlock = () -> loopBlock;
        refCollection.add(ref);
        assertFalse(refCollection.isAssignedOnceInLifetime());

        // Test case: Zero iterations (bypass loop)
        BasicBlock nonLoopBlock = new BasicBlock(null, null);
        nonLoopBlock.isFunction = false;
        nonLoopBlock.isLoop = false;
        ref = new Reference(globalNode, null, null);
        ref.getBasicBlock = () -> nonLoopBlock;
        refCollection.add(ref);
        assertTrue(refCollection.isAssignedOnceInLifetime());
    }
}
