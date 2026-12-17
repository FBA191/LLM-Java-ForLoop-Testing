package org.apache.commons.compress.archivers.sevenz;

import junit.framework.TestCase;
import java.io.IOException;

public class GeneratedLoopTest extends TestCase {

    public void testDecodeWithZeroIterations() throws IOException {
        // Arrange
        Coder coder = new Coder();
        coder.properties = new byte[]{0, 0, 0, 0};

        // Act & Assert
        try {
            new LZMADecoder().decode(null, coder, (byte) 0);
            fail("Expected IOException for dictionary size > 4GiB");
        } catch (IOException e) {
            // Expected
        }
    }

    public void testDecodeWithOneIteration() throws IOException {
        // Arrange
        Coder coder = new Coder();
        coder.properties = new byte[]{0, 1, 0, 0};

        // Act
        InputStream result = new LZMADecoder().decode(null, coder, (byte) 0);

        // Assert
        assertEquals(dictSize(1, 1), result.read());
    }

    public void testDecodeWithMultipleIterations() throws IOException {
        // Arrange
        Coder coder = new Coder();
        coder.properties = new byte[]{0, 1, 2, 3};

        // Act
        InputStream result = new LZMADecoder().decode(null, coder, (byte) 0);

        // Assert
        assertEquals(dictSize(1, 2), result.read());
        assertEquals(dictSize(2, 3), result.read());
    }

    public void testDecodeWithBoundaryValue() throws IOException {
        // Arrange
        Coder coder = new Coder();
        coder.properties = new byte[]{0, 255, 255, 255};

        // Act
        InputStream result = new LZMADecoder().decode(null, coder, (byte) 0);

        // Assert
        assertEquals(dictSize(255, 255), result.read());
    }

    public void testDecodeWithException() throws IOException {
        // Arrange
        Coder coder = new Coder();
        coder.properties = new byte[]{0, 1024 * 1024 * 1024 + 1, 0, 0}; // 4GiB + 1

        // Act & Assert
        try {
            new LZMADecoder().decode(null, coder, (byte) 0);
            fail("Expected IOException for dictionary size > 4GiB");
        } catch (IOException e) {
            // Expected
        }
    }

    private long dictSize(int i, int shift) {
        return coder.properties[i] << (8 * shift);
    }
}
