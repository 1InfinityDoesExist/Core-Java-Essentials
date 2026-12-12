package com.codivora.education.deadlock.controller;

import com.codivora.education.deadlock.dto.DeadlockResponse;
import com.codivora.education.deadlock.dto.FixedResponse;
import com.codivora.education.deadlock.service.DeadlockService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/deadlock")
public class DeadlockController {
  private final DeadlockService service;

  public DeadlockController(DeadlockService service) {
    this.service = service;
  }

  @PostMapping("/demo")
  public DeadlockResponse demo() {
    return service.demo();
  }

  @PostMapping("/fixed")
  public FixedResponse fixed() {
    return service.fixed();
  }
}
