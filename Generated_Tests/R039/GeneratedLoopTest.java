package org.apache.commons.compress.archivers.sevenz;

import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

public class GeneratedLoopTest extends junit.framework.TestCase {

    @Test
    public void testDecode_NoIterations() throws IOException {
        Coder coder = new Coder();
        coder.properties = new byte[] { 1, 2, 3, 4, 5, 6, 7, 8 };
        InputStream in = new InputStream() {
            @Override
            public int read() throws IOException {
                return -1;
            }
        };
        byte[] password = new byte[0];
        InputStream result = new LZMADecoder().decode(in, coder, password);
        assertEquals(-1, result.read());
    }

    @Test
    public void testDecode_OneIteration() throws IOException {
        Coder coder = new Coder();
        coder.properties = new byte[] { 1, 2, 3, 4, 5, 6, 7, 8 };
        InputStream in = new InputStream() {
            @Override
            public int read() throws IOException {
                return 1;
            }
        };
        byte[] password = new byte[0];
        InputStream result = new LZMADecoder().decode(in, coder, password);
        assertEquals(1, result.read());
    }

    @Test
    public void testDecode_MultipleIterations() throws IOException {
        Coder coder = new Coder();
        coder.properties = new byte[] { 1, 2, 3, 4, 5, 6, 7, 8 };
        InputStream in = new InputStream() {
            @Override
            public int read() throws IOException {
                return 10;
            }
        };
        byte[] password = new byte[0];
        InputStream result = new LZMADecoder().decode(in, coder, password);
        assertEquals(10, result.read());
    }

    @Test
    public void testDecode_DictSizeTooLarge() {
        Coder coder = new Coder();
        coder.properties = new byte[] { 1, 2, 3, 4, 5, 6, 7, 8 };
        InputStream in = new InputStream() {
            @Override
            public int read() throws IOException {
                return 1;
            }
        };
        byte[] password = new byte[0];
        IOException exception = assertThrows(IOException.class, () -> new LZMADecoder().decode(in, coder, password));
        assertEquals("Dictionary larger than 4GiB maximum size", exception.getMessage());
    }
}
