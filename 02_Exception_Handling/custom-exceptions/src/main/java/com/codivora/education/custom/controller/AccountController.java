package com.codivora.education.custom.controller;

import com.codivora.education.custom.domain.Account;
import com.codivora.education.custom.dto.TransferRequest;
import com.codivora.education.custom.dto.TransferResponse;
import com.codivora.education.custom.service.AccountService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/accounts")
public class AccountController {
  private final AccountService service;

  public AccountController(AccountService service) {
    this.service = service;
  }

  @PostMapping("/transfer")
  public TransferResponse transfer(@RequestBody TransferRequest request) {
    return service.transfer(request);
  }

  @GetMapping("/{id}")
  public Account get(@PathVariable String id) {
    return service.get(id);
  }
}
