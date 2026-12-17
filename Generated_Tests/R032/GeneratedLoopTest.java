package com.google.javascript.rhino;

import junit.framework.TestCase;

public class GeneratedLoopTest extends TestCase {

  public void testEmptyString() {
    assertFalse(TokenStream.isJSIdentifier(""));
  }

  public void testNonIdentifierStart() {
    assertFalse(TokenStream.isJSIdentifier("1"));
  }

  public void testValidIdentifier() {
    assertTrue(TokenStream.isJSIdentifier("hello"));
  }

  public void testIdentifierWithDigits() {
    assertTrue(TokenStream.isJSIdentifier("hello123"));
  }

  public void testIdentifierWithSpecialChars() {
    assertTrue(TokenStream.isJSIdentifier("hello!@#"));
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
