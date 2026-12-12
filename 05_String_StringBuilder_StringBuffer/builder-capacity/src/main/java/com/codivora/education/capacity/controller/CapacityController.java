package com.codivora.education.capacity.controller;

import com.codivora.education.capacity.dto.GrowthResponse;
import com.codivora.education.capacity.service.CapacityService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/capacity")
public class CapacityController {
  private final CapacityService service;

  public CapacityController(CapacityService service) {
    this.service = service;
  }

  @GetMapping("/growth")
  public GrowthResponse growth(@RequestParam(defaultValue = "100") int chars) {
    return service.growth(chars);
  }

  @GetMapping("/presized")
  public GrowthResponse presized(
      @RequestParam(defaultValue = "1000") int capacity,
      @RequestParam(defaultValue = "1000") int chars) {
    return service.presized(capacity, chars);
  }
}
