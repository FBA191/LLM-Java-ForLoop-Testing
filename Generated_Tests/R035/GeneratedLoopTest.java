package com.google.javascript.jscomp;

import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;

public class GeneratedLoopTest extends TestCase {

    @Test
    public void testEmptyString() {
        String input = "";
        String expected = "\"\"";
        String actual = CodeGenerator.strEscape(input, '"', "\\\"", "\\'", "\\\\", null);
        assertEquals(expected, actual);
    }

    @Test
    public void testSingleCharacter() {
        String input = "a";
        String expected = "\"a\"";
        String actual = CodeGenerator.strEscape(input, '"', "\\\"", "\\'", "\\\\", null);
        assertEquals(expected, actual);
    }

    @Test
    public void testMultipleCharacters() {
        String input = "abc";
        String expected = "\"abc\"";
        String actual = CodeGenerator.strEscape(input, '"', "\\\"", "\\'", "\\\\", null);
        assertEquals(expected, actual);
    }

    @Test
    public void testNullInput() {
        String input = null;
        try {
            CodeGenerator.strEscape(input, '"', "\\\"", "\\'", "\\\\", null);
            fail("Expected NullPointerException");
        } catch (NullPointerException e) {
            // expected
        }
    }

    @Test
    public void testZeroIterations() {
        String input = "";
        String expected = "\"\"";
        String actual = CodeGenerator.strEscape(input, '"', "\\\"", "\\'", "\\\\", null);
        assertEquals(expected, actual);
    }

    @Test
    public void testOneIteration() {
        String input = "a";
        String expected = "\"a\"";
        String actual = CodeGenerator.strEscape(input, '"', "\\\"", "\\'", "\\\\", null);
        assertEquals(expected, actual);
    }

    @Test
    public void testMultipleIterations() {
        String input = "abc";
        String expected = "\"abc\"";
        String actual = CodeGenerator.strEscape(input, '"', "\\\"", "\\'", "\\\\", null);
        assertEquals(expected, actual);
    }

    @Test
    public void testBreakInString() {
        String input = "abc>def";
        String expected = "\"abc\\>def\"";
        String actual = CodeGenerator.strEscape(input, '"', "\\\"", "\\'", "\\\\", null);
        assertEquals(expected, actual);
    }

    @Test
    public void testBreakInScript() {
        String input = "</script>";
        String expected = "\"<\\/script\"";
        String actual = CodeGenerator.strEscape(input, '"', "\\\"", "\\'", "\\\\", null);
        assertEquals(expected, actual);
    }

    @Test
    public void testBreakInComment() {
        String input = "<!-- comment -->";
        String expected = "\"<\\!-- comment -->\"";
        String actual = CodeGenerator.strEscape(input, '"', "\\\"", "\\'", "\\\\", null);
        assertEquals(expected, actual);
    }

    @Test
    public void testNonLatinCharacter() {
        String input = "\u00A0";
        String expected = "\"\\u00A0\"";
        String actual = CodeGenerator.strEscape(input, '"', "\\\"", "\\'", "\\\\", null);
        assertEquals(expected, actual);
    }

    @Test
    public void testNonLatinCharacterWithEncoder() {
        String input = "\u00A0";
        String expected = "\u00A0";
        String actual = CodeGenerator.strEscape(input, '"', "\\\"", "\\'", "\\\\", CharsetEncoder.newInstance("UTF-8"));
        assertEquals(expected, actual);
    }
}
