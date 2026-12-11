package com.linkedin.openhouse;

public final class GreetingTest {
  public static void main(String[] args) {
    assertEquals("Hello, OpenHouse!", Greeting.hello("OpenHouse"));
    assertEquals("Goodbye, OpenHouse!", Greeting.goodbye("OpenHouse"));
    assertEquals("HELLO, OPENHOUSE!", Greeting.shout("OpenHouse"));
    System.out.println("GreetingTest: all tests passed");
  }

  private static void assertEquals(String expected, String actual) {
    if (!expected.equals(actual)) {
      throw new AssertionError("expected <" + expected + "> but was <" + actual + ">");
    }
  }
}
