package org.apache.commons.compress.archivers.sevenz;

import junit.framework.TestCase;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

public class GeneratedLoopTest extends TestCase {

    public void testDecodeNormalInput() throws IOException {
        // Arrange
        byte[] properties = new byte[]{0x01, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00};
        Coder coder = new Coder() {{
            properties = this.properties;
        }};
        ByteArrayInputStream in = new ByteArrayInputStream(new byte[]{0x01, 0x02, 0x03, 0x04});

        // Act
        InputStream decodedStream = new LZMADecoder().decode(in, coder, (byte) 0);

        // Assert
        byte[] expectedOutput = new byte[]{0x01, 0x02, 0x03, 0x04};
        byte[] actualOutput = new byte[4];
        int read = decodedStream.read(actualOutput);
        assertEquals(4, read);
        assertArrayEquals(expectedOutput, actualOutput);
    }

    public void testDecodeLargeDictionarySize() throws IOException {
        // Arrange
        byte[] properties = new byte[]{0x01, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x01}; // dictSize = 2^32
        Coder coder = new Coder() {{
            properties = this.properties;
        }};
        ByteArrayInputStream in = new ByteArrayInputStream(new byte[]{0x01, 0x02, 0x03, 0x04});

        // Act & Assert
        try {
            new LZMADecoder().decode(in, coder, (byte) 0);
            fail("Expected IOException for dictionary larger than 4GiB maximum size");
        } catch (IOException e) {
            assertEquals("Dictionary larger than 4GiB maximum size", e.getMessage());
        }
    }
}
