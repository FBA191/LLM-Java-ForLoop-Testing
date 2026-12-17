package org.apache.commons.lang;

import java.io.StringWriter;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class GeneratedLoopTest extends junit.framework.TestCase {

    @Test
    public void testEscapeNormal() throws Exception {
        Entities entities = Entities.XML;
        StringWriter writer = new StringWriter();
        entities.escape(writer, "Hello, World! & < > \" '");

        assertEquals("Hello, World! &amp; &lt; &gt; &quot; &apos;", writer.toString());
    }

    @Test
    public void testEscapeSpecialCharacters() throws Exception {
        Entities entities = Entities.XML;
        StringWriter writer = new StringWriter();
        entities.escape(writer, "&<>'\"");

        assertEquals("&amp;&lt;&gt;&apos;&quot;", writer.toString());
    }

    @Test
    public void testEscapeUnicode() throws Exception {
        Entities entities = Entities.XML;
        StringWriter writer = new StringWriter();
        entities.escape(writer, "Unicode: \u263A");

        assertEquals("Unicode: &amp;#9786;", writer.toString());
    }

    @Test
    public void testEscapeEmptyString() throws Exception {
        Entities entities = Entities.XML;
        StringWriter writer = new StringWriter();
        entities.escape(writer, "");

        assertEquals("", writer.toString());
    }

    @Test
    public void testEscapeNullString() throws Exception {
        Entities entities = Entities.XML;
        StringWriter writer = new StringWriter();
        entities.escape(writer, null);

        assertEquals("", writer.toString());
    }

    @Test
    public void testEscapeLargeString() throws Exception {
        Entities entities = Entities.XML;
        StringWriter writer = new StringWriter();
        String largeString = "a".repeat(10000);
        entities.escape(writer, largeString);

        assertEquals(largeString.replaceAll("[&<>\"']", ent -> "&" + ent + ";"), writer.toString());
    }
}
