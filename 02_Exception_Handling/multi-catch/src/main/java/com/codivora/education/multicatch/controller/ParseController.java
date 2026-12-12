package com.codivora.education.multicatch.controller;

import com.codivora.education.multicatch.dto.ParseResponse;
import com.codivora.education.multicatch.service.ParseService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ParseController {
  private final ParseService service;

  public ParseController(ParseService service) {
    this.service = service;
  }

  @GetMapping("/parse")
  public ParseResponse parse(@RequestParam(defaultValue = "number") String kind) {
    return service.process(kind);
  }
}
