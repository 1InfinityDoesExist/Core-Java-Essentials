package com.codivora.education.collectors.service;

import com.codivora.education.collectors.domain.Sale;
import com.codivora.education.collectors.dto.SummaryResponse;
import java.math.BigDecimal;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class CollectorsService {
  private static final List<Sale> SALES =
      List.of(
          new Sale("Mechanical Keyboard", "peripherals", "north", new BigDecimal("5999"), 3),
          new Sale("USB-C Hub", "peripherals", "south", new BigDecimal("2499"), 5),
          new Sale("4K Monitor", "displays", "north", new BigDecimal("28999"), 1),
          new Sale("Laptop Stand", "accessories", "west", new BigDecimal("1799"), 4),
          new Sale("Webcam 1080p", "peripherals", "south", new BigDecimal("3299"), 2),
          new Sale("Standing Desk", "furniture", "north", new BigDecimal("18999"), 1),
          new Sale("Ultrawide Monitor", "displays", "west", new BigDecimal("41999"), 1));

  public Map<String, BigDecimal> totalByCategory() {
    return SALES.stream()
        .collect(
            Collectors.groupingBy(
                Sale::category,
                Collectors.reducing(BigDecimal.ZERO, Sale::amount, BigDecimal::add)));
  }

  public Map<Boolean, List<String>> partitionByAmount(BigDecimal threshold) {
    if (threshold == null || threshold.signum() < 0) {
      throw new IllegalArgumentException("threshold must not be negative");
    }
    return SALES.stream()
        .collect(
            Collectors.partitioningBy(
                sale -> sale.amount().compareTo(threshold) >= 0,
                Collectors.mapping(Sale::product, Collectors.toList())));
  }

  public Map<String, BigDecimal> productIndex() {
    return SALES.stream().collect(Collectors.toMap(Sale::product, Sale::amount));
  }

  public Map<String, Long> countByRegion() {
    return SALES.stream().collect(Collectors.groupingBy(Sale::region, Collectors.counting()));
  }

  public String catalogLine() {
    return SALES.stream().map(Sale::product).collect(Collectors.joining(", ", "[", "]"));
  }

  public Map<String, Double> averageByCategory() {
    return SALES.stream()
        .collect(
            Collectors.groupingBy(
                Sale::category, Collectors.averagingDouble(sale -> sale.amount().doubleValue())));
  }

  public SummaryResponse quantitySummary() {
    IntSummaryStatistics stats = SALES.stream().collect(Collectors.summarizingInt(Sale::quantity));
    return new SummaryResponse(
        stats.getCount(), stats.getMin(), stats.getMax(), stats.getSum(), stats.getAverage());
  }
}
