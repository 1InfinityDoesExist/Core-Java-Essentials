package com.codivora.education.combinators.controller;

import com.codivora.education.combinators.service.CombinatorsService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/comparators")
public class CombinatorsController {
  private final CombinatorsService service;

  public CombinatorsController(CombinatorsService service) {
    this.service = service;
  }

  @GetMapping("/multi-key")
  public List<String> multiKey() {
    return service.byDepartmentThenSalaryThenName();
  }

  @GetMapping("/salary-desc")
  public List<String> salaryDesc() {
    return service.bySalaryDescending();
  }

  @GetMapping("/by-name")
  public List<String> byName() {
    return service.byNameNaturally();
  }
}
