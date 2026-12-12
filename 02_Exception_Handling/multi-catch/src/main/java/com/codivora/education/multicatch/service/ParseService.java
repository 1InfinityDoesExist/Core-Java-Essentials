package com.codivora.education.multicatch.service;

import com.codivora.education.multicatch.dto.ParseResponse;
import java.util.Set;
import org.springframework.stereotype.Service;

@Service
public class ParseService {
  private static final Set<String> KNOWN = Set.of("number", "array", "divide", "null");

  public ParseResponse process(String kind) {
    if (!KNOWN.contains(kind)) {
      throw new IllegalArgumentException("kind must be one of: number, array, divide, null");
    }
    try {
      trigger(kind);
      return new ParseResponse(kind, "completed normally", "none", "input processed with no error");
    } catch (NumberFormatException | ArrayIndexOutOfBoundsException | ArithmeticException failure) {
      return new ParseResponse(
          kind,
          "multi-catch (NumberFormatException | ArrayIndexOutOfBoundsException | ArithmeticException)",
          failure.getClass().getSimpleName(),
          "one catch block handles several unrelated types; the compiler emits one exception-table "
              + "row per type pointing at the same handler and the variable is implicitly final");
    } catch (RuntimeException failure) {
      return new ParseResponse(
          kind,
          "broader RuntimeException catch",
          failure.getClass().getSimpleName(),
          "a broader catch must come after the specific one; reverse the order and the specific "
              + "block becomes unreachable, which is a compile error");
    }
  }

  private void trigger(String kind) {
    switch (kind) {
      case "number" -> Integer.parseInt("not-a-number");
      case "array" -> {
        int[] slots = new int[2];
        int unused = slots[5];
      }
      case "divide" -> {
        int zero = "".length();
        int unused = 1 / zero;
      }
      case "null" -> {
        String value = null;
        value.length();
      }
      default -> throw new IllegalArgumentException("unreachable");
    }
  }
}
