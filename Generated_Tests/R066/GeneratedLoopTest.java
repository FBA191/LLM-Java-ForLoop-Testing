package com.google.javascript.rhino;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

    public void testIsJSIdentifier_emptyString() {
        assertFalse(TokenStream.isJSIdentifier(""));
    }

    public void testIsJSIdentifier_singleValidChar() {
        assertTrue(TokenStream.isJSIdentifier("a"));
        assertTrue(TokenStream.isJSIdentifier("_"));
    }

    public void testIsJSIdentifier_singleInvalidChar() {
        assertFalse(TokenStream.isJSIdentifier("1"));
        assertFalse(TokenStream.isJSIdentifier("!"));
    }

    public void testIsJSIdentifier_validIdentifier() {
        assertTrue(TokenStream.isJSIdentifier("validIdentifier"));
        assertTrue(TokenStream.isJSIdentifier("valid_Identifier123"));
    }

    public void testIsJSIdentifier_invalidIdentifier() {
        assertFalse(TokenStream.isJSIdentifier("1invalidIdentifier"));
        assertFalse(TokenStream.isJSIdentifier("invalid-identifier"));
    }

    public void testIsJSIdentifier_keyword() {
        assertFalse(TokenStream.isJSIdentifier("if"));
        assertFalse(TokenStream.isJSIdentifier("for"));
    }

    public void testIsJSIdentifier_longIdentifier() {
        assertTrue(TokenStream.isJSIdentifier("a".repeat(1000)));
    }

    public void testIsJSIdentifier_leadingUnderscore() {
        assertTrue(TokenStream.isJSIdentifier("_validIdentifier"));
    }

    public void testIsJSIdentifier_trailingUnderscore() {
        assertTrue(TokenStream.isJSIdentifier("validIdentifier_"));
    }

    public void testIsJSIdentifier_leadingDigit() {
        assertFalse(TokenStream.isJSIdentifier("1validIdentifier"));
    }

    public void testIsJSIdentifier_specialCharacters() {
        assertFalse(TokenStream.isJSIdentifier("valid@Identifier"));
        assertFalse(TokenStream.isJSIdentifier("valid#Identifier"));
    }
}
