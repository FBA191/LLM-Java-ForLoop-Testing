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
        String expected = "\"\"";
        String actual = CodeGenerator.strEscape(input, '"', "\\\"", "\\'", "\\\\", null);
        assertEquals(expected, actual);
    }

    @Test
    public void testZeroLengthString() {
        String input = "";
        String expected = "\"\"";
        String actual = CodeGenerator.strEscape(input, '"', "\\\"", "\\'", "\\\\", null);
        assertEquals(expected, actual);
    }

    @Test
    public void testSingleQuoteEscape() {
        String input = "a";
        String expected = "'a'";
        String actual = CodeGenerator.strEscape(input, '\'', "\\'", "\\\"", "\\\\", null);
        assertEquals(expected, actual);
    }

    @Test
    public void testDoubleQuoteEscape() {
        String input = "a";
        String expected = "\"a\"";
        String actual = CodeGenerator.strEscape(input, '"', "\\\"", "\\'", "\\\\", null);
        assertEquals(expected, actual);
    }

    @Test
    public void testBackslashEscape() {
        String input = "a";
        String expected = "\\a";
        String actual = CodeGenerator.strEscape(input, '"', "\\\"", "\\'", "\\\\", null);
        assertEquals(expected, actual);
    }

    @Test
    public void testNullCharsetEncoder() {
        String input = "a";
        String expected = "\"a\"";
        String actual = CodeGenerator.strEscape(input, '"', "\\\"", "\\'", "\\\\", null);
        assertEquals(expected, actual);
    }

    @Test
    public void testNonLatinCharacter() {
        String input = "\u0100";
        String expected = "\"\\u0100\"";
        String actual = CodeGenerator.strEscape(input, '"', "\\\"", "\\'", "\\\\", null);
        assertEquals(expected, actual);
    }

    @Test
    public void testNonLatinCharacterWithCharsetEncoder() {
        String input = "\u0100";
        String expected = "\"\\u0100\"";
        String actual = CodeGenerator.strEscape(input, '"', "\\\"", "\\'", "\\\\", CharsetEncoder.newInstance("UTF-8"));
        assertEquals(expected, actual);
    }
}
