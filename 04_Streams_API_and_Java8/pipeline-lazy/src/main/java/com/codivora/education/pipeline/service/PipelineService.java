package com.codivora.education.pipeline.service;

import com.codivora.education.pipeline.domain.Product;
import com.codivora.education.pipeline.dto.LazyTraceResponse;
import com.codivora.education.pipeline.dto.RevenueResponse;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class PipelineService {
  private static final List<Product> CATALOG =
      List.of(
          new Product("Mechanical Keyboard", "peripherals", new BigDecimal("5999"), 120),
          new Product("USB-C Hub", "peripherals", new BigDecimal("2499"), 300),
          new Product("4K Monitor", "displays", new BigDecimal("28999"), 45),
          new Product("Laptop Stand", "accessories", new BigDecimal("1799"), 210),
          new Product("Webcam 1080p", "peripherals", new BigDecimal("3299"), 90),
          new Product("Standing Desk", "furniture", new BigDecimal("18999"), 30));

  public LazyTraceResponse lazyTrace() {
    List<String> steps = new ArrayList<>();
    Optional<String> firstPeripheral =
        CATALOG.stream()
            .peek(product -> steps.add("source pulls " + product.name()))
            .filter(product -> product.category().equals("peripherals"))
            .peek(product -> steps.add("passed filter " + product.name()))
            .map(Product::name)
            .peek(name -> steps.add("mapped " + name))
            .findFirst();
    steps.add("terminal findFirst returned " + firstPeripheral.orElse("none"));
    return new LazyTraceResponse(firstPeripheral.orElse("none"), steps);
  }

  public LazyTraceResponse statefulTrace() {
    List<String> steps = new ArrayList<>();
    List<String> cheapestTwo =
        CATALOG.stream()
            .peek(product -> steps.add("enters pipeline " + product.name()))
            .sorted(Comparator.comparing(Product::price))
            .peek(product -> steps.add("leaves sort barrier " + product.name()))
            .map(Product::name)
            .limit(2)
            .toList();
    return new LazyTraceResponse(String.join(", ", cheapestTwo), steps);
  }

  public RevenueResponse revenue(String category) {
    if (category == null || category.isBlank()) {
      throw new IllegalArgumentException("category must not be blank");
    }
    List<Product> inCategory =
        CATALOG.stream().filter(product -> product.category().equals(category)).toList();
    BigDecimal total =
        inCategory.stream()
            .map(product -> product.price().multiply(BigDecimal.valueOf(product.unitsSold())))
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    return new RevenueResponse(category, inCategory.size(), total);
  }
}
