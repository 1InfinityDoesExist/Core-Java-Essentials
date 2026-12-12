package com.codivora.education.contract.controller;

import com.codivora.education.contract.dto.ContractResponse;
import com.codivora.education.contract.service.ContractService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/contract")
public class ContractController {
  private final ContractService service;

  public ContractController(ContractService service) {
    this.service = service;
  }

  @GetMapping("/demo")
  public ContractResponse demo() {
    return service.demonstrate();
  }
}
