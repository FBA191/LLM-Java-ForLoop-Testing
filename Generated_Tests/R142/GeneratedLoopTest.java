package com.google.javascript.jscomp;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class GeneratedLoopTest extends junit.framework.TestCase {

    @Test
    public void testStrEscapeWithEmptyString() {
        String result = CodeGenerator.strEscape("", '"', "\\\"", "\'", "\\\\", null);
        assertEquals("\"\"", result);
    }

    @Test
    public void testStrEscapeWithSingleCharacter() {
        String result = CodeGenerator.strEscape("a", '"', "\\\"", "\'", "\\\\", null);
        assertEquals("\"a\"", result);
    }

    @Test
    public void testStrEscapeWithNewline() {
        String result = CodeGenerator.strEscape("\n", '"', "\\\"", "\'", "\\\\", null);
        assertEquals("\\n\"", result);
    }

    @Test
    public void testStrEscapeWithTab() {
        String result = CodeGenerator.strEscape("\t", '"', "\\\"", "\'", "\\\\", null);
        assertEquals("\\t\"", result);
    }

    @Test
    public void testStrEscapeWithBackslash() {
        String result = CodeGenerator.strEscape("\\", '"', "\\\"", "\'", "\\\\", null);
        assertEquals("\\\\\"", result);
    }

    @Test
    public void testStrEscapeWithDoubleQuote() {
        String result = CodeGenerator.strEscape("\"", '"', "\\\"", "\'", "\\\\", null);
        assertEquals("\\\"\"", result);
    }

    @Test
    public void testStrEscapeWithSingleQuote() {
        String result = CodeGenerator.strEscape("'", '"', "\\\"", "\'", "\\\\", null);
        assertEquals("\\'\"", result);
    }

    @Test
    public void testStrEscapeWithAngleBrackets() {
        String result = CodeGenerator.strEscape("<script>", '"', "\\\"", "\'", "\\\\", null);
        assertEquals("\"<\\script>\"", result);
    }

    @Test
    public void testStrEscapeWithComment() {
        String result = CodeGenerator.strEscape("<!--", '"', "\\\"", "\'", "\\\\", null);
        assertEquals("\"<\\!--\"", result);
    }

    @Test
    public void testStrEscapeWithUnicodeCharacter() {
        String result = CodeGenerator.strEscape("😀", '"', "\\\"", "\'", "\\\\", null);
        assertEquals("\"\\u{1f600}\"", result);
    }

    @Test
    public void testStrEscapeWithMultipleIterations() {
        String result = CodeGenerator.strEscape("Hello\nWorld", '"', "\\\"", "\'", "\\\\", null);
        assertEquals("\"Hello\\nWorld\"", result);
    }

    @Test
    public void testStrEscapeWithNoEscaping() {
        String result = CodeGenerator.strEscape("HelloWorld", '"', "\\\"", "\'", "\\\\", null);
        assertEquals("\"HelloWorld\"", result);
    }

    @Test
    public void testStrEscapeWithEarlyExit() {
        String result = CodeGenerator.strEscape("Hello<script>", '"', "\\\"", "\'", "\\\\", null);
        assertEquals("\"Hello<\\script>\"", result);
    }

    @Test
    public void testStrEscapeWithBoundaryValues() {
        String result = CodeGenerator.strEscape("\u0000", '"', "\\\"", "\'", "\\\\", null);
        assertEquals("\\0\"", result);
    }
}
