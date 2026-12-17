package org.apache.commons.lang;

import junit.framework.TestCase;
import java.io.StringWriter;
import java.io.IOException;

public class GeneratedLoopTest extends TestCase {

    private Entities entities;

    @Override
    protected void setUp() throws Exception {
        super.setUp();
        entities = new Entities();
        entities.addEntities(Entities.HTML40_ARRAY);
    }

    public void testEscape_NormalInput() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "Hello, World!");
        assertEquals("Hello, World!", writer.toString());
    }

    public void testEscape_WithHtmlEntities() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "© 2023");
        assertEquals("&copy; 2023", writer.toString());
    }

    public void testEscape_WithNonAsciiCharacters() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "€");
        assertEquals("&#8364;", writer.toString());
    }

    public void testEscape_WithNullInput() {
        try {
            entities.escape(null, "test");
            fail("Expected IOException");
        } catch (IOException e) {
            // Expected
        }
    }

    public void testEscape_WithEmptyString() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "");
        assertEquals("", writer.toString());
    }

    public void testEscape_WithWhitespace() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "   ");
        assertEquals("   ", writer.toString());
    }

    public void testEscape_WithSpecialCharacters() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "<>&\"'");
        assertEquals("&lt;&gt;&amp;&quot;&#39;", writer.toString());
    }
}
