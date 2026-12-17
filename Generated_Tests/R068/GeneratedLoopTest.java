package com.google.javascript.rhino;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

    public void testEmptyString() {
        assertFalse(TokenStream.isJSIdentifier(""));
    }

    public void testSingleCharacterIdentifier() {
        assertTrue(TokenStream.isJSIdentifier("a"));
        assertTrue(TokenStream.isJSIdentifier("_"));
        assertFalse(TokenStream.isJSIdentifier("1"));
    }

    public void testValidIdentifiers() {
        assertTrue(TokenStream.isJSIdentifier("validIdentifier"));
        assertTrue(TokenStream.isJSIdentifier("valid_Identifier123"));
    }

    public void testInvalidIdentifiers() {
        assertFalse(TokenStream.isJSIdentifier("1invalid"));
        assertFalse(TokenStream.isJSIdentifier("invalid-identifier"));
        assertFalse(TokenStream.isJSIdentifier("invalid identifier"));
    }

    public void testUnicodeIdentifiers() {
        assertTrue(TokenStream.isJSIdentifier("\u0061\u0062\u0063")); // abc
        assertTrue(TokenStream.isJSIdentifier("\u03B1\u03B2\u03B3")); // αβγ
        assertFalse(TokenStream.isJSIdentifier("\u0024\u0025\u0026")); // $%&
    }

    public void testLeadingUnderscore() {
        assertTrue(TokenStream.isJSIdentifier("_valid"));
    }

    public void testLeadingDigit() {
        assertFalse(TokenStream.isJSIdentifier("1invalid"));
    }

    public void testLeadingNonJavaIdentifierStart() {
        assertFalse(TokenStream.isJSIdentifier("!invalid"));
    }

    public void testLeadingNonJavaIdentifierPart() {
        assertFalse(TokenStream.isJSIdentifier("inva!lid"));
    }

    public void testLeadingWhitespace() {
        assertFalse(TokenStream.isJSIdentifier(" invalid"));
    }

    public void testTrailingWhitespace() {
        assertFalse(TokenStream.isJSIdentifier("invalid "));
    }

    public void testLeadingUnicodeNonIdentifierStart() {
        assertFalse(TokenStream.isJSIdentifier("\u0021invalid"));
    }

    public void testLeadingUnicodeNonIdentifierPart() {
        assertFalse(TokenStream.isJSIdentifier("inva\u0021lid"));
    }

    public void testLeadingUnicodeWhitespace() {
        assertFalse(TokenStream.isJSIdentifier("\u0020invalid"));
    }

    public void testTrailingUnicodeWhitespace() {
        assertFalse(TokenStream.isJSIdentifier("invalid\u0020"));
    }
}
