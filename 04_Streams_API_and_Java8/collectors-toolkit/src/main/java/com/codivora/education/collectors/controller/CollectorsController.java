package com.codivora.education.collectors.controller;

import com.codivora.education.collectors.dto.SummaryResponse;
import com.codivora.education.collectors.service.CollectorsService;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/analytics")
public class CollectorsController {
  private final CollectorsService service;

  public CollectorsController(CollectorsService service) {
    this.service = service;
  }

  @GetMapping("/by-category")
  public Map<String, BigDecimal> byCategory() {
    return service.totalByCategory();
  }

  @GetMapping("/partition")
  public Map<Boolean, List<String>> partition(@RequestParam BigDecimal threshold) {
    return service.partitionByAmount(threshold);
  }

  @GetMapping("/product-index")
  public Map<String, BigDecimal> productIndex() {
    return service.productIndex();
  }

  @GetMapping("/region-counts")
  public Map<String, Long> regionCounts() {
    return service.countByRegion();
  }

  @GetMapping("/catalog-line")
  public String catalogLine() {
    return service.catalogLine();
  }

  @GetMapping("/avg-by-category")
  public Map<String, Double> averageByCategory() {
    return service.averageByCategory();
  }

  @GetMapping("/quantity-summary")
  public SummaryResponse quantitySummary() {
    return service.quantitySummary();
  }
}
