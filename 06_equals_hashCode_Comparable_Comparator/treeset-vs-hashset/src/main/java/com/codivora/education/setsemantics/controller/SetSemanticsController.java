package com.codivora.education.setsemantics.controller;

import com.codivora.education.setsemantics.dto.SetSemanticsResponse;
import com.codivora.education.setsemantics.service.SetSemanticsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/set-semantics")
public class SetSemanticsController {
  private final SetSemanticsService service;

  public SetSemanticsController(SetSemanticsService service) {
    this.service = service;
  }

  @GetMapping("/demo")
  public SetSemanticsResponse demo() {
    return service.demonstrate();
  }
}
