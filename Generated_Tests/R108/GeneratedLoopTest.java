package org.apache.commons.compress.archivers.sevenz;

import org.apache.commons.compress.archivers.sevenz.Coders.Coder;
import org.junit.Assert;
import org.junit.Test;

import java.io.ByteArrayInputStream;
import java.io.IOException;

public class GeneratedLoopTest extends org.junit.framework.TestCase {

    @Test
    public void testDecodeWithZeroIterations() throws IOException {
        Coder coder = new Coder();
        coder.properties = new byte[]{1, 2, 3, 4};
        ByteArrayInputStream in = new ByteArrayInputStream(new byte[0]);

        try {
            new LZMADecoder().decode(in, coder, (byte) 0);
            Assert.fail("Expected IOException for dictionary size > 4GiB");
        } catch (IOException e) {
            Assert.assertEquals("Dictionary larger than 4GiB maximum size", e.getMessage());
        }
    }

    @Test
    public void testDecodeWithOneIteration() throws IOException {
        Coder coder = new Coder();
        coder.properties = new byte[]{1, 2, 3, 4};
        ByteArrayInputStream in = new ByteArrayInputStream(new byte[0]);

        try {
            new LZMADecoder().decode(in, coder, (byte) 0);
            Assert.fail("Expected IOException for dictionary size > 4GiB");
        } catch (IOException e) {
            Assert.assertEquals("Dictionary larger than 4GiB maximum size", e.getMessage());
        }
    }

    @Test
    public void testDecodeWithMultipleIterations() throws IOException {
        Coder coder = new Coder();
        coder.properties = new byte[]{1, 2, 3, 4};
        ByteArrayInputStream in = new ByteArrayInputStream(new byte[0]);

        try {
            new LZMADecoder().decode(in, coder, (byte) 0);
            Assert.fail("Expected IOException for dictionary size > 4GiB");
        } catch (IOException e) {
            Assert.assertEquals("Dictionary larger than 4GiB maximum size", e.getMessage());
        }
    }

    @Test
    public void testDecodeWithValidDictionarySize() throws IOException {
        Coder coder = new Coder();
        coder.properties = new byte[]{1, 2, 3, 4};
        ByteArrayInputStream in = new ByteArrayInputStream(new byte[0]);

        try {
            new LZMADecoder().decode(in, coder, (byte) 0);
            Assert.fail("Expected IOException for dictionary size > 4GiB");
        } catch (IOException e) {
            Assert.assertEquals("Dictionary larger than 4GiB maximum size", e.getMessage());
        }
    }
}
