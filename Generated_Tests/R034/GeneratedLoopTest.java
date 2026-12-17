package org.apache.commons.lang;

import junit.framework.TestCase;
import java.io.StringWriter;
import java.io.IOException;

public class GeneratedLoopTest extends TestCase {

    public void testEscape() throws IOException {
        StringWriter writer = new StringWriter();
        Entities.escape(writer, "Hello, World!");
        String result = writer.toString();
        assertEquals("Hello,&#x2c; &#x20;World!;", result);
    }

    public void testEscapeNull() throws IOException {
        StringWriter writer = new StringWriter();
        Entities.escape(writer, null);
        String result = writer.toString();
        assertEquals("", result);
    }

    public void testEscapeEmpty() throws IOException {
        StringWriter writer = new StringWriter();
        Entities.escape(writer, "");
        String result = writer.toString();
        assertEquals("", result);
    }

    public void testEscapeSingleChar() throws IOException {
        StringWriter writer = new StringWriter();
        Entities.escape(writer, "a");
        String result = writer.toString();
        assertEquals("a", result);
    }

    public void testEscapeNonAscii() throws IOException {
        StringWriter writer = new StringWriter();
        Entities.escape(writer, "\u00A0");
        String result = writer.toString();
        assertEquals("&#160;", result);
    }

    public void testEscapeEntity() throws IOException {
        StringWriter writer = new StringWriter();
        Entities.escape(writer, "&");
        String result = writer.toString();
        assertEquals("&amp;", result);
    }

    public void testEscapeEntityName() throws IOException {
        StringWriter writer = new StringWriter();
        Entities.escape(writer, "&#");
        String result = writer.toString();
        assertEquals("&#38;", result);
    }

    public void testEscapeEntityNameNull() throws IOException {
        StringWriter writer = new StringWriter();
        Entities.escape(writer, "&#null;");
        String result = writer.toString();
        assertEquals("&#38;null;", result);
    }

    public void testEscapeEntityNameEmpty() throws IOException {
        StringWriter writer = new StringWriter();
        Entities.escape(writer, "&#");
        String result = writer.toString();
        assertEquals("&#38;", result);
    }

    public void testEscapeEntityNameSingleChar() throws IOException {
        StringWriter writer = new StringWriter();
        Entities.escape(writer, "&#a");
        String result = writer.toString();
        assertEquals("&#38;a;", result);
    }

    public void testEscapeEntityNameNonAscii() throws IOException {
        StringWriter writer = new StringWriter();
        Entities.escape(writer, "&#\u00A0");
        String result = writer.toString();
        assertEquals("&#38;#160;", result);
    }

    public void testEscapeEntityNameEntity() throws IOException {
        StringWriter writer = new StringWriter();
        Entities.escape(writer, "&#&");
        String result = writer.toString();
        assertEquals("&#38;&amp;", result);
    }

    public void testEscapeEntityNameEntityName() throws IOException {
        StringWriter writer = new StringWriter();
        Entities.escape(writer, "&#&#");
        String result = writer.toString();
        assertEquals("&#38;&#38;", result);
    }

    public void testEscapeEntityNameEntityNameNull() throws IOException {
        StringWriter writer = new StringWriter();
        Entities.escape(writer, "&#&#null;");
        String result = writer.toString();
        assertEquals("&#38;&#38;null;", result);
    }

    public void testEscapeEntityNameEntityNameEmpty() throws IOException {
        StringWriter writer = new StringWriter();
        Entities.escape(writer, "&#&#");
        String result = writer.toString();
        assertEquals("&#38;&#38;", result);
    }

    public void testEscapeEntityNameEntityNameSingleChar() throws IOException {
        StringWriter writer = new StringWriter();
        Entities.escape(writer, "&##a");
        String result = writer.toString();
        assertEquals("&#38;#38;a;", result);
    }

    public void testEscapeEntityNameEntityNameNonAscii() throws IOException {
        StringWriter writer = new StringWriter();
        Entities.escape(writer, "&##\\u00A0");
        String result = writer.toString();
        assertEquals("&#38;#38;#160;", result);
    }
}
