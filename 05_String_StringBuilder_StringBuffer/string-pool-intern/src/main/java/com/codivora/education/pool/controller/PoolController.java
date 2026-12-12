package com.codivora.education.pool.controller;

import com.codivora.education.pool.dto.PoolResponse;
import com.codivora.education.pool.service.PoolService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pool")
public class PoolController {
  private final PoolService service;

  public PoolController(PoolService service) {
    this.service = service;
  }

  @GetMapping("/identity")
  public PoolResponse identity() {
    return service.referenceIdentity();
  }
}
