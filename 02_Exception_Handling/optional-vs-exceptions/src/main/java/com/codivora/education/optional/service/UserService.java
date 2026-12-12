package com.codivora.education.optional.service;

import com.codivora.education.optional.domain.User;
import com.codivora.education.optional.domain.UserRepository;
import com.codivora.education.optional.dto.BenchmarkResponse;
import com.codivora.education.optional.dto.OptionalLookupResponse;
import com.codivora.education.optional.exception.UserNotFoundException;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class UserService {
  private final UserRepository repository;

  public UserService(UserRepository repository) {
    this.repository = repository;
  }

  public OptionalLookupResponse lookupOptional(String id) {
    Optional<User> user = repository.findById(id);
    return new OptionalLookupResponse(
        id,
        user.isPresent(),
        user.orElse(null),
        "a missing user is an expected outcome, so Optional returns empty with a 200 rather than "
            + "throwing; the caller decides what absence means");
  }

  public User lookupOrThrow(String id) {
    return repository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
  }

  public BenchmarkResponse benchmark(int iterations) {
    if (iterations < 1 || iterations > 1_000_000) {
      throw new IllegalArgumentException("iterations must be between 1 and 1000000");
    }
    long sink = 0;
    sink += runThrowLoop(Math.min(iterations, 1000));
    sink += runOptionalLoop(Math.min(iterations, 1000));

    long throwStart = System.nanoTime();
    sink += runThrowLoop(iterations);
    long throwTotal = System.nanoTime() - throwStart;

    long optionalStart = System.nanoTime();
    sink += runOptionalLoop(iterations);
    long optionalTotal = System.nanoTime() - optionalStart;

    double throwAvg = (double) throwTotal / iterations;
    double optionalAvg = (double) optionalTotal / iterations;
    double slowdown = optionalAvg == 0 ? 0 : throwAvg / optionalAvg;
    return new BenchmarkResponse(
        iterations,
        throwTotal,
        optionalTotal,
        throwAvg,
        optionalAvg,
        slowdown,
        "throwing on every miss is far slower because each Throwable constructor walks the stack "
            + "via fillInStackTrace; Optional does the same check for near-zero cost (sink="
            + sink
            + ")");
  }

  private long runThrowLoop(int iterations) {
    long sink = 0;
    for (int i = 0; i < iterations; i++) {
      try {
        throw new UserNotFoundException("missing-" + i);
      } catch (UserNotFoundException miss) {
        sink += miss.getMessage().length();
      }
    }
    return sink;
  }

  private long runOptionalLoop(int iterations) {
    long sink = 0;
    for (int i = 0; i < iterations; i++) {
      Optional<User> user = repository.findById("missing-" + i);
      if (user.isEmpty()) {
        sink += 1;
      }
    }
    return sink;
  }
}
