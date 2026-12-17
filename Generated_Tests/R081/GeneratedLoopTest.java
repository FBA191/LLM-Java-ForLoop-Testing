package org.apache.commons.compress.archivers.sevenz;

import junit.framework.TestCase;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

public class GeneratedLoopTest extends TestCase {

    public void testDecodeZeroIterations() throws IOException {
        Coder coder = new Coder();
        coder.properties = new byte[]{0, 0, 0, 0};
        InputStream in = new ByteArrayInputStream(new byte[0]);
        LZMADecoder decoder = new LZMADecoder();
        try {
            decoder.decode(in, coder, new byte[0]);
            fail("Expected IOException for dictionary size larger than 4GiB");
        } catch (IOException e) {
            assertEquals("Dictionary larger than 4GiB maximum size", e.getMessage());
        }
    }

    public void testDecodeOneIteration() throws IOException {
        Coder coder = new Coder();
        coder.properties = new byte[]{0, 1, 0, 0};
        InputStream in = new ByteArrayInputStream(new byte[0]);
        LZMADecoder decoder = new LZMADecoder();
        InputStream decodedStream = decoder.decode(in, coder, new byte[0]);
        assertNotNull(decodedStream);
    }

    public void testDecodeMultipleIterations() throws IOException {
        Coder coder = new Coder();
        coder.properties = new byte[]{0, 0, 1, 0};
        InputStream in = new ByteArrayInputStream(new byte[0]);
        LZMADecoder decoder = new LZMADecoder();
        InputStream decodedStream = decoder.decode(in, coder, new byte[0]);
        assertNotNull(decodedStream);
    }

    public void testDecodeLargeDictionary() throws IOException {
        Coder coder = new Coder();
        coder.properties = new byte[]{0, (byte) 0xFF, (byte) 0xFF, (byte) 0xFF};
        InputStream in = new ByteArrayInputStream(new byte[0]);
        LZMADecoder decoder = new LZMADecoder();
        try {
            decoder.decode(in, coder, new byte[0]);
            fail("Expected IOException for dictionary size larger than 4GiB");
        } catch (IOException e) {
            assertEquals("Dictionary larger than 4GiB maximum size", e.getMessage());
        }
    }
}
