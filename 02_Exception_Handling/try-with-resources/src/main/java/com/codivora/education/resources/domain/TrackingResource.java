package com.codivora.education.resources.domain;

import java.util.List;

public final class TrackingResource implements AutoCloseable {
  private final String name;
  private final boolean failOnClose;
  private final List<String> log;

  public TrackingResource(String name, boolean failOnClose, List<String> log) {
    this.name = name;
    this.failOnClose = failOnClose;
    this.log = log;
    log.add("opened " + name);
  }

  public void use() {
    log.add("used " + name);
  }

  @Override
  public void close() {
    log.add("closed " + name);
    if (failOnClose) {
      throw new IllegalStateException("close failed for " + name);
    }
  }
}
