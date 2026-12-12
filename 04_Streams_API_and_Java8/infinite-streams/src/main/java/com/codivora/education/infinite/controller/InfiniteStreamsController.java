package com.codivora.education.infinite.controller;

import com.codivora.education.infinite.service.InfiniteStreamsService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/infinite")
public class InfiniteStreamsController {
  private final InfiniteStreamsService service;

  public InfiniteStreamsController(InfiniteStreamsService service) {
    this.service = service;
  }

  @GetMapping("/naturals")
  public List<Integer> naturals(@RequestParam(defaultValue = "10") int n) {
    return service.naturals(n);
  }

  @GetMapping("/fibonacci")
  public List<Long> fibonacci(@RequestParam(defaultValue = "10") int n) {
    return service.fibonacci(n);
  }

  @GetMapping("/backoff")
  public List<Long> backoff(@RequestParam(defaultValue = "6") int steps) {
    return service.backoff(steps);
  }

  @GetMapping("/take-while")
  public List<Integer> takeWhile(@RequestParam(defaultValue = "5") int bound) {
    return service.takeWhileBelow(bound);
  }

  @GetMapping("/drop-while")
  public List<Integer> dropWhile(@RequestParam(defaultValue = "5") int bound) {
    return service.dropWhileBelow(bound);
  }

  @GetMapping("/tokens")
  public List<String> tokens(@RequestParam(defaultValue = "5") int n) {
    return service.tokens(n);
  }
}
