package com.codivora.education.overflow.controller;

import com.codivora.education.overflow.dto.OverflowResponse;
import com.codivora.education.overflow.service.OverflowService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/overflow")
public class OverflowController {
  private final OverflowService service;

  public OverflowController(OverflowService service) {
    this.service = service;
  }

  @GetMapping("/demo")
  public OverflowResponse demo() {
    return service.demonstrate();
  }
}
