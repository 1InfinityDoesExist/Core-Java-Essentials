package com.codivora.education.locks.domain;

public final class Bank {
  private long balanceA;
  private long balanceB;

  public Bank(long balanceA, long balanceB) {
    this.balanceA = balanceA;
    this.balanceB = balanceB;
  }

  public synchronized void transferAtoB(long amount) {
    balanceA -= amount;
    balanceB += amount;
  }

  public synchronized long total() {
    return balanceA + balanceB;
  }
}
