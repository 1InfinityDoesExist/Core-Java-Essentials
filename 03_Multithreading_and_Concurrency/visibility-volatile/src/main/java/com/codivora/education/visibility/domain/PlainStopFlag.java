package com.codivora.education.visibility.domain;

public final class PlainStopFlag implements StopFlag {
  private boolean stopped;

  @Override
  public boolean isStopped() {
    return stopped;
  }

  @Override
  public void stop() {
    stopped = true;
  }
}
