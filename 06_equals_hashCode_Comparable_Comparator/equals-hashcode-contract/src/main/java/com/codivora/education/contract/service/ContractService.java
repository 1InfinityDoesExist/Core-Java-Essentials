package com.codivora.education.contract.service;

import com.codivora.education.contract.domain.Money;
import com.codivora.education.contract.dto.ContractResponse;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.springframework.stereotype.Service;

@Service
public class ContractService {
  public ContractResponse demonstrate() {
    Money first = new Money("INR", 4999);
    Money second = new Money("INR", 4999);

    Set<Money> prices = new HashSet<>();
    prices.add(first);
    prices.add(second);

    Map<Money, String> catalog = new HashMap<>();
    catalog.put(first, "Mechanical Keyboard");
    String lookup = catalog.get(second);

    return new ContractResponse(
        first.equals(second),
        first.hashCode() == second.hashCode(),
        prices.size(),
        lookup,
        "equal objects share a hashCode, so the duplicate collapses in a HashSet "
            + "and a lookup with an equal-but-different instance still hits");
  }
}
