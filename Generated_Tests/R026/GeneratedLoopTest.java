package com.google.javascript.rhino;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

  public void testEmptyString() {
    assertFalse(TokenStream.isJSIdentifier(""));
  }

  public void testNonIdentifierStart() {
    assertFalse(TokenStream.isJSIdentifier("1"));
  }

  public void testSingleCharacterIdentifier() {
    assertTrue(TokenStream.isJSIdentifier("a"));
  }

  public void testMultiCharacterIdentifier() {
    assertTrue(TokenStream.isJSIdentifier("abc"));
  }

  public void testMultiCharacterNonIdentifier() {
    assertFalse(TokenStream.isJSIdentifier("ab1"));
  }

  public void testZeroIterations() {
    String s = "abc";
    int length = s.length();
    boolean result = false;
    for (int i = 1; i < length; i++) {
      result = Character.isJavaIdentifierPart(s.charAt(i));
    }
    assertFalse(result);
  }

  public void testOneIteration() {
    String s = "a1";
    int length = s.length();
    boolean result = false;
    for (int i = 1; i < length; i++) {
      result = Character.isJavaIdentifierPart(s.charAt(i));
    }
    assertTrue(result);
  }

  public void testMultipleIterations() {
    String s = "abc";
    int length = s.length();
    boolean result = true;
    for (int i = 1; i < length; i++) {
      result = result && Character.isJavaIdentifierPart(s.charAt(i));
    }
    assertTrue(result);
  }

  public void testEarlyExit() {
    String s = "a1";
    int length = s.length();
    boolean result = false;
    for (int i = 1; i < length; i++) {
      if (!Character.isJavaIdentifierPart(s.charAt(i))) {
        result = false;
        break;
      }
    }
    assertFalse(result);
  }
}
