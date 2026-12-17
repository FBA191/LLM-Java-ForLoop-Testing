package com.google.javascript.jscomp;

import java.nio.charset.CharsetEncoder;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class GeneratedLoopTest extends junit.framework.TestCase {

    @Test
    public void testStrEscape() {
        // Normal inputs
        assertEquals("\"\\0\"", CodeGenerator.strEscape("\0", '"', "\\u0000", "\\u0022", "\\u005c", null));
        assertEquals("\"\\n\"", CodeGenerator.strEscape("\n", '"', "\\u0000", "\\u0022", "\\u005c", null));
        assertEquals("\"\\r\"", CodeGenerator.strEscape("\r", '"', "\\u0000", "\\u0022", "\\u005c", null));
        assertEquals("\"\\t\"", CodeGenerator.strEscape("\t", '"', "\\u0000", "\\u0022", "\\u005c", null));
        assertEquals("\"\\\\\"", CodeGenerator.strEscape("\\", '"', "\\u0000", "\\u0022", "\\u005c", null));
        assertEquals("\"\\\"\"", CodeGenerator.strEscape("\"", '"', "\\u0000", "\\u0022", "\\u005c", null));
        assertEquals("\"\\'\"", CodeGenerator.strGenerator.strEscape("'", '"', "\\u0000", "\\u0022", "\\u005c", null));

        // Special cases
        assertEquals("\"\\>\"", CodeGenerator.strEscape("->", '"', "\\u0000", "\\u0022", "\\u005c", null));
        assertEquals("\"\\<\\/", CodeGenerator.strEscape("</script>", '"', "\\u0000", "\\u0022", "\\u005c", null));
        assertEquals("\"\\<\\!\\--\"", CodeGenerator.strEscape("<!--", '"', "\\u0000", "\\u0022", "\\u005c", null));

        // Boundary inputs
        assertEquals("\"\"", CodeGenerator.strEscape("", '"', "\\u0000", "\\u0022", "\\u005c", null));
        assertEquals("\"\\0\\n\\r\\t\\\\\\\"\\\'\\>\\<\\!\\--\"", CodeGenerator.strEscape("\0\n\r\t\\\"\'><!", '"', "\\u0000", "\\u0022", "\\u005c", null));

        // Exceptional inputs
        assertEquals("\"\\u0000\"", CodeGenerator.strEscape("\0", '"', "\\u0000", "\\u0022", "\\u005c", null));
        assertEquals("\"\\u000a\"", CodeGenerator.strEscape("\n", '"', "\\u0000", "\\u0022", "\\u005c", null));
        assertEquals("\"\\u000d\"", CodeGenerator.strEscape("\r", '"', "\\u0000", "\\u0022", "\\u005c", null));
        assertEquals("\"\\u0009\"", CodeGenerator.strEscape("\t", '"', "\\u0000", "\\u0022", "\\u005c", null));
        assertEquals("\"\\u005c\"", CodeGenerator.strEscape("\\", '"', "\\u0000", "\\u0022", "\\u005c", null));
        assertEquals("\"\\u0022\"", CodeGenerator.strEscape("\"", '"', "\\u0000", "\\u0022", "\\u005c", null));
        assertEquals("\"\\u0027\"", CodeGenerator.strEscape("'", '"', "\\u0000", "\\u0022", "\\u005c", null));
    }
}
