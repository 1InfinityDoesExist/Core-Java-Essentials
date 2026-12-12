package com.codivora.education.concat.service;

import com.codivora.education.concat.dto.ConcatResponse;
import org.springframework.stereotype.Service;

@Service
public class ConcatService {
  public ConcatResponse compare(int iterations) {
    if (iterations < 1 || iterations > 60_000) {
      throw new IllegalArgumentException("iterations must be between 1 and 60000");
    }
    long startPlus = System.nanoTime();
    String joined = "";
    for (int i = 0; i < iterations; i++) {
      joined = joined + "x";
    }
    long plusMillis = (System.nanoTime() - startPlus) / 1_000_000;

    long startBuilder = System.nanoTime();
    StringBuilder builder = new StringBuilder();
    for (int i = 0; i < iterations; i++) {
      builder.append('x');
    }
    String built = builder.toString();
    long builderMillis = (System.nanoTime() - startBuilder) / 1_000_000;

    return new ConcatResponse(
        iterations,
        joined.length(),
        built.length(),
        plusMillis,
        builderMillis,
        "+ in a loop rebuilds the whole string each pass, so it is quadratic; "
            + "one StringBuilder reuses a growing buffer and stays linear");
  }
}
