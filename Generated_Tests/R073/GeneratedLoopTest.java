package com.google.javascript.jscomp;

import junit.framework.TestCase;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public class GeneratedLoopTest extends TestCase {

  public void testStrEscapeWithDefaultCharset() {
    String input = "Hello\\nWorld";
    String expected = "\"Hello\\nWorld\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', null, null, null, null));
  }

  public void testStrEscapeWithCustomCharset() {
    String input = "Hello\\nWorld";
    String expected = "\"Hello\\nWorld\"";
    Charset charset = StandardCharsets.UTF_8;
    assertEquals(expected, CodeGenerator.strEscape(input, '"', null, null, null, charset));
  }

  public void testStrEscapeWithDoubleQuoteEscape() {
    String input = "Hello\"World";
    String expected = "\"Hello\\\"World\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\"", null, null, null));
  }

  public void testStrEscapeWithSingleQuoteEscape() {
    String input = "Hello'World";
    String expected = "\"Hello\\'World\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', null, "\\'", null, null));
  }

  public void testStrEscapeWithBackslashEscape() {
    String input = "Hello\\World";
    String expected = "\"Hello\\\\World\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', null, null, "\\\\", null));
  }

  public void testStrEscapeWithBreakArrow() {
    String input = "Hello-->World";
    String expected = "\"Hello--\\>World\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', null, null, null, null));
  }

  public void testStrEscapeWithBreakEndScript() {
    String input = "Hello</script>World";
    String expected = "\"Hello<\\/script>World\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', null, null, null, null));
  }

  public void testStrEscapeWithBreakStartComment() {
    String input = "Hello<!--World";
    String expected = "\"Hello<\\!--World\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', null, null, null, null));
  }

  public void testStrEscapeWithNonPrintableCharacter() {
    String input = "Hello\0World";
    String expected = "\"Hello\\0World\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', null, null, null, null));
  }

  public void testStrEscapeWithUnicodeCharacter() {
    String input = "Hello\u00A0World";
    String expected = "\"Hello\\u00A0World\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', null, null, null, null));
  }

  public void testStrEscapeWithNullInput() {
    String input = null;
    String expected = "null";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', null, null, null, null));
  }

  public void testStrEscapeWithEmptyString() {
    String input = "";
    String expected = "\"\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', null, null, null, null));
  }
}
