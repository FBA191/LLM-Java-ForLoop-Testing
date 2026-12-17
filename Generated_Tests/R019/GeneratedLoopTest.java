package com.google.javascript.jscomp;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

    public void testSimpleEscape() {
        String input = "Hello, World!";
        String expected = "\"Hello, World!\"";
        assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\"", "\\'", "\\\\", null));
    }

    public void testEscapeSpecialChars() {
        String input = "Hello\nWorld!";
        String expected = "\"Hello\\nWorld!\"";
        assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\"", "\\'", "\\\\", null));
    }

    public void testEscapeBackslash() {
        String input = "Hello\\World!";
        String expected = "\"Hello\\\\World!\"";
        assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\"", "\\'", "\\\\", null));
    }

    public void testEscapeQuote() {
        String input = "Hello'World!";
        String expected = "\"Hello'World!\"";
        assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\"", "\\'", "\\\\", null));
    }

    public void testEscapeDoubleQuote() {
        String input = "Hello\"World!";
        String expected = "\"Hello\\\"World!\"";
        assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\"", "\\'", "\\\\", null));
    }

    public void testEscapeNonAscii() {
        String input = "Hello\u00A0World!";
        String expected = "\"Hello\\u00A0World!\"";
        assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\"", "\\'", "\\\\", null));
    }

    public void testEscapeNonAsciiWithEncoder() {
        String input = "Hello\u00A0World!";
        String expected = "\"Hello\u00A0World!\"";
        assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\"", "\\'", "\\\\", java.nio.charset.Charset.forName("UTF-8").newEncoder()));
    }

    public void testEscapeNull() {
        String input = null;
        String expected = "\"\"";
        assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\"", "\\'", "\\\\", null));
    }

    public void testEscapeEmptyString() {
        String input = "";
        String expected = "\"\"";
        assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\"", "\\'", "\\\\", null));
    }
}
