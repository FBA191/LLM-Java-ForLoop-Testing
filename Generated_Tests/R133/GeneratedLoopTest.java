package org.apache.commons.lang;

import java.io.StringWriter;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class GeneratedLoopTest extends junit.framework.TestCase {

    private Entities entities;

    @Before
    public void setUp() {
        entities = Entities.XML;
    }

    @Test
    public void testEscapeNormalString() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "Hello, World!");
        assertEquals("Hello, World!", writer.toString());
    }

    @Test
    public void testEscapeSpecialCharacters() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "<>&\"'");
        assertEquals("&lt;&gt;&amp;&quot;&apos;", writer.toString());
    }

    @Test
    public void testEscapeUnicodeCharacter() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "😀");
        assertEquals("&#128512;", writer.toString());
    }

    @Test
    public void testEscapeEmptyString() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "");
        assertEquals("", writer.toString());
    }

    @Test
    public void testEscapeNullString() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, null);
        assertEquals("", writer.toString());
    }

    @Test
    public void testEscapeLargeString() throws IOException {
        StringWriter writer = new StringWriter();
        String largeString = "a".repeat(10000);
        entities.escape(writer, largeString);
        assertEquals(largeString, writer.toString());
    }

    @Test
    public void testEscapeMixedCharacters() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "Hello, <World>&\"'");
        assertEquals("Hello, &lt;World&gt;&amp;&quot;&apos;", writer.toString());
    }
}
