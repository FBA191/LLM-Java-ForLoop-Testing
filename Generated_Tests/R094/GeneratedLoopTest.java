```java
package com.google.javascript.jscomp;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

  public void testStrEscapeWithDefaultCharset() {
    String input = "Hello\nWorld\r\t\\\"\\'<>";
    String expected = "\"Hello\\nWorld\\r\\t\\\\\\\"\\'<>\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "", "", null));
  }

  public void testStrEscapeWithCustomCharset() {
    CharsetEncoder encoder = StandardCharsets.UTF_8.newEncoder();
    String input = "Hello\nWorld\r\t\\\"\\'<>";
    String expected = "\"Hello\\nWorld\\r\\t\\\\\\\"\\'<>\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "", "", encoder));
  }

  public void testStrEscapeWithSingleQuotes() {
    String input = "Hello\nWorld\r\t\\\"\\'<>";
    String expected = "'Hello\\nWorld\\r\\t\\\\\\\"\\'<>'";
    assertEquals(expected, CodeGenerator.strEscape(input, '\'', "", "", "", null));
  }

  public void testStrEscapeWithBackslashEscape() {
    String input = "Hello\nWorld\r\t\\\"\\'<>";
    String expected = "\"Hello\\nWorld\\r\\t\\\\\\\"\\'<>\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "", "", "\\\\", null));
  }

  public void testStrEscapeWithDoubleQuoteEscape() {
    String input = "Hello\nWorld\r\t\\\"\\'<>";
    String expected = "\"Hello\\nWorld\\r\\t\\\\\\\"\\'<>\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\\\"", "", "", null));
  }

  public void testStrEscapeWithSingleQuoteEscape() {
    String input = "Hello\nWorld\r\t\\\"\\'<>";
    String expected = "'Hello\\nWorld\\r\\t\\\\\\\"\\'<>'";
    assertEquals(expected, CodeGenerator.strEscape(input, '\'', "\\\\'", "", "", null));
  }

  public void testStrEscapeWithBackslashAndDoubleQuoteEscape() {
    String input = "Hello\nWorld\r\t\\\"\\'<>";
    String expected = "\"Hello\\nWorld\\r\\t\\\\\\\"\\'<>\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\\\"", "", "\\\\", null));
  }

  public void testStrEscapeWithBackslashAndSingleQuoteEscape() {
    String input = "Hello\nWorld\r\t\\\"\\'<>";
    String expected = "'Hello\\nWorld\\r\\t\\\\\\\"\\'<>'";
    assertEquals(expected, CodeGenerator.strEscape(input, '\'', "\\\\'", "", "\\\\", null));
  }

  public void testStrEscapeWithBackslashDoubleQuoteSingleQuoteEscape() {
    String input = "Hello\nWorld\r\t\\\"\\'<>";
    String expected = "\"Hello\\nWorld\\r\\t\\\\\\\"\\'<>\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\\\"", "\\\\'", "\\\\", null));
  }

  public void testStrEscapeWithBackslashDoubleQuoteSingleQuoteBackslashEscape() {
    String input = "Hello\nWorld\r\t\\\"\\'<>";
    String expected = "\"Hello\\nWorld\\r\\t\\\\\\\"\\'<>\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\\\"", "\\\\'", "\\\\", null));
  }

  public void testStrEscapeWithBackslashDoubleQuoteSingleQuoteBackslashDoubleQuoteEscape() {
    String input = "Hello\nWorld\r\t\\\"\\'<>";
    String expected = "\"Hello\\nWorld\\r\\t\\\\\\\"\\'<>\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\\\"", "\\\\'", "\\\\\"", null));
  }

  public void testStrEscapeWithBackslashDoubleQuoteSingleQuoteBackslashSingleQuoteEscape() {
    String input = "Hello\nWorld\r\t\\\"\\'<>";
    String expected = "\"Hello\\nWorld\\r\\t\\\\\\\"\\'<>\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\\\"", "\\\\'", "\\\\'", null));
  }

  public void testStrEscapeWithBackslashDoubleQuoteSingleQuoteBackslashBackslashEscape() {
    String input = "Hello\nWorld\r\t\\\"\\'<>";
    String expected = "\"Hello\\nWorld\\r\\t\\\\\\\"\\'<>\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\\\"", "\\\\'", "\\\\", null));
  }

  public void testStrEscapeWithBackslashDoubleQuoteSingleQuoteBackslashDoubleQuoteSingleQuoteEscape() {
    String input = "Hello\nWorld\r\t\\\"\\'<>";
    String expected = "\"Hello\\nWorld\\r\\t\\\\\\\"\\'<>\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\\\"", "\\\\'", "\\\\\"", null));
  }

  public void testStrEscapeWithBackslashDoubleQuoteSingleQuoteBackslashDoubleQuoteSingleQuoteBackslashEscape() {
    String input = "Hello\nWorld\r\t\\\"\\'<>";
    String expected = "\"Hello\\nWorld\\r\\t\\\\\\\"\\'<>\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\\\"", "\\\\'", "\\\\\"", null));
  }

  public void testStrEscapeWithBackslashDoubleQuoteSingleQuoteBackslashDoubleQuoteSingleQuoteBackslashDoubleQuoteEscape() {
    String input = "Hello\nWorld\r\t\\\"\\'<>";
    String expected = "\"Hello\\nWorld\\r\\t\\\\\\\"\\'<>\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\\\"", "\\\\'", "\\\\\"", null));
  }

  public void testStrEscapeWithBackslashDoubleQuoteSingleQuoteBackslashDoubleQuoteSingleQuoteBackslashSingleQuoteEscape() {
    String input = "Hello\nWorld\r\t\\\"\\'<>";
    String expected = "\"Hello\\nWorld\\r\\t\\\\\\\"\\'<>\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\\\"", "\\\\'", "\\\\\"", null));
  }

  public void testStrEscapeWithBackslashDoubleQuoteSingleQuoteBackslashDoubleQuoteSingleQuoteBackslashBackslashEscape() {
    String input = "Hello\nWorld\r\t\\\"\\'<>";
    String expected = "\"Hello\\nWorld\\r\\t\\\\\\\"\\'<>\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\\\"", "\\\\'", "\\\\\"", null));
  }

  public void testStrEscapeWithBackslashDoubleQuoteSingleQuoteBackslashDoubleQuoteSingleQuoteBackslashDoubleQuoteSingleQuoteEscape() {
    String input = "Hello\nWorld\r\t\\\"\\'<>";
    String expected = "\"Hello\\nWorld\\r\\t\\\\\\\"\\'<>\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\\\"", "\\\\'", "\\\\\"", null));
  }

  public void testStrEscapeWithBackslashDoubleQuoteSingleQuoteBackslashDoubleQuoteSingleQuoteBackslashDoubleQuoteSingleQuoteBackslashEscape() {
    String input = "Hello\nWorld\r\t\\\"\\'<>";
    String expected = "\"Hello\\nWorld\\r\\t\\\\\\\"\\'<>\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\\\"", "\\\\'", "\\\\\"", null));
  }

  public void testStrEscapeWithBackslashDoubleQuoteSingleQuoteBackslashDoubleQuoteSingleQuoteBackslashDoubleQuoteSingleQuoteBackslashDoubleQuoteEscape() {
    String input = "Hello\nWorld\r\t\\\"\\'<>";
    String expected = "\"Hello\\nWorld\\r\\t\\\\\\\"\\'<>\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\\\"", "\\\\'", "\\\\\"", null));
  }

  public void testStrEscapeWithBackslashDoubleQuoteSingleQuoteBackslashDoubleQuoteSingleQuoteBackslashDoubleQuoteSingleQuoteBackslashDoubleQuoteSingleQuoteEscape() {
    String input = "Hello\nWorld\r\t\\\"\\'<>";
    String expected = "\"Hello\\nWorld\\r\\t\\\\\\\"\\'<>\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\\\"", "\\\\'", "\\\\\"", null));
  }

  public void testStrEscapeWithBackslashDoubleQuoteSingleQuoteBackslashDoubleQuoteSingleQuoteBackslashDoubleQuoteSingleQuoteBackslashDoubleQuoteSingleQuoteBackslashEscape() {
    String input = "Hello\nWorld\r\t\\\"\\'<>";
    String expected = "\"Hello\\nWorld\\r\\t\\\\\\\"\\'<>\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\\\"", "\\\\'", "\\\\\"", null));
  }

  public void testStrEscapeWithBackslashDoubleQuoteSingleQuoteBackslashDoubleQuoteSingleQuoteBackslashDoubleQuoteSingleQuoteBackslashDoubleQuoteSingleQuoteBackslashDoubleQuoteEscape() {
    String input = "Hello\nWorld\r\t\\\"\\'<>";
    String expected = "\"Hello\\nWorld\\r\\t\\\\\\\"\\'<>\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\\\"", "\\\\'", "\\\\\"", null));
  }

  public void testStrEscapeWithBackslashDoubleQuoteSingleQuoteBackslashDoubleQuoteSingleQuoteBackslashDoubleQuoteSingleQuoteBackslashDoubleQuoteSingleQuoteBackslashDoubleQuoteSingleQuoteEscape() {
    String input = "Hello\nWorld\r\t\\\"\\'<>";
    String expected = "\"Hello\\nWorld\\r\\t\\\\\\\"\\'<>\"";
    assertEquals(expected, CodeGenerator.strEscape(input, '"', "\\\\\"", "\\\\'", "\\\\\"", null));
  }

  public void testStrEscapeWithBackslashDoubleQuoteSingleQuoteBackslashDoubleQuoteSingleQuoteBackslashDoubleQuoteSingleQuoteBackslashDoubleQuoteSingleQuoteBackslashDoubleQuoteSingleQuoteBackslashEscape() {
    String input = "Hello\nWorld\r\t\\\"\\'<>
