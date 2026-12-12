package com.codivora.education.threads.controller;

import com.codivora.education.threads.dto.CallableResponse;
import com.codivora.education.threads.dto.LifecycleResponse;
import com.codivora.education.threads.dto.RunVsStartResponse;
import com.codivora.education.threads.service.ThreadBasicsService;
import java.util.concurrent.ExecutionException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/threads")
public class ThreadBasicsController {
  private final ThreadBasicsService service;

  public ThreadBasicsController(ThreadBasicsService service) {
    this.service = service;
  }

  @GetMapping("/run-vs-start")
  public RunVsStartResponse runVsStart() {
    return service.runVsStart();
  }

  @GetMapping("/callable")
  public CallableResponse callable(@RequestParam(defaultValue = "9") int input)
      throws InterruptedException, ExecutionException {
    return service.callable(input);
  }

  @GetMapping("/lifecycle")
  public LifecycleResponse lifecycle() {
    return service.lifecycle();
  }
}
