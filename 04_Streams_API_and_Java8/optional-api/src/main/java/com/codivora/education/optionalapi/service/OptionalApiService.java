package com.codivora.education.optionalapi.service;

import com.codivora.education.optionalapi.domain.User;
import com.codivora.education.optionalapi.dto.OrElseResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class OptionalApiService {
  private static final Map<String, User> DIRECTORY =
      Map.of(
          "u1", new User("u1", "Ravi", "ravi@codivora.io"),
          "u2", new User("u2", "Anita", null),
          "u3", new User("u3", "John", "john@gmail.com"));

  public String email(String id) {
    return lookupEmail(id).orElse("no email on file");
  }

  public OrElseResponse orElseVsOrElseGet(String id) {
    List<String> sideEffects = new ArrayList<>();
    Optional<String> email = lookupEmail(id);
    String viaOrElse = email.orElse(buildFallback(sideEffects, "orElse"));
    String viaOrElseGet = email.orElseGet(() -> buildFallback(sideEffects, "orElseGet"));
    return new OrElseResponse(id, email.isPresent(), viaOrElse, viaOrElseGet, sideEffects);
  }

  public String corporateEmail(String id) {
    return Optional.ofNullable(DIRECTORY.get(id))
        .map(User::email)
        .filter(email -> email.endsWith("@codivora.io"))
        .map(String::toUpperCase)
        .orElse("no corporate email");
  }

  public User require(String id) {
    return Optional.ofNullable(DIRECTORY.get(id))
        .orElseThrow(() -> new NoSuchElementException("no user with id " + id));
  }

  private Optional<String> lookupEmail(String id) {
    return Optional.ofNullable(DIRECTORY.get(id)).map(User::email);
  }

  private String buildFallback(List<String> sideEffects, String caller) {
    sideEffects.add(caller + " evaluated the fallback");
    return "fallback@codivora.io";
  }
}
