package com.codivora.education.executors.controller;

import com.codivora.education.executors.dto.FillOrderResponse;
import com.codivora.education.executors.dto.PipelineResponse;
import com.codivora.education.executors.dto.SquareRequest;
import com.codivora.education.executors.dto.SquareResponse;
import com.codivora.education.executors.service.ExecutorsFuturesService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ExecutorsFuturesController {
  private final ExecutorsFuturesService service;

  public ExecutorsFuturesController(ExecutorsFuturesService service) {
    this.service = service;
  }

  @PostMapping("/executor/submit")
  public SquareResponse submit(@RequestBody SquareRequest request) {
    return service.square(request);
  }

  @GetMapping("/completable-future/pipeline")
  public PipelineResponse pipeline() {
    return service.pipeline();
  }

  @GetMapping("/pool/fill-order")
  public FillOrderResponse fillOrder() {
    return service.fillOrder();
  }
}
