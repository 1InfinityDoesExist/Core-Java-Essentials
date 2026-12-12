package com.codivora.education.practices.service;

import com.codivora.education.practices.dto.LoggingResponse;
import com.codivora.education.practices.dto.SurfacedResponse;
import com.codivora.education.practices.dto.SwallowedResponse;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
  public SwallowedResponse swallowed() {
    String reportedOutcome;
    try {
      charge(new BigDecimal("-10.00"));
      reportedOutcome = "SUCCESS";
    } catch (IllegalArgumentException ignored) {
      reportedOutcome = "SUCCESS";
    }
    return new SwallowedResponse(
        reportedOutcome,
        false,
        "the empty catch hides the invalid charge; the caller is told it succeeded while nothing "
            + "was charged, and there is no exception in the logs to explain it later");
  }

  public SurfacedResponse surfaced(BigDecimal amount) {
    charge(amount);
    return new SurfacedResponse(
        "SUCCESS",
        "validation ran fail-fast; an invalid amount propagates to the boundary handler as a clean "
            + "400 instead of being hidden");
  }

  public LoggingResponse doubleLogging() {
    List<String> log = new ArrayList<>();
    try {
      try {
        callGateway();
      } catch (RuntimeException failure) {
        log.add("[service] ERROR charge failed: " + failure.getMessage());
        throw failure;
      }
    } catch (RuntimeException failure) {
      log.add("[boundary] ERROR charge failed: " + failure.getMessage());
    }
    return new LoggingResponse(
        "log-and-rethrow",
        log.size(),
        log,
        "logging at every layer that rethrows produces duplicate entries for one failure, which "
            + "buries the signal on-call engineers need");
  }

  public LoggingResponse singleLogging() {
    List<String> log = new ArrayList<>();
    try {
      callGateway();
    } catch (RuntimeException failure) {
      log.add("[boundary] ERROR charge failed: " + failure.getMessage());
    }
    return new LoggingResponse(
        "log-or-rethrow",
        log.size(),
        log,
        "log once at the boundary that finally handles the failure; lower layers rethrow with "
            + "context but do not log");
  }

  private void charge(BigDecimal amount) {
    if (amount == null || amount.signum() <= 0) {
      throw new IllegalArgumentException("amount must be greater than zero: " + amount);
    }
  }

  private void callGateway() {
    throw new RuntimeException("payment gateway timed out");
  }
}
