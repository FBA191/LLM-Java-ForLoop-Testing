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

    public void testEscape_ZeroIterations() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "");
        assertEquals("", writer.toString());
    }

    public void testEscape_OneIteration() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "a");
        assertEquals("a", writer.toString());
    }

    public void testEscape_MultipleIterations() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "abc");
        assertEquals("abc", writer.toString());
    }

    public void testEscape_WithHtmlEntities() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "&<>");
        assertEquals("&amp;&lt;&gt;", writer.toString());
    }

    public void testEscape_WithNonAsciiCharacters() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "é");
        assertEquals("&#233;", writer.toString());
    }

    public void testEscape_WithNullCharacter() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "\0");
        assertEquals("&#0;", writer.toString());
    }

    public void testEscape_WithControlCharacters() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "\t\n\r");
        assertEquals("\t\n\r", writer.toString());
    }
}
