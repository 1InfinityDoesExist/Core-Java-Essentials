package com.codivora.education.custom.exception;

import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AccountExceptionHandler {
  @ExceptionHandler(InsufficientFundsException.class)
  public ResponseEntity<Map<String, Object>> insufficientFunds(InsufficientFundsException e) {
    Map<String, Object> body = new LinkedHashMap<>();
    body.put("error", "INSUFFICIENT_FUNDS");
    body.put("accountId", e.getAccountId());
    body.put("requested", e.getRequested());
    body.put("available", e.getAvailable());
    body.put("message", e.getMessage());
    return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
  }

  @ExceptionHandler(AccountNotFoundException.class)
  public ResponseEntity<Map<String, Object>> notFound(AccountNotFoundException e) {
    Map<String, Object> body = new LinkedHashMap<>();
    body.put("error", "ACCOUNT_NOT_FOUND");
    body.put("accountId", e.getAccountId());
    body.put("message", e.getMessage());
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
  }

  @ExceptionHandler(IllegalArgumentException.class)
  public ResponseEntity<Map<String, Object>> badRequest(IllegalArgumentException e) {
    Map<String, Object> body = new LinkedHashMap<>();
    body.put("error", "INVALID_REQUEST");
    body.put("message", e.getMessage());
    return ResponseEntity.badRequest().body(body);
  }
}
