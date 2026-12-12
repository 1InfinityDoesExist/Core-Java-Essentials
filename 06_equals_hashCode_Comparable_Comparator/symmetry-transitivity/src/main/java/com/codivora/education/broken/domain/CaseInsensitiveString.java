package com.codivora.education.broken.domain;

public final class CaseInsensitiveString {
  private final String value;

  public CaseInsensitiveString(String value) {
    this.value = value;
  }

  @Override
  public boolean equals(Object other) {
    if (other instanceof CaseInsensitiveString caseInsensitive) {
      return value.equalsIgnoreCase(caseInsensitive.value);
    }
    if (other instanceof String plain) {
      return value.equalsIgnoreCase(plain);
    }
    return false;
  }

  @Override
  public int hashCode() {
    return value.toLowerCase().hashCode();
  }
}
