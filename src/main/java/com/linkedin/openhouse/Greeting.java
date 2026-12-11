package com.linkedin.openhouse;

public final class Greeting {
  private Greeting() {}

  public static String hello(String name) {
    return "Hello, " + name + "!";
  }

  public static String goodbye(String name) {
    return "Goodbye, " + name + "!";
  }

  public static String shout(String name) {
    return hello(name).toUpperCase();
  }
}
