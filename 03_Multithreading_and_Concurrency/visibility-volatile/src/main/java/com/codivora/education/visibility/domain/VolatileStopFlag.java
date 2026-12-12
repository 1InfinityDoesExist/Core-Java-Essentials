package com.codivora.education.visibility.domain;

public final class VolatileStopFlag implements StopFlag {
  private volatile boolean stopped;

  @Override
  public boolean isStopped() {
    return stopped;
  }

  @Override
  public void stop() {
    stopped = true;
  }
}
