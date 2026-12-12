package com.codivora.education.records.controller;

import com.codivora.education.records.dto.RecordsResponse;
import com.codivora.education.records.service.RecordsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/records")
public class RecordsController {
  private final RecordsService service;

  public RecordsController(RecordsService service) {
    this.service = service;
  }

  @GetMapping("/demo")
  public RecordsResponse demo() {
    return service.demonstrate();
  }
}
