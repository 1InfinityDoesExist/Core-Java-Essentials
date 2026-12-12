package com.codivora.education.iterator.controller;

import com.codivora.education.iterator.dto.CmeResponse;
import com.codivora.education.iterator.dto.FixResponse;
import com.codivora.education.iterator.service.FailFastIteratorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/iterator")
public class FailFastIteratorController {
  private final FailFastIteratorService service;

  public FailFastIteratorController(FailFastIteratorService service) {
    this.service = service;
  }

  @GetMapping("/cme")
  public CmeResponse cme() {
    return service.triggerConcurrentModification();
  }

  @GetMapping("/fix/iterator-remove")
  public FixResponse iteratorRemove() {
    return service.fixWithIteratorRemove();
  }

  @GetMapping("/fix/remove-if")
  public FixResponse removeIf() {
    return service.fixWithRemoveIf();
  }

  @GetMapping("/fix/copy-on-write")
  public FixResponse copyOnWrite() {
    return service.fixWithCopyOnWrite();
  }
}
