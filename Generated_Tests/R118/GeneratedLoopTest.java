package com.google.javascript.jscomp;

import org.junit.Test;
import static org.junit.Assert.*;

public class ReferenceCollectingCallbackTest extends TestCase {

    @Test
    public void testIsAssignedOnceInLifetime() {
        // Create a reference that is assigned once and not in a loop
        Reference ref = new Reference(null, null, null);
        ref.setAssignedValue(null);
        ref.setBasicBlock(new BasicBlock(null, null));
        ref.getBasicBlock().setIsLoop(false);
        ref.getBasicBlock().setFunction(false);

        ReferenceCollection collection = new ReferenceCollection();
        collection.add(ref);

        assertEquals(true, collection.isAssignedOnceInLifetime());

        // Create a reference that is assigned once but in a loop
        ref = new Reference(null, null, null);
        ref.setAssignedValue(null);
        ref.getBasicBlock().setIsLoop(true);

        collection.add(ref);

        assertEquals(false, collection.isAssignedOnceInLifetime());

        // Create a reference that is not assigned
        ref = new Reference(null, null, null);
        ref.setAssignedValue(null);
        ref.getBasicBlock().setIsLoop(false);
        ref.getBasicBlock().setFunction(false);

        collection.add(ref);

        assertEquals(false, collection.isAssignedOnceInLifetime());

        // Create a reference that is assigned multiple times
        ref = new Reference(null, null, null);
        ref.setAssignedValue(null);
        ref.getBasicBlock().setIsLoop(false);
        ref.getBasicBlock().setFunction(false);

        collection.add(ref);
        collection.add(ref);

        assertEquals(false, collection.isAssignedOnceInLifetime());
    }
}
