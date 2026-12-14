package com.codivora.education.hierarchy.service;

import com.codivora.education.hierarchy.dto.ClassificationResponse;
import com.codivora.education.hierarchy.dto.DecisionRequest;
import com.codivora.education.hierarchy.dto.DecisionResponse;
import com.codivora.education.hierarchy.dto.TreeResponse;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class HierarchyService {
  private static final List<String> PACKAGES =
      List.of(
          "java.lang.",
          "java.io.",
          "java.util.",
          "java.sql.",
          "java.util.concurrent.",
          "java.time.");

  public ClassificationResponse classify(String type) {
    Class<?> resolved = resolve(type);
    if (!Throwable.class.isAssignableFrom(resolved)) {
      throw new IllegalArgumentException(type + " is not a Throwable");
    }
    if (Error.class.isAssignableFrom(resolved)) {
      return new ClassificationResponse(
          resolved.getSimpleName(),
          "Error",
          false,
          false,
          "a JVM-level failure; there is nothing sensible to do, so do not catch it");
    }
    if (RuntimeException.class.isAssignableFrom(resolved)) {
      return new ClassificationResponse(
          resolved.getSimpleName(),
          "Unchecked (RuntimeException)",
          false,
          false,
          "a programming error; validate inputs and fix the code rather than catching it");
    }
    if (Exception.class.isAssignableFrom(resolved)) {
      return new ClassificationResponse(
          resolved.getSimpleName(),
          "Checked (Exception)",
          true,
          true,
          "the compiler forces handle-or-declare; recover, or wrap with the cause and rethrow");
    }
    return new ClassificationResponse(
        resolved.getSimpleName(),
        "Throwable",
        false,
        false,
        "the root type; catch a specific subtype instead");
  }

  public DecisionResponse decide(DecisionRequest request) {
    if (request.callerCanRecover()) {
      return new DecisionResponse(
          request.situation(),
          "checked exception",
          "extends Exception",
          "the caller can plausibly recover, so make the possibility visible in the signature");
    }
    return new DecisionResponse(
        request.situation(),
        "unchecked exception",
        "extends RuntimeException",
        "it signals a bug or broken contract; keep signatures clean and fix the calling code");
  }

  public TreeResponse tree() {
    return new TreeResponse(
        List.of("OutOfMemoryError", "StackOverflowError"),
        List.of("IOException", "SQLException", "FileNotFoundException", "InterruptedException"),
        List.of(
            "NullPointerException",
            "IllegalArgumentException",
            "IllegalStateException",
            "ClassCastException"),
        "Throwable splits into Error (fatal, do not catch) and Exception; Exception splits into "
            + "checked (compiler-enforced) and RuntimeException (unchecked, a broken contract)");
  }

  private Class<?> resolve(String type) {
    if (type.contains(".")) {
      return loadOrThrow(type);
    }
    return PACKAGES.stream()
        .map(prefix -> tryLoad(prefix + type))
        .flatMap(Optional::stream)
        .findFirst()
        .orElseThrow(() -> new IllegalArgumentException("unknown throwable type: " + type));
  }

  private Optional<Class<?>> tryLoad(String fullyQualified) {
    try {
      return Optional.of(Class.forName(fullyQualified));
    } catch (ClassNotFoundException ignored) {
      return Optional.empty();
    }
  }

  private Class<?> loadOrThrow(String fullyQualified) {
    try {
      return Class.forName(fullyQualified);
    } catch (ClassNotFoundException exception) {
      throw new IllegalArgumentException("unknown throwable type: " + fullyQualified);
    }
  }
}
