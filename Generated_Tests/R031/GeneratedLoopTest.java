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

  public void testNonIdentifierCharacter() {
    assertFalse(TokenStream.isJSIdentifier("ab1"));
  }

  public void testZeroIterations() {
    String input = "abc";
    int length = input.length();
    boolean result = TokenStream.isJSIdentifier(input);
    assertTrue(result);
  }

  public void testOneIteration() {
    String input = "a";
    int length = input.length();
    boolean result = TokenStream.isJSIdentifier(input);
    assertTrue(result);
  }

  public void testMultipleIterations() {
    String input = "abc";
    int length = input.length();
    boolean result = TokenStream.isJSIdentifier(input);
    assertTrue(result);
  }

  public void testEarlyExit() {
    String input = "a1bc";
    int length = input.length();
    boolean result = TokenStream.isJSIdentifier(input);
    assertFalse(result);
  }

  public void testBoundaryValues() {
    String input = "a";
    int length = input.length();
    boolean result = TokenStream.isJSIdentifier(input);
    assertTrue(result);
  }
}
