package com.google.javascript.rhino;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

    public void testIsJSIdentifier() {
        // Normal inputs
        assertTrue(TokenStream.isJSIdentifier("identifier"));
        assertTrue(TokenStream.isJSIdentifier("Identifier123"));
        assertTrue(TokenStream.isJSIdentifier("_identifier"));
        assertFalse(TokenStream.isJSIdentifier("123Identifier"));
        assertFalse(TokenStream.isJSIdentifier("identifier-"));
        assertFalse(TokenStream.isJSIdentifier("identifier!"));
        assertFalse(TokenStream.isJSIdentifier(""));

        // Boundary inputs
        assertFalse(TokenStream.isJSIdentifier("a"));
        assertTrue(TokenStream.isJSIdentifier("a_"));
        assertFalse(TokenStream.isJSIdentifier("a!"));
        assertFalse(TokenStream.isJSIdentifier("a-"));
        assertFalse(TokenStream.isJSIdentifier("a1"));
        assertFalse(TokenStream.isJSIdentifier("a1_"));
        assertFalse(TokenStream.isJSIdentifier("a1!"));
        assertFalse(TokenStream.isJSIdentifier("a1-"));
    }
}
