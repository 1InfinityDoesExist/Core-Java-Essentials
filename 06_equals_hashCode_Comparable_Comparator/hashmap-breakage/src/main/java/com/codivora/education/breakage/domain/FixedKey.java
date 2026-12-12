package com.codivora.education.breakage.domain;

import java.util.Objects;

public final class FixedKey {
  private final String id;

  public FixedKey(String id) {
    this.id = id;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) {
      return true;
    }
    if (!(other instanceof FixedKey fixedKey)) {
      return false;
    }
    return id.equals(fixedKey.id);
  }

  @Override
  public int hashCode() {
    return Objects.hashCode(id);
  }
}
