package com.codivora.education.coordinators.controller;

import com.codivora.education.coordinators.dto.LatchRequest;
import com.codivora.education.coordinators.dto.LatchResponse;
import com.codivora.education.coordinators.dto.SemaphoreRequest;
import com.codivora.education.coordinators.dto.SemaphoreResponse;
import com.codivora.education.coordinators.service.CoordinatorsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CoordinatorsController {
  private final CoordinatorsService service;

  public CoordinatorsController(CoordinatorsService service) {
    this.service = service;
  }

  @PostMapping("/latch/await-all")
  public LatchResponse awaitAll(@RequestBody LatchRequest request) {
    return service.awaitAll(request);
  }

  @PostMapping("/semaphore/permits")
  public SemaphoreResponse permits(@RequestBody SemaphoreRequest request) {
    return service.permits(request);
  }
}
