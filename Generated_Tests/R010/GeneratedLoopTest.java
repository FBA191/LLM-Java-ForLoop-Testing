package com.google.javascript.jscomp;

import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;

public class GeneratedLoopTest extends TestCase {

  @Test
  public void testSimpleEscape() {
    String input = "Hello, World!";
    char quote = '"';
    String doublequoteEscape = "\\\"";
    String singlequoteEscape = "\\'";
    String backslashEscape = "\\\\";
    CharsetEncoder outputCharsetEncoder = null;

    String expected = "\"Hello, World!\"";
    String actual = CodeGenerator.strEscape(input, quote, doublequoteEscape, singlequoteEscape, backslashEscape, outputCharsetEncoder);
    assertEquals(expected, actual);
  }

  @Test
  public void testEscapeSpecialChars() {
    String input = "Hello\nWorld!";
    char quote = '"';
    String doublequoteEscape = "\\\"";
    String singlequoteEscape = "\\'";
    String backslashEscape = "\\\\";
    CharsetEncoder outputCharsetEncoder = null;

    String expected = "\"Hello\\nWorld!\"";
    String actual = CodeGenerator.strEscape(input, quote, doublequoteEscape, singlequoteEscape, backslashEscape, outputCharsetEncoder);
    assertEquals(expected, actual);
  }

  @Test
  public void testEscapeUnicode() {
    String input = "Hello";
    char quote = '"';
    String doublequoteEscape = "\\\"";
    String singlequoteEscape = "\\'";
    String backslashEscape = "\\\\";
    CharsetEncoder outputCharsetEncoder = Charset.forName("UTF-8").newEncoder();

    String expected = "\"Hello\"";
    String actual = CodeGenerator.strEscape(input, quote, doublequoteEscape, singlequoteEscape, backslashEscape, outputCharsetEncoder);
    assertEquals(expected, actual);
  }

  @Test
  public void testEscapeInvalidChars() {
    String input = "Hello";
    char quote = '"';
    String doublequoteEscape = "\\\"";
    String singlequoteEscape = "\\'";
    String backslashEscape = "\\\\";
    CharsetEncoder outputCharsetEncoder = Charset.forName("ASCII").newEncoder();

    String expected = "\"Hello\"";
    String actual = CodeGenerator.strEscape(input, quote, doublequoteEscape, singlequoteEscape, backslashEscape, outputCharsetEncoder);
    assertEquals(expected, actual);
  }

  @Test
  public void testNullInput() {
    String input = null;
    char quote = '"';
    String doublequoteEscape = "\\\"";
    String singlequoteEscape = "\\'";
    String backslashEscape = "\\\\";
    CharsetEncoder outputCharsetEncoder = null;

    String expected = "\"\"";
    String actual = CodeGenerator.strEscape(input, quote, doublequoteEscape, singlequoteEscape, backslashEscape, outputCharsetEncoder);
    assertEquals(expected, actual);
  }

  @Test
  public void testEmptyInput() {
    String input = "";
    char quote = '"';
    String doublequoteEscape = "\\\"";
    String singlequoteEscape = "\\'";
    String backslashEscape = "\\\\";
    CharsetEncoder outputCharsetEncoder = null;

    String expected = "\"\"";
    String actual = CodeGenerator.strEscape(input, quote, doublequoteEscape, singlequoteEscape, backslashEscape, outputCharsetEncoder);
    assertEquals(expected, actual);
  }

  @Test
  public void testNullQuote() {
    String input = "Hello";
    char quote = '\0';
    String doublequoteEscape = "\\\"";
    String singlequoteEscape = "\\'";
    String backslashEscape = "\\\\";
    CharsetEncoder outputCharsetEncoder = null;

    String expected = "\"Hello\"";
    String actual = CodeGenerator.strEscape(input, quote, doublequoteEscape, singlequoteEscape, backslashEscape, outputCharsetEncoder);
    assertEquals(expected, actual);
  }

  @Test
  public void testNullDoublequoteEscape() {
    String input = "Hello";
    char quote = '"';
    String doublequoteEscape = null;
    String singlequoteEscape = "\\'";
    String backslashEscape = "\\\\";
    CharsetEncoder outputCharsetEncoder = null;

    String expected = "\"Hello\"";
    String actual = CodeGenerator.strEscape(input, quote, doublequoteEscape, singlequoteEscape, backslashEscape, outputCharsetEncoder);
    assertEquals(expected, actual);
  }

  @Test
  public void testNullSinglequoteEscape() {
    String input = "Hello";
    char quote = '"';
    String doublequoteEscape = "\\\"";
    String singlequoteEscape = null;
    String backslashEscape = "\\\\";
    CharsetEncoder outputCharsetEncoder = null;

    String expected = "\"Hello\"";
    String actual = CodeGenerator.strEscape(input, quote, doublequoteEscape, singlequoteEscape, backslashEscape, outputCharsetEncoder);
    assertEquals(expected, actual);
  }

  @Test
  public void testNullBackslashEscape() {
    String input = "Hello";
    char quote = '"';
    String doublequoteEscape = "\\\"";
    String singlequoteEscape = "\\'";
    String backslashEscape = null;
    CharsetEncoder outputCharsetEncoder = null;

    String expected = "\"Hello\"";
    String actual = CodeGenerator.strEscape(input, quote, doublequoteEscape, singlequoteEscape, backslashEscape, outputCharsetEncoder);
    assertEquals(expected, actual);
  }

  @Test
  public void testNullOutputCharsetEncoder() {
    String input = "Hello";
    char quote = '"';
    String doublequoteEscape = "\\\"";
    String singlequoteEscape = "\\'";
    String backslashEscape = "\\\\";
    CharsetEncoder outputCharsetEncoder = null;

    String expected = "\"Hello\"";
    String actual = CodeGenerator.strEscape(input, quote, doublequoteEscape, singlequoteEscape, backslashEscape, outputCharsetEncoder);
    assertEquals(expected, actual);
  }

  @Test
  public void testNullOutputCharsetEncoder2() {
    String input = "Hello";
    char quote = '"';
    String doublequoteEscape = "\\\"";
    String singlequoteEscape = "\\'";
    String backslashEscape = "\\\\";
    CharsetEncoder outputCharsetEncoder = Charset.forName("UTF-8").newEncoder();

    String expected = "\"Hello\"";
    String actual = CodeGenerator.strEscape(input, quote, doublequoteEscape, singlequoteEscape, backslashEscape, outputCharsetEncoder);
    assertEquals(expected, actual);
  }
}
