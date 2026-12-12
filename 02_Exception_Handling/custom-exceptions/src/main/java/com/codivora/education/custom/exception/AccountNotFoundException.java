package com.codivora.education.custom.exception;

public class AccountNotFoundException extends RuntimeException {
  private static final long serialVersionUID = 1L;
  private final String accountId;

  public AccountNotFoundException(String accountId) {
    super("no account found with id " + accountId);
    this.accountId = accountId;
  }

  public String getAccountId() {
    return accountId;
  }
}
