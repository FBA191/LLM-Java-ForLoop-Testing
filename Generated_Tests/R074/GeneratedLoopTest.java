package com.google.javascript.jscomp;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

  public void testStrEscapeEmptyString() {
    String result = CodeGenerator.strEscape("", '"', "\\\"", "\'", "\\", null);
    assertEquals("\"\"", result);
  }

  public void testStrEscapeSingleCharacter() {
    String result = CodeGenerator.strEscape("a", '"', "\\\"", "\'", "\\", null);
    assertEquals("\"a\"", result);
  }

  public void testStrEscapeMultipleCharacters() {
    String result = CodeGenerator.strEscape("abc", '"', "\\\"", "\'", "\\", null);
    assertEquals("\"abc\"", result);
  }

  public void testStrEscapeWithEscapeCharacters() {
    String result = CodeGenerator.strEscape("a\\b\"\'c", '"', "\\\"", "\'", "\\", null);
    assertEquals("\"a\\b\\\"\\'c\"", result);
  }

  public void testStrEscapeWithNewLine() {
    String result = CodeGenerator.strEscape("a\nb", '"', "\\\"", "\'", "\\", null);
    assertEquals("\"a\\nb\"", result);
  }

  public void testStrEscapeWithCarriageReturn() {
    String result = CodeGenerator.strEscape("a\rb", '"', "\\\"", "\'", "\\", null);
    assertEquals("\"a\\rb\"", result);
  }

  public void testStrEscapeWithTab() {
    String result = CodeGenerator.strEscape("a\tb", '"', "\\\"", "\'", "\\", null);
    assertEquals("\"a\\tb\"", result);
  }

  public void testStrEscapeWithGreaterThan() {
    String result = CodeGenerator.strEscape("a>b", '"', "\\\"", "\'", "\\", null);
    assertEquals("\"a\\>b\"", result);
  }

  public void testStrEscapeWithLessThan() {
    String result = CodeGenerator.strEscape("a<b", '"', "\\\"", "\'", "\\", null);
    assertEquals("\"a<\\/script\"", result);
  }

  public void testStrEscapeWithLessThanComment() {
    String result = CodeGenerator.strEscape("a<!--", '"', "\\\"", "\'", "\\", null);
    assertEquals("\"a<\\!--\"", result);
  }

  public void testStrEscapeWithUnicodeCharacter() {
    String result = CodeGenerator.strEscape("\u00A0", '"', "\\\"", "\'", "\\", null);
    assertEquals("\"\\u00A0\"", result);
  }

  public void testStrEscapeWithCharsetEncoder() {
    CharsetEncoder encoder = StandardCharsets.UTF_8.newEncoder();
    String result = CodeGenerator.strEscape("a\u00A0b", '"', "\\\"", "\'", "\\", encoder);
    assertEquals("\"a\\u00A0b\"", result);
  }

  public void testStrEscapeWithNonEncodableCharacter() {
    CharsetEncoder encoder = StandardCharsets.US_ASCII.newEncoder();
    String result = CodeGenerator.strEscape("a\u00A0b", '"', "\\\"", "\'", "\\", encoder);
    assertEquals("\"a\\u00A0b\"", result);
  }
}
