package org.apache.commons.compress.archivers.sevenz;

import junit.framework.TestCase;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class GeneratedLoopTest extends TestCase {

    public void testDecodeZeroIterations() throws IOException {
        Coder coder = new Coder();
        coder.properties = new byte[]{0, 0, 0, 0};
        InputStream in = new ByteArrayInputStream(new byte[0]);
        LZMADecoder decoder = new LZMADecoder();
        InputStream decoded = decoder.decode(in, coder, new byte[0]);
        assertTrue(decoded.available() == 0);
    }

    public void testDecodeOneIteration() throws IOException {
        Coder coder = new Coder();
        coder.properties = new byte[]{0, 1, 0, 0};
        InputStream in = new ByteArrayInputStream(new byte[0]);
        LZMADecoder decoder = new LZMADecoder();
        InputStream decoded = decoder.decode(in, coder, new byte[0]);
        assertTrue(decoded.available() == 0);
    }

    public void testDecodeMultipleIterations() throws IOException {
        Coder coder = new Coder();
        coder.properties = new byte[]{0, 0, 1, 0};
        InputStream in = new ByteArrayInputStream(new byte[0]);
        LZMADecoder decoder = new LZMADecoder();
        InputStream decoded = decoder.decode(in, coder, new byte[0]);
        assertTrue(decoded.available() == 0);
    }

    public void testDecodeDictionarySizeTooLarge() throws IOException {
        Coder coder = new Coder();
        coder.properties = new byte[]{0, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF};
        InputStream in = new ByteArrayInputStream(new byte[0]);
        LZMADecoder decoder = new LZMADecoder();
        try {
            decoder.decode(in, coder, new byte[0]);
            fail("Expected IOException");
        } catch (IOException e) {
            assertEquals("Dictionary larger than 4GiB maximum size", e.getMessage());
        }
    }
}
