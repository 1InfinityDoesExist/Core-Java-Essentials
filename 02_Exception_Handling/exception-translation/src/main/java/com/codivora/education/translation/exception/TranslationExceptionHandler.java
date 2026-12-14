package com.codivora.education.translation.exception;

import com.codivora.education.translation.dto.CauseChainResponse;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class TranslationExceptionHandler {
  @ExceptionHandler(OrderLoadException.class)
  public ResponseEntity<CauseChainResponse> handle(OrderLoadException exception) {
    List<String> chain =
        Stream.iterate((Throwable) exception, Objects::nonNull, Throwable::getCause)
            .map(current -> current.getClass().getSimpleName() + ": " + current.getMessage())
            .toList();
    boolean preserved = chain.size() > 1;
    String note =
        preserved
            ? "the cause was carried through, so the Caused-by chain reaches the real root failure"
            : "the cause was dropped, so the trace is truncated at the service layer and the real "
                + "database failure is lost";
    CauseChainResponse body =
        new CauseChainResponse(chain.get(0), chain, chain.size(), preserved, note);
    return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body(body);
  }
}
