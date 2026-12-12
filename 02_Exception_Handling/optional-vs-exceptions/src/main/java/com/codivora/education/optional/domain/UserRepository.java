package com.codivora.education.optional.domain;

import java.util.Map;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {
  private final Map<String, User> users =
      Map.of(
          "u-1", new User("u-1", "Ananya"),
          "u-2", new User("u-2", "Rohit"));

  public Optional<User> findById(String id) {
    return Optional.ofNullable(users.get(id));
  }
}
