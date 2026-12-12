package com.codivora.education.breakage.domain;

public final class BrokenKey {
  private final String id;

  public BrokenKey(String id) {
    this.id = id;
  }

  @Override
  public boolean equals(Object other) {
    if (this == other) {
      return true;
    }
    if (!(other instanceof BrokenKey brokenKey)) {
      return false;
    }
    return id.equals(brokenKey.id);
  }
}
