package com.codivora.education.translation.exception;

public class OrderLoadException extends RuntimeException {
  private static final long serialVersionUID = 1L;

  public OrderLoadException(String message) {
    super(message);
  }

  public OrderLoadException(String message, Throwable cause) {
    super(message, cause);
  }
}
