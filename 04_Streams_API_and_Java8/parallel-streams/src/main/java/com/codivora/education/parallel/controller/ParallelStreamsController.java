package com.codivora.education.parallel.controller;

import com.codivora.education.parallel.dto.OrderingResponse;
import com.codivora.education.parallel.dto.PrimeResponse;
import com.codivora.education.parallel.dto.UnsafeResponse;
import com.codivora.education.parallel.service.ParallelStreamsService;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/parallel")
public class ParallelStreamsController {
  private final ParallelStreamsService service;

  public ParallelStreamsController(ParallelStreamsService service) {
    this.service = service;
  }

  @GetMapping("/prime-count")
  public PrimeResponse primeCount(@RequestParam(defaultValue = "1000000") int limit) {
    return service.primeCount(limit);
  }

  @GetMapping("/unsafe")
  public UnsafeResponse unsafe(@RequestParam(defaultValue = "500000") int limit) {
    return service.unsafeAccumulation(limit);
  }

  @GetMapping("/ordering")
  public OrderingResponse ordering() {
    return service.ordering();
  }

  @GetMapping("/sum")
  public Map<String, Long> sum(@RequestParam(defaultValue = "1000000") int limit) {
    return Map.of("sum", service.parallelSum(limit));
  }
}
