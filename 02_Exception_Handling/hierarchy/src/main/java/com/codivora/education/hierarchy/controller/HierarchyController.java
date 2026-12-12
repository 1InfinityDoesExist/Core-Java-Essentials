package com.codivora.education.hierarchy.controller;

import com.codivora.education.hierarchy.dto.ClassificationResponse;
import com.codivora.education.hierarchy.dto.DecisionRequest;
import com.codivora.education.hierarchy.dto.DecisionResponse;
import com.codivora.education.hierarchy.dto.TreeResponse;
import com.codivora.education.hierarchy.service.HierarchyService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hierarchy")
public class HierarchyController {
  private final HierarchyService service;

  public HierarchyController(HierarchyService service) {
    this.service = service;
  }

  @GetMapping("/classify")
  public ClassificationResponse classify(@RequestParam(defaultValue = "IOException") String type) {
    return service.classify(type);
  }

  @PostMapping("/decide")
  public DecisionResponse decide(@RequestBody DecisionRequest request) {
    return service.decide(request);
  }

  @GetMapping("/tree")
  public TreeResponse tree() {
    return service.tree();
  }
}
