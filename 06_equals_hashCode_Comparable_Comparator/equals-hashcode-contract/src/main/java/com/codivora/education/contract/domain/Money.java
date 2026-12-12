package com.codivora.education.contract.domain;

import java.util.Objects;

public final class Money {
  private final String currency;
  private final long minorUnits;

  public Money(String currency, long minorUnits) {
    this.currency = Objects.requireNonNull(currency, "currency");
    this.minorUnits = minorUnits;
  }

  public String currency() {
    return currency;
  }

  public long minorUnits() {
    return minorUnits;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) {
      return true;
    }
    if (!(other instanceof Money money)) {
      return false;
    }
    return minorUnits == money.minorUnits && currency.equals(money.currency);
  }

  @Override
  public int hashCode() {
    return Objects.hash(currency, minorUnits);
  }

  @Override
  public String toString() {
    return currency + " " + minorUnits;
  }
}
