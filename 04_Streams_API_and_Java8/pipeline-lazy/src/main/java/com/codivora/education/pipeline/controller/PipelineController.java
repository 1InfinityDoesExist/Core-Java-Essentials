package com.codivora.education.pipeline.controller;

import com.codivora.education.pipeline.dto.LazyTraceResponse;
import com.codivora.education.pipeline.dto.RevenueResponse;
import com.codivora.education.pipeline.service.PipelineService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pipeline")
public class PipelineController {
  private final PipelineService service;

  public PipelineController(PipelineService service) {
    this.service = service;
  }

  @GetMapping("/lazy-trace")
  public LazyTraceResponse lazyTrace() {
    return service.lazyTrace();
  }

  @GetMapping("/stateful-trace")
  public LazyTraceResponse statefulTrace() {
    return service.statefulTrace();
  }

  @GetMapping("/revenue")
  public RevenueResponse revenue(@RequestParam String category) {
    return service.revenue(category);
  }
}
