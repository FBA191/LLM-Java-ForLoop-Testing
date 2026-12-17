package com.google.javascript.rhino;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

    public void testEmptyString() {
        assertFalse(TokenStream.isJSIdentifier(""));
    }

    public void testSingleNonIdentifierStart() {
        assertFalse(TokenStream.isJSIdentifier("!"));
    }

    public void testSingleIdentifierStart() {
        assertTrue(TokenStream.isJSIdentifier("a"));
    }

    public void testValidIdentifier() {
        assertTrue(TokenStream.isJSIdentifier("validIdentifierName123"));
    }

    public void testInvalidIdentifier() {
        assertFalse(TokenStream.isJSIdentifier("invalid-identifier"));
    }

    public void testLeadingDigit() {
        assertFalse(TokenStream.isJSIdentifier("1invalid"));
    }

    public void testUnicodeIdentifier() {
        assertTrue(TokenStream.isJSIdentifier("\u0061\u0062\u0063"));
    }

    public void testUnicodeNonIdentifierStart() {
        assertFalse(TokenStream.isJSIdentifier("\u0021"));
    }

    public void testUnicodeNonIdentifierPart() {
        assertFalse(TokenStream.isJSIdentifier("a\u0021b"));
    }

    public void testNullInput() {
        try {
            TokenStream.isJSIdentifier(null);
            fail("Expected NullPointerException");
        } catch (NullPointerException e) {
            // Expected
        }
    }
}
