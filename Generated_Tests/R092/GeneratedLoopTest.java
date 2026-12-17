```java
package com.google.javascript.jscomp;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

  public void testStrEscapeWithDefaultCharset() {
    String input = "Hello\nWorld\\\"\'<>";
    String expected = "\"Hello\\nWorld\\\"\\'\\<\\>";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "", "", null));
  }

  public void testStrEscapeWithCustomCharset() {
    String input = "Hello\nWorld\\\"\'<>";
    String expected = "\"Hello\\nWorld\\\"\\'\\<\\>";
    CharsetEncoder encoder = StandardCharsets.UTF_8.newEncoder();
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "", "", encoder));
  }

  public void testStrEscapeWithBackslashEscape() {
    String input = "Hello\\World";
    String expected = "\"Hello\\\\World\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "", "\\\\", null));
  }

  public void testStrEscapeWithDoublequoteEscape() {
    String input = "Hello\\World";
    String expected = "\"Hello\\World\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\"", "", "", null));
  }

  public void testStrEscapeWithSinglequoteEscape() {
    String input = "Hello\\World";
    String expected = "\"Hello\\World\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "\\'", "", null));
  }

  public void testStrEscapeWithBreaks() {
    String input = "Hello-->World";
    String expected = "\"Hello\\>World\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "", "", null));
  }

  public void testStrEscapeWithScriptTag() {
    String input = "Hello</script>";
    String expected = "\"Hello\\<\\/script\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "", "", null));
  }

  public void testStrEscapeWithCommentTag() {
    String input = "Hello<!--";
    String expected = "\"Hello\\<\\!--\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "", "", null));
  }

  public void testStrEscapeWithNonAsciiChar() {
    String input = "Hello\u00A0World";
    String expected = "\"Hello\\u00A0World\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "", "", null));
  }

  public void testStrEscapeWithNullChar() {
    String input = "Hello\0World";
    String expected = "\"Hello\\0World\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "", "", null));
  }

  public void testStrEscapeWithCarriageReturn() {
    String input = "Hello\rWorld";
    String expected = "\"Hello\\rWorld\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "", "", null));
  }

  public void testStrEscapeWithTab() {
    String input = "Hello\tWorld";
    String expected = "\"Hello\\tWorld\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "", "", null));
  }

  public void testStrEscapeWithEmptyString() {
    String input = "";
    String expected = "\"\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "", "", null));
  }

  public void testStrEscapeWithSingleQuote() {
    String input = "Hello'World";
    String expected = "\"Hello\\'World\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "\\'", "", null));
  }

  public void testStrEscapeWithDoubleQuote() {
    String input = "Hello\"World";
    String expected = "\"Hello\\\"World\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\"", "", "", null));
  }

  public void testStrEscapeWithBackslash() {
    String input = "Hello\\World";
    String expected = "\"Hello\\\\World\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "", "\\\\", null));
  }

  public void testStrEscapeWithNewLine() {
    String input = "Hello\nWorld";
    String expected = "\"Hello\\nWorld\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "", "", null));
  }

  public void testStrEscapeWithCarriageReturnNewLine() {
    String input = "Hello\r\nWorld";
    String expected = "\"Hello\\r\\nWorld\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "", "", null));
  }

  public void testStrEscapeWithTabNewLine() {
    String input = "Hello\t\nWorld";
    String expected = "\"Hello\\t\\nWorld\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "", "", null));
  }

  public void testStrEscapeWithCarriageReturnTabNewLine() {
    String input = "Hello\r\t\nWorld";
    String expected = "\"Hello\\r\\t\\nWorld\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "", "", null));
  }

  public void testStrEscapeWithCarriageReturnTabNewLineBackslash() {
    String input = "Hello\r\t\n\\World";
    String expected = "\"Hello\\r\\t\\n\\\\World\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "", "\\\\", null));
  }

  public void testStrEscapeWithCarriageReturnTabNewLineDoubleQuote() {
    String input = "Hello\r\t\n\"World";
    String expected = "\"Hello\\r\\t\\n\\\"World\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\"", "", "", null));
  }

  public void testStrEscapeWithCarriageReturnTabNewLineSingleQuote() {
    String input = "Hello\r\t\n'World";
    String expected = "\"Hello\\r\\t\\n\\'World\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "\\'", "", null));
  }

  public void testStrEscapeWithCarriageReturnTabNewLineBreak() {
    String input = "Hello\r\t\n-->";
    String expected = "\"Hello\\r\\t\\n\\>\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "", "", null));
  }

  public void testStrEscapeWithCarriageReturnTabNewLineScriptTag() {
    String input = "Hello\r\t\n</script>";
    String expected = "\"Hello\\r\\t\\n\\<\\/script\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "", "", null));
  }

  public void testStrEscapeWithCarriageReturnTabNewLineCommentTag() {
    String input = "Hello\r\t\n<!--";
    String expected = "\"Hello\\r\\t\\n\\<\\!--\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "", "", null));
  }

  public void testStrEscapeWithCarriageReturnTabNewLineNonAsciiChar() {
    String input = "Hello\r\t\n\u00A0World";
    String expected = "\"Hello\\r\\t\\n\\u00A0World\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "", "", null));
  }

  public void testStrEscapeWithCarriageReturnTabNewLineNullChar() {
    String input = "Hello\r\t\n\0World";
    String expected = "\"Hello\\r\\t\\n\\0World\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "", "", null));
  }

  public void testStrEscapeWithCarriageReturnTabNewLineCarriageReturn() {
    String input = "Hello\r\t\n\rWorld";
    String expected = "\"Hello\\r\\t\\n\\rWorld\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "", "", null));
  }

  public void testStrEscapeWithCarriageReturnTabNewLineTab() {
    String input = "Hello\r\t\n\tWorld";
    String expected = "\"Hello\\r\\t\\n\\tWorld\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "", "", null));
  }

  public void testStrEscapeWithCarriageReturnTabNewLineCarriageReturnTab() {
    String input = "Hello\r\t\n\r\tWorld";
    String expected = "\"Hello\\r\\t\\n\\r\\tWorld\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "", "", null));
  }

  public void testStrEscapeWithCarriageReturnTabNewLineCarriageReturnTabNewLine() {
    String input = "Hello\r\t\n\r\t\nWorld";
    String expected = "\"Hello\\r\\t\\n\\r\\t\\nWorld\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "", "", null));
  }

  public void testStrEscapeWithCarriageReturnTabNewLineCarriageReturnTabNewLineBackslash() {
    String input = "Hello\r\t\n\r\t\n\\World";
    String expected = "\"Hello\\r\\t\\n\\r\\t\\n\\\\World\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "", "\\\\", null));
  }

  public void testStrEscapeWithCarriageReturnTabNewLineCarriageReturnTabNewLineDoubleQuote() {
    String input = "Hello\r\t\n\r\t\n\"World";
    String expected = "\"Hello\\r\\t\\n\\r\\t\\n\\\"World\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\"", "", "", null));
  }

  public void testStrEscapeWithCarriageReturnTabNewLineCarriageReturnTabNewLineSingleQuote() {
    String input = "Hello\r\t\n\r\t\n'World";
    String expected = "\"Hello\\r\\t\\n\\r\\t\\n\\'World\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "\\'", "", null));
  }

  public void testStrEscapeWithCarriageReturnTabNewLineCarriageReturnTabNewLineBreak() {
    String input = "Hello\r\t\n\r\t\n-->";
    String expected = "\"Hello\\r\\t\\n\\r\\t\\n\\>\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "",
