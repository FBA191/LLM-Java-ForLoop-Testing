package com.google.javascript.jscomp;

import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

public class GeneratedLoopTest extends TestCase {

    @Test
    public void testSimpleEscape() {
        String input = "Hello, World!";
        String expected = "\"Hello, World!\"";
        assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\"", "'", "\\\\", null));
    }

    @Test
    public void testEscapeSpecialChars() {
        String input = "Hello\nWorld!";
        String expected = "\"Hello\\nWorld!\"";
        assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\"", "'", "\\\\", null));
    }

    @Test
    public void testEscapeBackslash() {
        String input = "Hello\\World!";
        String expected = "\"Hello\\\\World!\"";
        assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\"", "'", "\\\\", null));
    }

    @Test
    public void testEscapeDoubleQuote() {
        String input = "Hello\"World!";
        String expected = "\"Hello\\\"World!\"";
        assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\"", "'", "\\\\", null));
    }

    @Test
    public void testEscapeSingleQuote() {
        String input = "Hello'World!";
        String expected = "\"Hello\\'World!\"";
        assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\"", "'", "\\\\", null));
    }

    @Test
    public void testEscapeGreaterThan() {
        String input = "Hello>World!";
        String expected = "\"Hello\\>World!\"";
        assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\"", "'", "\\\\", null));
    }

    @Test
    public void testEscapeLessThan() {
        String input = "Hello<World!";
        String expected = "\"Hello\\<World!\"";
        assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\"", "'", "\\\\", null));
    }

    @Test
    public void testEscapeUnicode() {
        String input = "Hello\u0000World!";
        String expected = "\"Hello\\u0000World!\"";
        assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\"", "'", "\\\\", null));
    }

    @Test
    public void testEscapeNonLatin() {
        String input = "Hello\u0100World!";
        String expected = "\"Hello\\u0100World!\"";
        assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\"", "'", "\\\\", null));
    }

    @Test
    public void testEscapeNonAscii() {
        String input = "Hello\u0100\u0101World!";
        String expected = "\"Hello\\u0100\\u0101World!\"";
        assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\"", "'", "\\\\", null));
    }

    @Test
    public void testNullInput() {
        assertThrows(NullPointerException.class, () -> CodeGenerator.strEscape(null, '"', "\\\"", "'", "\\\\", null));
    }

    @Test
    public void testNullQuote() {
        assertThrows(NullPointerException.class, () -> CodeGenerator.strEscape("Hello, World!", null, "\\\"", "'", "\\\\", null));
    }

    @Test
    public void testNullDoubleQuoteEscape() {
        assertThrows(NullPointerException.class, () -> CodeGenerator.strEscape("Hello, World!", '"', null, "'", "\\\\", null));
    }

    @Test
    public void testNullSingleQuoteEscape() {
        assertThrows(NullPointerException.class, () -> CodeGenerator.strEscape("Hello, World!", '"', "\\\"", null, "\\\\", null));
    }

    @Test
    public void testNullBackslashEscape() {
        assertThrows(NullPointerException.class, () -> CodeGenerator.strEscape("Hello, World!", '"', "\\\"", "'", null, null));
    }

    @Test
    public void testNullCharsetEncoder() {
        assertThrows(NullPointerException.class, () -> CodeGenerator.strEscape("Hello, World!", '"', "\\\"", "'", "\\\\", null));
    }
}
