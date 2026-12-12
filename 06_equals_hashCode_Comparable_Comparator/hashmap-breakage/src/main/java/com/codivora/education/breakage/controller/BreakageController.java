package com.codivora.education.breakage.controller;

import com.codivora.education.breakage.dto.BreakageResponse;
import com.codivora.education.breakage.service.BreakageService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/breakage")
public class BreakageController {
  private final BreakageService service;

  public BreakageController(BreakageService service) {
    this.service = service;
  }

  @GetMapping("/demo")
  public BreakageResponse demo() {
    return service.demonstrate();
  }
}
