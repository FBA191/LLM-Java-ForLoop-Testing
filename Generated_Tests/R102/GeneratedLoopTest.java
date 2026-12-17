package com.google.javascript.rhino;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

    public void testIsJSIdentifier() {
        // Test empty string
        assertFalse(TokenStream.isJSIdentifier(""));

        // Test string with invalid start character
        assertFalse(TokenStream.isJSIdentifier("123"));

        // Test string with valid start character but invalid continuation
        assertFalse(TokenStream.isJSIdentifier("a!"));

        // Test string with valid start character and valid continuation
        assertTrue(TokenStream.isJSIdentifier("a123"));

        // Test string with valid start character and valid continuation, multiple characters
        assertTrue(TokenStream.isJSIdentifier("a123b"));

        // Test string with valid start character and valid continuation, boundary case
        assertTrue(TokenStream.isJSIdentifier("a123b456"));

        // Test string with valid start character and valid continuation, zero iterations
        // This test is not directly applicable as the loop always starts from 1
        // However, we can test the first character separately
        assertTrue(TokenStream.isJSIdentifier("a123"));

        // Test string with valid start character and valid continuation, one iteration
        assertTrue(TokenStream.isJSIdentifier("a123"));

        // Test string with valid start character and valid continuation, multiple iterations
        assertTrue(TokenStream.isJSIdentifier("a123b456"));
    }
}
