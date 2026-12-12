package com.codivora.education.custom.service;

import com.codivora.education.custom.domain.Account;
import com.codivora.education.custom.dto.TransferRequest;
import com.codivora.education.custom.dto.TransferResponse;
import com.codivora.education.custom.exception.AccountNotFoundException;
import com.codivora.education.custom.exception.InsufficientFundsException;
import java.math.BigDecimal;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Service;

@Service
public class AccountService {
  private final Map<String, Account> accounts = new ConcurrentHashMap<>();

  public AccountService() {
    accounts.put("ACC-1", new Account("ACC-1", "Ananya", new BigDecimal("5000.00")));
    accounts.put("ACC-2", new Account("ACC-2", "Rohit", new BigDecimal("1000.00")));
  }

  public TransferResponse transfer(TransferRequest request) {
    if (request.amount() == null || request.amount().signum() <= 0) {
      throw new IllegalArgumentException("amount must be greater than zero");
    }
    Account from = require(request.from());
    Account to = require(request.to());
    if (from.balance().compareTo(request.amount()) < 0) {
      throw new InsufficientFundsException(from.id(), request.amount(), from.balance());
    }
    from.withdraw(request.amount());
    to.deposit(request.amount());
    return new TransferResponse(from.id(), to.id(), request.amount(), from.balance(), to.balance());
  }

  public Account get(String id) {
    return require(id);
  }

  private Account require(String id) {
    Account account = accounts.get(id);
    if (account == null) {
      throw new AccountNotFoundException(id);
    }
    return account;
  }
}
