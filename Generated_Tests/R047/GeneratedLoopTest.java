package org.apache.commons.lang;

import junit.framework.TestCase;
import java.io.StringWriter;
import java.io.IOException;

public class GeneratedLoopTest extends TestCase {

    public void testEscapeZeroIterations() throws IOException {
        StringWriter writer = new StringWriter();
        Entities.escape(writer, "");
        assertEquals("", writer.toString());
    }

    public void testEscapeOneIteration() throws IOException {
        StringWriter writer = new StringWriter();
        Entities.escape(writer, "a");
        assertEquals("&a;", writer.toString());
    }

    public void testEscapeMultipleIterations() throws IOException {
        StringWriter writer = new StringWriter();
        Entities.escape(writer, "abc");
        assertEquals("&a;&b;&c;", writer.toString());
    }

    public void testEscapeNonAsciiCharacter() throws IOException {
        StringWriter writer = new StringWriter();
        Entities.escape(writer, "\u00A0");
        assertEquals("&#160;", writer.toString());
    }

    public void testEscapeNullString() {
        try {
            Entities.escape(new StringWriter(), null);
            fail("Expected NullPointerException");
        } catch (NullPointerException e) {
            // Expected
        }
    }

    public void testEscapeNullWriter() {
        try {
            Entities.escape(null, "a");
            fail("Expected NullPointerException");
        } catch (NullPointerException e) {
            // Expected
        }
    }
}
