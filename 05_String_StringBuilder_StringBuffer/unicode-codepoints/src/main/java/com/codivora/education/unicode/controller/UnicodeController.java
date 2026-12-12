package com.codivora.education.unicode.controller;

import com.codivora.education.unicode.dto.UnicodeResponse;
import com.codivora.education.unicode.service.UnicodeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/unicode")
public class UnicodeController {
  private final UnicodeService service;

  public UnicodeController(UnicodeService service) {
    this.service = service;
  }

  @GetMapping("/inspect")
  public UnicodeResponse inspect() {
    return service.inspect();
  }
}
