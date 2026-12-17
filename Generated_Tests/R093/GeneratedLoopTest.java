package com.google.javascript.jscomp;

import junit.framework.TestCase;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;

public class GeneratedLoopTest extends TestCase {

  public void testEmptyString() {
    String result = CodeGenerator.strEscape("", '"', "\\\"", "\'", "\\\\", StandardCharsets.UTF_8);
    assertEquals("\"\"", result);
  }

  public void testSingleCharacter() {
    String result = CodeGenerator.strEscape("a", '"', "\\\"", "\'", "\\\\", StandardCharsets.UTF_8);
    assertEquals("\"a\"", result);
  }

  public void testMultipleCharacters() {
    String result = CodeGenerator.strEscape("abc", '"', "\\\"", "\'", "\\\\", StandardCharsets.UTF_8);
    assertEquals("\"abc\"", result);
  }

  public void testEscapeBackslash() {
    String result = CodeGenerator.strEscape("\\", '"', "\\\"", "\'", "\\\\", StandardCharsets.UTF_8);
    assertEquals("\"\\\\\"", result);
  }

  public void testEscapeDoubleQuote() {
    String result = CodeGenerator.strEscape("\"", '"', "\\\"", "\'", "\\\\", StandardCharsets.UTF_8);
    assertEquals("\"\\\"\"", result);
  }

  public void testEscapeSingleQuote() {
    String result = CodeGenerator.strEscape("'", '"', "\\\"", "\'", "\\\\", StandardCharsets.UTF_8);
    assertEquals("\"\\'\"", result);
  }

  public void testEscapeNewline() {
    String result = CodeGenerator.strEscape("\n", '"', "\\\"", "\'", "\\\\", StandardCharsets.UTF_8);
    assertEquals("\"\\n\"", result);
  }

  public void testEscapeCarriageReturn() {
    String result = CodeGenerator.strEscape("\r", '"', "\\\"", "\'", "\\\\", StandardCharsets.UTF_8);
    assertEquals("\"\\r\"", result);
  }

  public void testEscapeTab() {
    String result = CodeGenerator.strEscape("\t", '"', "\\\"", "\'", "\\\\", StandardCharsets.UTF_8);
    assertEquals("\"\\t\"", result);
  }

  public void testEscapeGreaterThan() {
    String result = CodeGenerator.strEscape(">", '"', "\\\"", "\'", "\\\\", StandardCharsets.UTF_8);
    assertEquals("\"\\>\"", result);
  }

  public void testEscapeLessThan() {
    String result = CodeGenerator.strEscape("<", '"', "\\\"", "\'", "\\\\", StandardCharsets.UTF_8);
    assertEquals("\"<\\\"", result);
  }

  public void testEscapeLessThanScript() {
    String result = CodeGenerator.strEscape("<script", '"', "\\\"", "\'", "\\\\", StandardCharsets.UTF_8);
    assertEquals("\"<\\script\"", result);
  }

  public void testEscapeLessThanComment() {
    String result = CodeGenerator.strEscape("<!--", '"', "\\\"", "\'", "\\\\", StandardCharsets.UTF_8);
    assertEquals("\"<\\!--\"", result);
  }

  public void testEscapeNonAscii() {
    String result = CodeGenerator.strEscape("\u00A0", '"', "\\\"", "\'", "\\\\", StandardCharsets.UTF_8);
    assertEquals("\"\\u00A0\"", result);
  }

  public void testEscapeNonAsciiWithCharsetEncoder() {
    CharsetEncoder encoder = StandardCharsets.ISO_8859_1.newEncoder();
    String result = CodeGenerator.strEscape("\u00A0", '"', "\\\"", "\'", "\\\\", encoder);
    assertEquals("\"\\u00A0\"", result);
  }

  public void testEscapeNonAsciiWithCharsetEncoderNonEncodable() {
    CharsetEncoder encoder = StandardCharsets.US_ASCII.newEncoder();
    String result = CodeGenerator.strEscape("\u00A0", '"', "\\\"", "\'", "\\\\", encoder);
    assertEquals("\"\\u00A0\"", result);
  }

  public void testEscapeNull() {
    String result = CodeGenerator.strEscape("\0", '"', "\\\"", "\'", "\\\\", StandardCharsets.UTF_8);
    assertEquals("\"\\0\"", result);
  }
}
