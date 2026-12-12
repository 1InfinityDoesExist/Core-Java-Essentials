package com.codivora.education.optionalapi.controller;

import com.codivora.education.optionalapi.domain.User;
import com.codivora.education.optionalapi.dto.OrElseResponse;
import com.codivora.education.optionalapi.service.OptionalApiService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/optional")
public class OptionalApiController {
  private final OptionalApiService service;

  public OptionalApiController(OptionalApiService service) {
    this.service = service;
  }

  @GetMapping("/email/{id}")
  public Map<String, String> email(@PathVariable String id) {
    return Map.of("email", service.email(id));
  }

  @GetMapping("/orelse/{id}")
  public OrElseResponse orElse(@PathVariable String id) {
    return service.orElseVsOrElseGet(id);
  }

  @GetMapping("/corporate/{id}")
  public Map<String, String> corporate(@PathVariable String id) {
    return Map.of("email", service.corporateEmail(id));
  }

  @GetMapping("/require/{id}")
  public User require(@PathVariable String id) {
    return service.require(id);
  }
}
