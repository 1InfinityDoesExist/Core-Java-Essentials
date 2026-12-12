package com.codivora.education.locks.controller;

import com.codivora.education.locks.dto.ReentrancyResponse;
import com.codivora.education.locks.dto.SynchronizedTransferResponse;
import com.codivora.education.locks.dto.TransferLoadRequest;
import com.codivora.education.locks.dto.TryLockResponse;
import com.codivora.education.locks.service.SynchronizedLocksService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/locks")
public class SynchronizedLocksController {
  private final SynchronizedLocksService service;

  public SynchronizedLocksController(SynchronizedLocksService service) {
    this.service = service;
  }

  @PostMapping("/synchronized/transfer")
  public SynchronizedTransferResponse synchronizedTransfer(
      @RequestBody TransferLoadRequest request) {
    return service.synchronizedTransfer(request);
  }

  @GetMapping("/reentrant/try-lock")
  public TryLockResponse tryLock() {
    return service.tryLock();
  }

  @GetMapping("/reentrant/reentrancy")
  public ReentrancyResponse reentrancy() {
    return service.reentrancy();
  }
}
