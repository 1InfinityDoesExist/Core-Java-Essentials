package com.codivora.education.buffer.controller;

import com.codivora.education.buffer.dto.PerfResponse;
import com.codivora.education.buffer.dto.ThreadSafetyResponse;
import com.codivora.education.buffer.service.BuilderVsBufferService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/builders")
public class BuilderVsBufferController {
  private final BuilderVsBufferService service;

  public BuilderVsBufferController(BuilderVsBufferService service) {
    this.service = service;
  }

  @GetMapping("/thread-safety")
  public ThreadSafetyResponse threadSafety(
      @RequestParam(defaultValue = "8") int threads,
      @RequestParam(defaultValue = "50000") int appendsPerThread) {
    return service.threadSafety(threads, appendsPerThread);
  }

  @GetMapping("/perf")
  public PerfResponse perf(@RequestParam(defaultValue = "5000000") int appends) {
    return service.singleThreadedPerf(appends);
  }
}
