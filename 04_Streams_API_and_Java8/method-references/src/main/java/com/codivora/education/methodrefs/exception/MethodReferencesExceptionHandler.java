package com.codivora.education.methodrefs.exception;

import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class MethodReferencesExceptionHandler {
  @ExceptionHandler(NumberFormatException.class)
  public ResponseEntity<Map<String, String>> invalid(NumberFormatException exception) {
    return ResponseEntity.badRequest().body(Map.of("error", exception.getMessage()));
  }
}
