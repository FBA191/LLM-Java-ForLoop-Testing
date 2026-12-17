package org.apache.commons.lang;

import junit.framework.TestCase;

import java.io.StringWriter;
import java.io.Writer;

public class GeneratedLoopTest extends TestCase {

    public void testEscape() throws IOException {
        StringWriter writer = new StringWriter();
        Entities.escape(writer, "Hello, World!");
        assertEquals("Hello, World!", writer.toString());
    }

    public void testEscapeNonAscii() throws IOException {
        StringWriter writer = new StringWriter();
        Entities.escape(writer, "¡Hola!");
        assertEquals("¡Hola!", writer.toString());
    }

    public void testEscapeNull() throws IOException {
        StringWriter writer = new StringWriter();
        Entities.escape(writer, null);
        assertEquals("", writer.toString());
    }

    public void testEscapeEmpty() throws IOException {
        StringWriter writer = new StringWriter();
        Entities.escape(writer, "");
        assertEquals("", writer.toString());
    }

    public void testEscapeLargeString() throws IOException {
        StringWriter writer = new StringWriter();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10000; i++) {
            sb.append("a");
        }
        Entities.escape(writer, sb.toString());
        assertEquals(sb.toString(), writer.toString());
    }

    public void testEscapeNonString() throws IOException {
        try {
            Entities.escape(new StringWriter(), 123);
            fail("Expected IOException");
        } catch (IOException e) {
            // expected
        }
    }
}
