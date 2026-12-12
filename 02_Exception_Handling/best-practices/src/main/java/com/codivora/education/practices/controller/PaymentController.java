package com.codivora.education.practices.controller;

import com.codivora.education.practices.dto.LoggingResponse;
import com.codivora.education.practices.dto.SurfacedResponse;
import com.codivora.education.practices.dto.SwallowedResponse;
import com.codivora.education.practices.service.PaymentService;
import java.math.BigDecimal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PaymentController {
  private final PaymentService service;

  public PaymentController(PaymentService service) {
    this.service = service;
  }

  @GetMapping("/process/swallowed")
  public SwallowedResponse swallowed() {
    return service.swallowed();
  }

  @GetMapping("/process/surfaced")
  public SurfacedResponse surfaced(@RequestParam(defaultValue = "100.00") BigDecimal amount) {
    return service.surfaced(amount);
  }

  @GetMapping("/logging/anti-pattern")
  public LoggingResponse doubleLogging() {
    return service.doubleLogging();
  }

  @GetMapping("/logging/correct")
  public LoggingResponse singleLogging() {
    return service.singleLogging();
  }
}
