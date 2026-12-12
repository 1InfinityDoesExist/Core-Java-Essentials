package com.codivora.education.custom.exception;

import java.math.BigDecimal;

public class InsufficientFundsException extends RuntimeException {
  private static final long serialVersionUID = 1L;
  private final String accountId;
  private final BigDecimal requested;
  private final BigDecimal available;

  public InsufficientFundsException(String accountId, BigDecimal requested, BigDecimal available) {
    super("account " + accountId + " has " + available + " but " + requested + " was requested");
    this.accountId = accountId;
    this.requested = requested;
    this.available = available;
  }

  public String getAccountId() {
    return accountId;
  }

  public BigDecimal getRequested() {
    return requested;
  }

  public BigDecimal getAvailable() {
    return available;
  }
}
