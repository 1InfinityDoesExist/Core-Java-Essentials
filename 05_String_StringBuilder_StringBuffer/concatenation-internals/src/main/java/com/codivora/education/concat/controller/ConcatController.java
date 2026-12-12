package com.codivora.education.concat.controller;

import com.codivora.education.concat.dto.ConcatResponse;
import com.codivora.education.concat.service.ConcatService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/concat")
public class ConcatController {
  private final ConcatService service;

  public ConcatController(ConcatService service) {
    this.service = service;
  }

  @GetMapping("/compare")
  public ConcatResponse compare(@RequestParam(defaultValue = "40000") int iterations) {
    return service.compare(iterations);
  }
}
