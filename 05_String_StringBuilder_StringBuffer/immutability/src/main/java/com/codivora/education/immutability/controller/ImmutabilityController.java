package com.codivora.education.immutability.controller;

import com.codivora.education.immutability.dto.ImmutabilityResponse;
import com.codivora.education.immutability.service.ImmutabilityService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/immutability")
public class ImmutabilityController {
  private final ImmutabilityService service;

  public ImmutabilityController(ImmutabilityService service) {
    this.service = service;
  }

  @GetMapping("/demo")
  public ImmutabilityResponse demo() {
    return service.mutateAttempts();
  }
}
