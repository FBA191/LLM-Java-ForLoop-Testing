package org.apache.commons.compress.archivers.sevenz;

import org.junit.Test;
import static org.junit.Assert.*;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

public class GeneratedLoopTest extends TestCase {

    @Test
    public void testZeroIterations() throws IOException {
        Coder coder = new Coder();
        coder.properties = new byte[]{0, 0, 0, 0};
        InputStream in = new ByteArrayInputStream(new byte[]{});
        InputStream result = new LZMADecoder().decode(in, coder, new byte[]{});
        assertNull(result);
    }

    @Test
    public void testOneIteration() throws IOException {
        Coder coder = new Coder();
        coder.properties = new byte[]{0, 0, 0, 1};
        InputStream in = new ByteArrayInputStream(new byte[]{});
        InputStream result = new LZMADecoder().decode(in, coder, new byte[]{});
        assertNotNull(result);
        assertEquals(0, result.available());
    }

    @Test
    public void testMultipleIterations() throws IOException {
        Coder coder = new Coder();
        coder.properties = new byte[]{0, 0, 0, 2};
        InputStream in = new ByteArrayInputStream(new byte[]{});
        InputStream result = new LZMADecoder().decode(in, coder, new byte[]{});
        assertNotNull(result);
        assertEquals(0, result.available());
    }

    @Test
    public void testDictSizeOverflow() throws IOException {
        Coder coder = new Coder();
        coder.properties = new byte[]{0, 0, 0, 0x100000000};
        InputStream in = new ByteArrayInputStream(new byte[]{});
        try {
            new LZMADecoder().decode(in, coder, new byte[]{});
            fail("Expected IOException");
        } catch (IOException e) {
            assertEquals("Dictionary larger than 4GiB maximum size", e.getMessage());
        }
    }
}
