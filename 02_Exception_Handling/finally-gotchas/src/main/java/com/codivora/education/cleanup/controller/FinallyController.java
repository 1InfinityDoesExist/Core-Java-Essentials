package com.codivora.education.cleanup.controller;

import com.codivora.education.cleanup.dto.AlwaysRunsResponse;
import com.codivora.education.cleanup.dto.ReturnOverrideResponse;
import com.codivora.education.cleanup.dto.ThrowMasksResponse;
import com.codivora.education.cleanup.service.FinallyService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/finally")
public class FinallyController {
  private final FinallyService service;

  public FinallyController(FinallyService service) {
    this.service = service;
  }

  @GetMapping("/return-override")
  public ReturnOverrideResponse returnOverride() {
    return service.returnOverride();
  }

  @GetMapping("/throw-masks")
  public ThrowMasksResponse throwMasks() {
    return service.throwMasks();
  }

  @GetMapping("/always-runs")
  public AlwaysRunsResponse alwaysRuns() {
    return service.alwaysRuns();
  }
}
