package com.codivora.education.broken.controller;

import com.codivora.education.broken.dto.BrokenEqualsResponse;
import com.codivora.education.broken.service.BrokenEqualsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/broken-equals")
public class BrokenEqualsController {
  private final BrokenEqualsService service;

  public BrokenEqualsController(BrokenEqualsService service) {
    this.service = service;
  }

  @GetMapping("/demo")
  public BrokenEqualsResponse demo() {
    return service.demonstrate();
  }
}
