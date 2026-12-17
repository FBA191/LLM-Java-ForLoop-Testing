package org.apache.commons.lang;

import junit.framework.TestCase;
import java.io.StringWriter;
import java.io.IOException;

public class GeneratedLoopTest extends TestCase {

    private Entities entities;

    protected void setUp() throws Exception {
        super.setUp();
        entities = Entities.HTML40;
    }

    public void testEscape_NormalInput() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "Hello, World!");
        assertEquals("Hello, World!", writer.toString());
    }

    public void testEscape_EntityInput() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "©");
        assertEquals("&copy;", writer.toString());
    }

    public void testEscape_HexInput() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "€");
        assertEquals("&#8364;", writer.toString());
    }

    public void testEscape_NullInput() {
        try {
            entities.escape(null, "test");
            fail("Expected IOException");
        } catch (IOException e) {
            // Expected
        }
    }

    public void testEscape_EmptyInput() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "");
        assertEquals("", writer.toString());
    }

    public void testEscape_SpecialChars() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "<>&\"'");
        assertEquals("&lt;&gt;&amp;&quot;&#39;", writer.toString());
    }
}
