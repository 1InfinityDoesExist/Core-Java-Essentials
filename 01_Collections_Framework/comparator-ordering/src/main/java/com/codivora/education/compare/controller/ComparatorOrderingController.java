package com.codivora.education.compare.controller;

import com.codivora.education.compare.dto.OverflowTrapResponse;
import com.codivora.education.compare.dto.SortedEmployeesResponse;
import com.codivora.education.compare.service.ComparatorOrderingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/sort")
public class ComparatorOrderingController {
  private final ComparatorOrderingService service;

  public ComparatorOrderingController(ComparatorOrderingService service) {
    this.service = service;
  }

  @GetMapping("/employees")
  public SortedEmployeesResponse employees(
      @RequestParam(defaultValue = "department-then-salary") String by) {
    return service.sort(by);
  }

  @GetMapping("/overflow-trap")
  public OverflowTrapResponse overflowTrap() {
    return service.overflowTrap();
  }
}
