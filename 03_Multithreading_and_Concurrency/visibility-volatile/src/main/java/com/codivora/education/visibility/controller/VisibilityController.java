package com.codivora.education.visibility.controller;

import com.codivora.education.visibility.dto.VisibilityResponse;
import com.codivora.education.visibility.service.VisibilityService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/visibility")
public class VisibilityController {
  private final VisibilityService service;

  public VisibilityController(VisibilityService service) {
    this.service = service;
  }

  @GetMapping("/plain-flag")
  public VisibilityResponse plainFlag() {
    return service.plainFlag();
  }

  @GetMapping("/volatile-flag")
  public VisibilityResponse volatileFlag() {
    return service.volatileFlag();
  }
}
