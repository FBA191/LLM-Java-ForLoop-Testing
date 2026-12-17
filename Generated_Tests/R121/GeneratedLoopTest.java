package com.google.javascript.rhino;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

    public void testIsJSIdentifier() {
        // Normal inputs
        assertTrue(TokenStream.isJSIdentifier("identifier"));
        assertTrue(TokenStream.isJSIdentifier("Identifier123"));
        assertTrue(TokenStream.isJSIdentifier("Identifier"));

        // Boundary inputs
        assertFalse(TokenStream.isJSIdentifier(""));
        assertFalse(TokenStream.isJSIdentifier(" "));
        assertFalse(TokenStream.isJSIdentifier("123Identifier"));
        assertFalse(TokenStream.isJSIdentifier("Identifier!"));
        assertFalse(TokenStream.isJSIdentifier("Identifier-"));
        assertFalse(TokenStream.isJSIdentifier("Identifier$"));
        assertFalse(TokenStream.isJSIdentifier("Identifier@"));
        assertFalse(TokenStream.isJSIdentifier("Identifier#"));
        assertFalse(TokenStream.isJSIdentifier("Identifier%"));
        assertFalse(TokenStream.isJSIdentifier("Identifier^"));
        assertFalse(TokenStream.isJSIdentifier("Identifier&"));
        assertFalse(TokenStream.isJSIdentifier("Identifier*"));
        assertFalse(TokenStream.isJSIdentifier("Identifier("));
        assertFalse(TokenStream.isJSIdentifier("Identifier)"));
        assertFalse(TokenStream.isJSIdentifier("Identifier+"));
        assertFalse(TokenStream.isJSIdentifier("Identifier="));
        assertFalse(TokenStream.isJSIdentifier("Identifier:"));
        assertFalse(TokenStream.isJSIdentifier("Identifier;"));
        assertFalse(TokenStream.isJSIdentifier("Identifier,"));

        // Exceptional inputs
        assertFalse(TokenStream.isJSIdentifier("keyword"));
    }
}
