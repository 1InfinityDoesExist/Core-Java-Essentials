package com.codivora.education.waitnotify.controller;

import com.codivora.education.waitnotify.dto.ConsumeResponse;
import com.codivora.education.waitnotify.dto.ProduceRequest;
import com.codivora.education.waitnotify.service.WaitNotifyService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/producer-consumer")
public class WaitNotifyController {
  private final WaitNotifyService service;

  public WaitNotifyController(WaitNotifyService service) {
    this.service = service;
  }

  @PostMapping("/wait-notify")
  public ConsumeResponse waitNotify(@RequestBody ProduceRequest request) {
    return service.waitNotify(request);
  }

  @PostMapping("/blocking-queue")
  public ConsumeResponse blockingQueue(@RequestBody ProduceRequest request) {
    return service.blockingQueue(request);
  }
}
