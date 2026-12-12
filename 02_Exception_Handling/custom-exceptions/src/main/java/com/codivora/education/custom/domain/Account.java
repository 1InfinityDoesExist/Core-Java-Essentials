package com.codivora.education.custom.domain;

import java.math.BigDecimal;

public final class Account {
  private final String id;
  private final String owner;
  private BigDecimal balance;

  public Account(String id, String owner, BigDecimal balance) {
    this.id = id;
    this.owner = owner;
    this.balance = balance;
  }

  public void deposit(BigDecimal amount) {
    balance = balance.add(amount);
  }

  public void withdraw(BigDecimal amount) {
    balance = balance.subtract(amount);
  }

  public String id() {
    return id;
  }

  public String owner() {
    return owner;
  }

  public BigDecimal balance() {
    return balance;
  }
}
