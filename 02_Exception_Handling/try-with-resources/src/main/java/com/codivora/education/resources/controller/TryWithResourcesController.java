package com.codivora.education.resources.controller;

import com.codivora.education.resources.dto.CloseOrderResponse;
import com.codivora.education.resources.dto.MaskingResponse;
import com.codivora.education.resources.dto.SuppressedResponse;
import com.codivora.education.resources.service.TryWithResourcesService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/resources")
public class TryWithResourcesController {
  private final TryWithResourcesService service;

  public TryWithResourcesController(TryWithResourcesService service) {
    this.service = service;
  }

  @GetMapping("/close-order")
  public CloseOrderResponse closeOrder() {
    return service.closeOrder();
  }

  @GetMapping("/suppressed")
  public SuppressedResponse suppressed() {
    return service.suppressed();
  }

  @GetMapping("/old-finally-masking")
  public MaskingResponse oldFinallyMasking() {
    return service.oldFinallyMasking();
  }
}
