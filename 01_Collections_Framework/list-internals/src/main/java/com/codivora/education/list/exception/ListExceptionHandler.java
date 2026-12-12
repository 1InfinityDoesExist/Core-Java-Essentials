package com.codivora.education.list.exception;

import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ListExceptionHandler {
  @ExceptionHandler({IllegalArgumentException.class, IndexOutOfBoundsException.class})
  public ResponseEntity<Map<String, String>> badRequest(RuntimeException exception) {
    return ResponseEntity.badRequest().body(Map.of("error", exception.getMessage()));
  }
}
