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
    public void testEscapeNormalAscii() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "Hello, World!");
        assertEquals("Hello, World!", writer.toString());
    }

    @Test
    public void testEscapeNormalUnicode() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "Hello, 世界!");
        assertEquals("Hello, &amp;#26089;&amp;#19978;!", writer.toString());
    }

    @Test
    public void testEscapeNullString() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, null);
        assertEquals("", writer.toString());
    }

    @Test
    public void testEscapeEmptyString() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "");
        assertEquals("", writer.toString());
    }

    @Test
    public void testEscapeSingleEntity() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "&");
        assertEquals("&amp;", writer.toString());
    }

    @Test
    public void testEscapeMultipleEntities() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "<>&\"'");
        assertEquals("&lt;&gt;&amp;&quot;&apos;", writer.toString());
    }

    @Test
    public void testEscapeHighAscii() throws IOException {
        StringWriter writer = new StringWriter();
        entities.escape(writer, "Hello, 世界! 你好，世界！");
        assertEquals("Hello, &amp;#26089;&amp;#19978;! &amp;#26080;&amp;#26143;&amp;#26089;&amp;#19978;!", writer.toString());
    }
}
