package com.codivora.education.translation.controller;

import com.codivora.education.translation.domain.Order;
import com.codivora.education.translation.service.OrderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {
  private final OrderService service;

  public OrderController(OrderService service) {
    this.service = service;
  }

  @GetMapping("/{id}")
  public Order load(
      @PathVariable String id, @RequestParam(defaultValue = "false") boolean dropCause) {
    return service.load(id, dropCause);
  }
}
