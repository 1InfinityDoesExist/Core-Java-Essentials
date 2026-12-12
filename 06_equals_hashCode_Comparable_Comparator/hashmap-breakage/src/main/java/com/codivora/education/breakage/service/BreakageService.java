package com.codivora.education.breakage.service;

import com.codivora.education.breakage.domain.BrokenKey;
import com.codivora.education.breakage.domain.FixedKey;
import com.codivora.education.breakage.dto.BreakageResponse;
import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class BreakageService {
  public BreakageResponse demonstrate() {
    Map<BrokenKey, String> broken = new HashMap<>();
    broken.put(new BrokenKey("order-42"), "Ravi");
    String brokenLookup = broken.get(new BrokenKey("order-42"));

    Map<FixedKey, String> fixed = new HashMap<>();
    fixed.put(new FixedKey("order-42"), "Ravi");
    String fixedLookup = fixed.get(new FixedKey("order-42"));

    return new BreakageResponse(
        brokenLookup,
        fixedLookup,
        brokenLookup == null,
        "BrokenKey overrides equals but not hashCode, so the second instance lands "
            + "in a different bucket and the value is unreachable; FixedKey overrides both");
  }
}
