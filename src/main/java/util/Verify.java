package util;

import java.util.List;



public class Verify {
  private static List<String> errors;

  public static synchronized void verify(boolean flag, String message) {
    System.out.println(flag + ": " + message);
  }
}
