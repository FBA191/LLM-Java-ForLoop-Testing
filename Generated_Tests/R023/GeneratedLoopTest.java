package org.apache.commons.lang;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

    public void testZeroIterations() throws IOException {
        // Create a writer that does nothing
        Writer writer = new Writer() {
            @Override
            public void write(int c) throws IOException {
                // Do nothing
            }
        };

        // Test with an empty string
        Entities.escape(writer, "");

        // Test with a string of length 1
        Entities.escape(writer, "a");

        // Test with a string of length 2
        Entities.escape(writer, "ab");
    }

    public void testOneIteration() throws IOException {
        // Create a writer that writes to a StringBuilder
        StringBuilder sb = new StringBuilder();
        Writer writer = new Writer() {
            @Override
            public void write(int c) throws IOException {
                sb.append((char) c);
            }
        };

        // Test with a string of length 1
        Entities.escape(writer, "a");

        // Check that the correct character was written
        assertEquals("a", sb.toString());
    }

    public void testMultipleIterations() throws IOException {
        // Create a writer that writes to a StringBuilder
        StringBuilder sb = new StringBuilder();
        Writer writer = new Writer() {
            @Override
            public void write(int c) throws IOException {
                sb.append((char) c);
            }
        };

        // Test with a string of length 5
        Entities.escape(writer, "abcde");

        // Check that the correct characters were written
        assertEquals("abcde", sb.toString());
    }

    public void testNonAsciiCharacter() throws IOException {
        // Create a writer that writes to a StringBuilder
        StringBuilder sb = new StringBuilder();
        Writer writer = new Writer() {
            @Override
            public void write(int c) throws IOException {
                sb.append((char) c);
            }
        };

        // Test with a non-ASCII character
        Entities.escape(writer, "\u00A0");

        // Check that the correct character was written
        assertEquals("\u00A0", sb.toString());
    }

    public void testNullString() {
        // Test with a null string
        try {
            Entities.escape(new Writer() {
                @Override
                public void write(int c) throws IOException {
                    // Do nothing
                }
            }, null);
            fail("Expected NullPointerException");
        } catch (NullPointerException e) {
            // Expected
        }
    }
}

class Writer implements java.io.Writer {
    @Override
    public void write(int c) throws java.io.IOException {
        // Do nothing
    }
}
