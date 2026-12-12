package com.codivora.education.concurrent.controller;

import com.codivora.education.concurrent.dto.LostUpdatesRequest;
import com.codivora.education.concurrent.dto.LostUpdatesResponse;
import com.codivora.education.concurrent.dto.NullKeyResponse;
import com.codivora.education.concurrent.dto.UnmodifiableResponse;
import com.codivora.education.concurrent.service.ConcurrentCollectionsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/concurrent")
public class ConcurrentCollectionsController {
  private final ConcurrentCollectionsService service;

  public ConcurrentCollectionsController(ConcurrentCollectionsService service) {
    this.service = service;
  }

  @PostMapping("/lost-updates")
  public LostUpdatesResponse lostUpdates(@RequestBody LostUpdatesRequest request) {
    return service.lostUpdates(request);
  }

  @GetMapping("/null-keys")
  public NullKeyResponse nullKeys() {
    return service.nullKeys();
  }

  @GetMapping("/unmodifiable")
  public UnmodifiableResponse unmodifiable() {
    return service.unmodifiable();
  }
}
