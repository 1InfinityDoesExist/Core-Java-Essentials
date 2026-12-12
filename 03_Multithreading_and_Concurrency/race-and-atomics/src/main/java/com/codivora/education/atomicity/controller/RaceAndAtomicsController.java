package com.codivora.education.atomicity.controller;

import com.codivora.education.atomicity.dto.AbaResponse;
import com.codivora.education.atomicity.dto.CasLoopRequest;
import com.codivora.education.atomicity.dto.CasLoopResponse;
import com.codivora.education.atomicity.dto.RaceRequest;
import com.codivora.education.atomicity.dto.RaceResponse;
import com.codivora.education.atomicity.service.RaceAndAtomicsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RaceAndAtomicsController {
  private final RaceAndAtomicsService service;

  public RaceAndAtomicsController(RaceAndAtomicsService service) {
    this.service = service;
  }

  @PostMapping("/race/unsafe")
  public RaceResponse unsafe(@RequestBody RaceRequest request) {
    return service.unsafe(request);
  }

  @PostMapping("/race/volatile")
  public RaceResponse withVolatile(@RequestBody RaceRequest request) {
    return service.withVolatile(request);
  }

  @PostMapping("/race/synchronized")
  public RaceResponse withSynchronized(@RequestBody RaceRequest request) {
    return service.withSynchronized(request);
  }

  @PostMapping("/race/atomic")
  public RaceResponse withAtomic(@RequestBody RaceRequest request) {
    return service.withAtomic(request);
  }

  @PostMapping("/race/longadder")
  public RaceResponse withLongAdder(@RequestBody RaceRequest request) {
    return service.withLongAdder(request);
  }

  @PostMapping("/atomics/cas-loop")
  public CasLoopResponse casLoop(@RequestBody CasLoopRequest request) {
    return service.casLoop(request);
  }

  @GetMapping("/atomics/aba")
  public AbaResponse aba() {
    return service.aba();
  }
}
