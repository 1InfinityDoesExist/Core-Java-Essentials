package com.codivora.education.pool.service;

import com.codivora.education.pool.dto.PoolResponse;
import org.springframework.stereotype.Service;

@Service
public class PoolService {
  public PoolResponse referenceIdentity() {
    String literalA = "codivora";
    String literalB = "codivora";
    String heap = new String("codivora");
    String interned = heap.intern();
    return new PoolResponse(
        literalA == literalB,
        literalA == heap,
        literalA == interned,
        literalA.equals(heap),
        "literals share one pooled object; new String() allocates a fresh one; "
            + "intern() returns the pooled reference; always compare with equals");
  }
}
