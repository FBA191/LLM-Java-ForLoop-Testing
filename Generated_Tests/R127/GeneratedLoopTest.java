package org.apache.commons.lang;

import java.io.IOException;
import java.io.Writer;
import org.apache.commons.lang.Entities;
import org.apache.commons.lang.Entities.HTML40;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class GeneratedLoopTest extends junit.framework.TestCase {

    private Entities entities;

    @Before
    public void setUp() {
        entities = HTML40;
    }

    @Test
    public void testEscapeWithEmptyString() throws IOException {
        StringBuilder sb = new StringBuilder();
        Writer writer = new StringBuilderWriter(sb);
        entities.escape(writer, "");
        assertEquals("", sb.toString());
    }

    @Test
    public void testEscapeWithSingleChar() throws IOException {
        StringBuilder sb = new StringBuilder();
        Writer writer = new StringBuilderWriter(sb);
        entities.escape(writer, "a");
        assertEquals("a", sb.toString());
    }

    @Test
    public void testEscapeWithMultipleChars() throws IOException {
        StringBuilder sb = new StringBuilder();
        Writer writer = new StringBuilderWriter(sb);
        entities.escape(writer, "a&b");
        assertEquals("a&amp;b", sb.toString());
    }

    @Test
    public void testEscapeWithHighAsciiChar() throws IOException {
        StringBuilder sb = new StringBuilder();
        Writer writer = new StringBuilderWriter(sb);
        entities.escape(writer, "ä");
        assertEquals("ä", sb.toString());
    }

    @Test
    public void testEscapeWithHighAsciiCharInEntity() throws IOException {
        StringBuilder sb = new StringBuilder();
        Writer writer = new StringBuilderWriter(sb);
        entities.escape(writer, "ä&b");
        assertEquals("ä&amp;b", sb.toString());
    }

    @Test
    public void testEscapeWithHighAsciiCharAtEnd() throws IOException {
        StringBuilder sb = new StringBuilder();
        Writer writer = new StringBuilderWriter(sb);
        entities.escape(writer, "aä");
        assertEquals("aä", sb.toString());
    }

    @Test
    public void testEscapeWithHighAsciiCharAtStart() throws IOException {
        StringBuilder sb = new StringBuilder();
        Writer writer = new StringBuilderWriter(sb);
        entities.escape(writer, "äa");
        assertEquals("äa", sb.toString());
    }

    @Test
    public void testEscapeWithMultipleEntities() throws IOException {
        StringBuilder sb = new StringBuilder();
        Writer writer = new StringBuilderWriter(sb);
        entities.escape(writer, "a&b&c");
        assertEquals("a&amp;b&amp;c", sb.toString());
    }

    @Test
    public void testEscapeWithNoEntities() throws IOException {
        StringBuilder sb = new StringBuilder();
        Writer writer = new StringBuilderWriter(sb);
        entities.escape(writer, "abc");
        assertEquals("abc", sb.toString());
    }

    @Test
    public void testEscapeWithSingleEntity() throws IOException {
        StringBuilder sb = new StringBuilder();
        Writer writer = new StringBuilderWriter(sb);
        entities.escape(writer, "a&b");
        assertEquals("a&amp;b", sb.toString());
    }

    @Test
    public void testEscapeWithHighAsciiCharInMiddle() throws IOException {
        StringBuilder sb = new StringBuilder();
        Writer writer = new StringBuilderWriter(sb);
        entities.escape(writer, "aäb");
        assertEquals("aäb", sb.toString());
    }

    private static class StringBuilderWriter extends Writer {
        private StringBuilder sb;

        public StringBuilderWriter(StringBuilder sb) {
            this.sb = sb;
        }

        @Override
        public void write(int c) throws IOException {
            sb.append((char) c);
        }

        @Override
        public void write(char[] cbuf, int off, int len) throws IOException {
            sb.append(cbuf, off, len);
        }

        @Override
        public void write(String str, int off, int len) throws IOException {
            sb.append(str, off, len);
        }
    }
}
