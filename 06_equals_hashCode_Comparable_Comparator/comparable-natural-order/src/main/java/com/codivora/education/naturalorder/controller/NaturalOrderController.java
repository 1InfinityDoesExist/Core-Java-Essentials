package com.codivora.education.naturalorder.controller;

import com.codivora.education.naturalorder.dto.OrderingResponse;
import com.codivora.education.naturalorder.service.NaturalOrderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/natural-order")
public class NaturalOrderController {
  private final NaturalOrderService service;

  public NaturalOrderController(NaturalOrderService service) {
    this.service = service;
  }

  @GetMapping("/demo")
  public OrderingResponse demo() {
    return service.demonstrate();
  }
}
