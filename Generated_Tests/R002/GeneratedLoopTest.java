package com.google.javascript.rhino;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

  public void testEmptyString() {
    assertFalse(TokenStream.isJSIdentifier(""));
  }

  public void testNonIdentifierStart() {
    assertFalse(TokenStream.isJSIdentifier("1"));
  }

  public void testNonIdentifierPart() {
    assertFalse(TokenStream.isJSIdentifier("1a2"));
  }

  public void testIdentifier() {
    assertTrue(TokenStream.isJSIdentifier("a"));
  }

  public void testMultiCharacterIdentifier() {
    assertTrue(TokenStream.isJSIdentifier("abc"));
  }

  public void testKeyword() {
    assertFalse(TokenStream.isJSIdentifier("function"));
  }

  public void testNullInput() {
    try {
      TokenStream.isJSIdentifier(null);
      fail("Expected NullPointerException");
    } catch (NullPointerException e) {
      // Expected
    }
  }
}
