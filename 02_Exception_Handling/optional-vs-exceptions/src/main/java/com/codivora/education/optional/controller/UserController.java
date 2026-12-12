package com.codivora.education.optional.controller;

import com.codivora.education.optional.domain.User;
import com.codivora.education.optional.dto.BenchmarkResponse;
import com.codivora.education.optional.dto.OptionalLookupResponse;
import com.codivora.education.optional.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
  private final UserService service;

  public UserController(UserService service) {
    this.service = service;
  }

  @GetMapping("/users/{id}/optional")
  public OptionalLookupResponse optional(@PathVariable String id) {
    return service.lookupOptional(id);
  }

  @GetMapping("/users/{id}")
  public User orThrow(@PathVariable String id) {
    return service.lookupOrThrow(id);
  }

  @GetMapping("/cost/benchmark")
  public BenchmarkResponse benchmark(@RequestParam(defaultValue = "100000") int iterations) {
    return service.benchmark(iterations);
  }
}
