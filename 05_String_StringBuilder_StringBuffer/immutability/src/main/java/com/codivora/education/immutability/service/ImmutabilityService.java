package com.codivora.education.immutability.service;

import com.codivora.education.immutability.dto.ImmutabilityResponse;
import org.springframework.stereotype.Service;

@Service
public class ImmutabilityService {
  public ImmutabilityResponse mutateAttempts() {
    String original = "codivora";
    String upperCase = original.toUpperCase();
    String replaced = original.replace('o', '0');
    String concatenated = original.concat(" academy");
    boolean originalUnchanged = original.equals("codivora");
    boolean upperIsNewObject = original != upperCase;
    return new ImmutabilityResponse(
        original, upperCase, replaced, concatenated, originalUnchanged, upperIsNewObject);
  }
}
