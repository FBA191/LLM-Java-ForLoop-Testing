package org.apache.commons.lang;

import junit.framework.TestCase;
import java.io.StringWriter;
import java.io.IOException;

public class GeneratedLoopTest extends TestCase {

    public void testEscapeZeroIterations() throws IOException {
        Entities entities = new Entities();
        StringWriter writer = new StringWriter();
        entities.escape(writer, "");
        assertEquals("", writer.toString());
    }

    public void testEscapeOneIteration() throws IOException {
        Entities entities = new Entities();
        StringWriter writer = new StringWriter();
        entities.escape(writer, "a");
        assertEquals("a", writer.toString());
    }

    public void testEscapeMultipleIterations() throws IOException {
        Entities entities = new Entities();
        StringWriter writer = new StringWriter();
        entities.escape(writer, "abc");
        assertEquals("abc", writer.toString());
    }

    public void testEscapeWithNonAsciiCharacter() throws IOException {
        Entities entities = new Entities();
        StringWriter writer = new StringWriter();
        entities.escape(writer, "\u00E9");
        assertEquals("&#233;", writer.toString());
    }

    public void testEscapeWithEntity() throws IOException {
        Entities entities = new Entities();
        StringWriter writer = new StringWriter();
        entities.escape(writer, "&");
        assertEquals("&amp;", writer.toString());
    }

    public void testEscapeWithNullCharacter() throws IOException {
        Entities entities = new Entities();
        StringWriter writer = new StringWriter();
        entities.escape(writer, "\0");
        assertEquals("&#0;", writer.toString());
    }

    public void testEscapeWithControlCharacter() throws IOException {
        Entities entities = new Entities();
        StringWriter writer = new StringWriter();
        entities.escape(writer, "\t");
        assertEquals("&tab;", writer.toString());
    }

    public void testEscapeWithWhitespace() throws IOException {
        Entities entities = new Entities();
        StringWriter writer = new StringWriter();
        entities.escape(writer, " ");
        assertEquals(" ", writer.toString());
    }

    public void testEscapeWithNewline() throws IOException {
        Entities entities = new Entities();
        StringWriter writer = new StringWriter();
        entities.escape(writer, "\n");
        assertEquals("&lt;br&gt;", writer.toString());
    }

    public void testEscapeWithCarriageReturn() throws IOException {
        Entities entities = new Entities();
        StringWriter writer = new StringWriter();
        entities.escape(writer, "\r");
        assertEquals("&lt;br&gt;", writer.toString());
    }

    public void testEscapeWithFormFeed() throws IOException {
        Entities entities = new Entities();
        StringWriter writer = new StringWriter();
        entities.escape(writer, "\f");
        assertEquals("&lt;pre&gt;", writer.toString());
    }
}
