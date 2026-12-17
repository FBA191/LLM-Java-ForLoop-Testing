package org.apache.commons.lang;

import junit.framework.TestCase;
import java.io.StringWriter;
import java.io.IOException;

public class GeneratedLoopTest extends TestCase {

    private Entities entities;

    protected void setUp() throws Exception {
        super.setUp();
        entities = new Entities();
        entities.addEntities(Entities.HTML40_ARRAY);
    }

    public void testEscapeZeroIterations() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "");
        assertEquals("", writer.toString());
    }

    public void testEscapeOneIteration() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "a");
        assertEquals("a", writer.toString());
    }

    public void testEscapeMultipleIterations() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "abc");
        assertEquals("abc", writer.toString());
    }

    public void testEscapeNonAsciiCharacter() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "\u00A0");
        assertEquals("&#160;", writer.toString());
    }

    public void testEscapeHtmlEntity() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "&");
        assertEquals("&amp;", writer.toString());
    }

    public void testEscapeNullCharacter() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "\0");
        assertEquals("&#0;", writer.toString());
    }

    public void testEscapeControlCharacter() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "\t");
        assertEquals("&tab;", writer.toString());
    }

    public void testEscapeSurrogatePair() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "\uD83D\uDE00");
        assertEquals("&#128512;", writer.toString());
    }
}
