package com.codivora.education.primitives.controller;

import com.codivora.education.primitives.dto.StatsResponse;
import com.codivora.education.primitives.service.PrimitiveStreamsService;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/primitives")
public class PrimitiveStreamsController {
  private final PrimitiveStreamsService service;

  public PrimitiveStreamsController(PrimitiveStreamsService service) {
    this.service = service;
  }

  @GetMapping("/range-sum")
  public Map<String, Long> rangeSum(@RequestParam int n) {
    return Map.of("sum", service.rangeSum(n));
  }

  @GetMapping("/stats")
  public StatsResponse stats() {
    return service.readingStats();
  }

  @GetMapping("/average")
  public Map<String, Double> average() {
    return Map.of("average", service.readingAverage());
  }

  @GetMapping("/max-temperature")
  public Map<String, Double> maxTemperature() {
    return Map.of("maxTemperature", service.maxTemperature());
  }

  @GetMapping("/boxed")
  public List<Integer> boxed(@RequestParam int n) {
    return service.boxed(n);
  }

  @GetMapping("/factorial")
  public Map<String, Long> factorial(@RequestParam int n) {
    return Map.of("factorial", service.factorial(n));
  }
}
