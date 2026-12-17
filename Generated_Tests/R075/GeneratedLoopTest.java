package org.apache.commons.lang;

import junit.framework.TestCase;
import java.io.StringWriter;
import java.io.IOException;

public class GeneratedLoopTest extends TestCase {

    public void testEscape_NormalInput() throws IOException {
        Entities entities = new Entities();
        entities.addEntities(Entities.HTML40_ARRAY);
        StringWriter writer = new StringWriter();
        entities.escape(writer, "Hello & World");
        assertEquals("Hello &amp; World", writer.toString());
    }

    public void testEscape_EntityInInput() throws IOException {
        Entities entities = new Entities();
        entities.addEntities(Entities.HTML40_ARRAY);
        StringWriter writer = new StringWriter();
        entities.escape(writer, "Hello &amp; World");
        assertEquals("Hello &amp; World", writer.toString());
    }

    public void testEscape_SpecialCharacterInInput() throws IOException {
        Entities entities = new Entities();
        entities.addEntities(Entities.HTML40_ARRAY);
        StringWriter writer = new StringWriter();
        entities.escape(writer, "Hello \u00A9 World");
        assertEquals("Hello &copy; World", writer.toString());
    }

    public void testEscape_HighUnicodeCharacterInInput() throws IOException {
        Entities entities = new Entities();
        entities.addEntities(Entities.HTML40_ARRAY);
        StringWriter writer = new StringWriter();
        entities.escape(writer, "Hello \u1F600 World");
        assertEquals("Hello &#128512; World", writer.toString());
    }

    public void testEscape_NullInput() {
        Entities entities = new Entities();
        entities.addEntities(Entities.HTML40_ARRAY);
        try {
            entities.escape(null, "Hello & World");
            fail("Expected IOException");
        } catch (IOException e) {
            // Expected
        }
    }

    public void testEscape_EmptyStringInput() throws IOException {
        Entities entities = new Entities();
        entities.addEntities(Entities.HTML40_ARRAY);
        StringWriter writer = new StringWriter();
        entities.escape(writer, "");
        assertEquals("", writer.toString());
    }

    public void testEscape_WhitespaceInput() throws IOException {
        Entities entities = new Entities();
        entities.addEntities(Entities.HTML40_ARRAY);
        StringWriter writer = new StringWriter();
        entities.escape(writer, "   ");
        assertEquals("   ", writer.toString());
    }
}
