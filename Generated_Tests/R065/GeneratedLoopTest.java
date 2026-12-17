package com.google.javascript.rhino;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

    public void testIsJSIdentifier_zeroLength() {
        assertFalse(TokenStream.isJSIdentifier(""));
    }

    public void testIsJSIdentifier_singleCharNotStart() {
        assertFalse(TokenStream.isJSIdentifier("1"));
        assertFalse(TokenStream.isJSIdentifier("!"));
    }

    public void testIsJSIdentifier_singleCharStart() {
        assertTrue(TokenStream.isJSIdentifier("a"));
        assertTrue(TokenStream.isJSIdentifier("_"));
    }

    public void testIsJSIdentifier_multipleCharsAllValid() {
        assertTrue(TokenStream.isJSIdentifier("abc123_"));
    }

    public void testIsJSIdentifier_multipleCharsFirstInvalid() {
        assertFalse(TokenStream.isJSIdentifier("1abc"));
    }

    public void testIsJSIdentifier_multipleCharsMiddleInvalid() {
        assertFalse(TokenStream.isJSIdentifier("ab1c"));
    }

    public void testIsJSIdentifier_multipleCharsLastInvalid() {
        assertFalse(TokenStream.isJSIdentifier("abc1"));
    }

    public void testIsJSIdentifier_keyword() {
        assertFalse(TokenStream.isJSIdentifier("var"));
    }
}
