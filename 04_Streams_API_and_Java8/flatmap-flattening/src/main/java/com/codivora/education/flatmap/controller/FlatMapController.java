package com.codivora.education.flatmap.controller;

import com.codivora.education.flatmap.service.FlatMapService;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/flatmap")
public class FlatMapController {
  private final FlatMapService service;

  public FlatMapController(FlatMapService service) {
    this.service = service;
  }

  @GetMapping("/all-items")
  public List<String> allItems() {
    return service.allItems();
  }

  @GetMapping("/distinct-skus")
  public List<String> distinctSkus() {
    return service.distinctSkus();
  }

  @GetMapping("/total-units")
  public Map<String, Integer> totalUnits() {
    return Map.of("totalUnits", service.totalUnits());
  }

  @GetMapping("/flatten-tags")
  public List<String> flattenTags() {
    return service.flattenTags();
  }

  @GetMapping("/expand")
  public List<String> expand() {
    return service.expandToPicks();
  }
}
