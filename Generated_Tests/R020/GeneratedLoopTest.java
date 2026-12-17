package com.google.javascript.jscomp;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

  public void testEmptyString() {
    String input = "";
    String expected = "\"\"";
    String result = CodeGenerator.strEscape(input, 'a', "aa", "aa", "aa", null);
    assertEquals(expected, result);
  }

  public void testSingleCharacter() {
    String input = "a";
    String expected = "\"a\"";
    String result = CodeGenerator.strEscape(input, 'a', "aa", "aa", "aa", null);
    assertEquals(expected, result);
  }

  public void testSpecialCharacters() {
    String input = "\\n\\r\\t\\0";
    String expected = "\"\\n\\r\\t\\0\"";
    String result = CodeGenerator.strEscape(input, 'a', "aa", "aa", "aa", null);
    assertEquals(expected, result);
  }

  public void testDoubleQuoteEscape() {
    String input = "\"";
    String expected = "\"\\\"\"";
    String result = CodeGenerator.strEscape(input, 'a', "\"\"", "aa", "aa", null);
    assertEquals(expected, result);
  }

  public void testSingleQuoteEscape() {
    String input = "'";
    String expected = "'\\''";
    String result = CodeGenerator.strEscape(input, 'a', "aa", "'", "aa", null);
    assertEquals(expected, result);
  }

  public void testBackslashEscape() {
    String input = "\\";
    String expected = "\\\\\"";
    String result = CodeGenerator.strEscape(input, 'a', "aa", "aa", "\\\\", null);
    assertEquals(expected, result);
  }

  public void testBreak() {
    String input = ">-->";
    String expected = "\">--\\>\"";
    String result = CodeGenerator.strEscape(input, 'a', "aa", "aa", "aa", null);
    assertEquals(expected, result);
  }

  public void testBreak2() {
    String input = "]]]";
    String expected = "\">]]\\>\"";
    String result = CodeGenerator.strEscape(input, 'a', "aa", "aa", "aa", null);
    assertEquals(expected, result);
  }

  public void testBreak3() {
    String input = "</script>";
    String expected = "<\\/script\"";
    String result = CodeGenerator.strEscape(input, 'a', "aa", "aa", "aa", null);
    assertEquals(expected, result);
  }

  public void testBreak4() {
    String input = "<!--";
    String expected = "<\\!--\"";
    String result = CodeGenerator.strEscape(input, 'a', "aa", "aa", "aa", null);
    assertEquals(expected, result);
  }

  public void testNonAsciiCharacter() {
    String input = "\u00A0";
    String expected = "\\u00A0";
    String result = CodeGenerator.strEscape(input, 'a', "aa", "aa", "aa", null);
    assertEquals(expected, result);
  }

  public void testNonAsciiCharacterWithEncoder() {
    String input = "\u00A0";
    String expected = "\\u00A0";
    String result = CodeGenerator.strEscape(input, 'a', "aa", "aa", "aa", CharsetEncoder.newInstance("UTF-8"));
    assertEquals(expected, result);
  }

  public void testNonAsciiCharacterWithoutEncoder() {
    String input = "\u00A0";
    String expected = "\\u00A0";
    String result = CodeGenerator.strEscape(input, 'a', "aa", "aa", "aa", null);
    assertEquals(expected, result);
  }

  public void testZeroIterations() {
    String input = "";
    String expected = "\"\"";
    String result = CodeGenerator.strEscape(input, 'a', "aa", "aa", "aa", null);
    assertEquals(expected, result);
  }

  public void testOneIteration() {
    String input = "a";
    String expected = "\"a\"";
    String result = CodeGenerator.strEscape(input, 'a', "aa", "aa", "aa", null);
    assertEquals(expected, result);
  }

  public void testMultipleIterations() {
    String input = "abc";
    String expected = "\"abc\"";
    String result = CodeGenerator.strEscape(input, 'a', "aa", "aa", "aa", null);
    assertEquals(expected, result);
  }
}
