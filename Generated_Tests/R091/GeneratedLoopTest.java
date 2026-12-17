package com.google.javascript.jscomp;

import junit.framework.TestCase;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public class GeneratedLoopTest extends TestCase {

  public void testStrEscapeEmptyString() {
    String result = CodeGenerator.strEscape("", '"', "\\\"", "\'", "\\\\", StandardCharsets.UTF_8);
    assertEquals("\"\"", result);
  }

  public void testStrEscapeSingleCharacter() {
    String result = CodeGenerator.strEscape("a", '"', "\\\"", "\'", "\\\\", StandardCharsets.UTF_8);
    assertEquals("\"a\"", result);
  }

  public void testStrEscapeMultipleCharacters() {
    String result = CodeGenerator.strEscape("hello\nworld", '"', "\\\"", "\'", "\\\\", StandardCharsets.UTF_8);
    assertEquals("\"hello\\nworld\"", result);
  }

  public void testStrEscapeEscapeCharacter() {
    String result = CodeGenerator.strEscape("\\", '"', "\\\"", "\'", "\\\\", StandardCharsets.UTF_8);
    assertEquals("\"\\\\\"", result);
  }

  public void testStrEscapeDoubleQuote() {
    String result = CodeGenerator.strEscape("\"", '"', "\\\"", "\'", "\\\\", StandardCharsets.UTF_8);
    assertEquals("\"\\\"\"", result);
  }

  public void testStrEscapeSingleQuote() {
    String result = CodeGenerator.strEscape("'", '"', "\\\"", "\'", "\\\\", StandardCharsets.UTF_8);
    assertEquals("\"\\'\"", result);
  }

  public void testStrEscapeLessThan() {
    String result = CodeGenerator.strEscape("<", '"', "\\\"", "\'", "\\\\", StandardCharsets.UTF_8);
    assertEquals("\"<\\\"\"", result);
  }

  public void testStrEscapeGreaterThan() {
    String result = CodeGenerator.strEscape(">", '"', "\\\"", "\'", "\\\\", StandardCharsets.UTF_8);
    assertEquals("\"\\>\"", result);
  }

  public void testStrEscapeBreaks() {
    String result = CodeGenerator.strEscape("-->", '"', "\\\"", "\'", "\\\\", StandardCharsets.UTF_8);
    assertEquals("\"--\\>\"", result);
    result = CodeGenerator.strEscape("]]>", '"', "\\\"", "\'", "\\\\", StandardCharsets.UTF_8);
    assertEquals("\"]\\]\\>\"", result);
  }

  public void testStrEscapeNoCharsetEncoder() {
    String result = CodeGenerator.strEscape("hello\u0080", '"', "\\\"", "\'", "\\\\", null);
    assertEquals("\"hello\\u0080\"", result);
  }

  public void testStrEscapeWithCharsetEncoder() {
    CharsetEncoder encoder = StandardCharsets.UTF_8.newEncoder();
    String result = CodeGenerator.strEscape("hello\u0080", '"', "\\\"", "\'", "\\\\", encoder);
    assertEquals("\"hello\\u0080\"", result);
  }
}
