package org.apache.commons.lang;

import java.io.StringWriter;
import java.io.IOException;
import org.apache.commons.lang.Entities;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class GeneratedLoopTest extends TestCase {

    private Entities entities = Entities.XML;

    @Test
    public void testEscapeWithEmptyString() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "");
        assertEquals("", writer.toString());
    }

    @Test
    public void testEscapeWithSingleChar() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "a");
        assertEquals("a", writer.toString());
    }

    @Test
    public void testEscapeWithSingleEntity() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "&");
        assertEquals("&amp;", writer.toString());
    }

    @Test
    public void testEscapeWithMultipleChars() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "Hello, World!");
        assertEquals("Hello, World!", writer.toString());
    }

    @Test
    public void testEscapeWithUnicodeChar() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "😀");
        assertEquals("&#128512;", writer.toString());
    }

    @Test
    public void testEscapeWithMultipleEntities() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "&<>");
        assertEquals("&amp;&lt;&gt;", writer.toString());
    }

    @Test
    public void testEscapeWithZeroIterations() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "");
        assertEquals("", writer.toString());
    }

    @Test
    public void testEscapeWithSingleIteration() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "a");
        assertEquals("a", writer.toString());
    }

    @Test
    public void testEscapeWithMultipleIterations() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "Hello, World!");
        assertEquals("Hello, World!", writer.toString());
    }
}
