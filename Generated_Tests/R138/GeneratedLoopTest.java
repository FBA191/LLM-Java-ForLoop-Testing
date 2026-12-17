package com.google.javascript.jscomp;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

    public void testStrEscape() {
        // Test with empty string
        assertEquals("\"\"", CodeGenerator.strEscape("", '"', "\\\"", "\'", "\\\\", null));

        // Test with single character
        assertEquals("\"a\"", CodeGenerator.strEscape("a", '"', "\\\"", "\'", "\\\\", null));

        // Test with simple string
        assertEquals("\"hello world\"", CodeGenerator.strEscape("hello world", '"', "\\\"", "\'", "\\\\", null));

        // Test with special characters
        assertEquals("\"\\0\\n\\r\\t\\\\\\\"\\\'\\>\\<\"", CodeGenerator.strEscape("\0\n\r\t\\\"\'><", '"', "\\\"", "\'", "\\\\", null));

        // Test with complex string
        assertEquals("\"hello\\nworld\\r\\t\\\"\\'\\>\\<\"",
                CodeGenerator.strEscape("hello\nworld\r\t\"'\n>", '"', "\\\"", "\'", "\\\\", null));

        // Test with zero iterations
        assertEquals("\"\"", CodeGenerator.strEscape("", '"', "\\\"", "\'", "\\\\", null));

        // Test with one iteration
        assertEquals("\"a\"", CodeGenerator.strEscape("a", '"', "\\\"", "\'", "\\\\", null));

        // Test with multiple iterations
        assertEquals("\"hello\\nworld\\r\\t\\\"\\'\\>\\<\"",
                CodeGenerator.strEscape("hello\nworld\r\t\"'\n>", '"', "\\\"", "\'", "\\\\", null));
    }
}
