package com.codivora.education.naturalorder.service;

import com.codivora.education.naturalorder.domain.SemanticVersion;
import com.codivora.education.naturalorder.dto.OrderingResponse;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.TreeSet;
import org.springframework.stereotype.Service;

@Service
public class NaturalOrderService {
  public OrderingResponse demonstrate() {
    List<SemanticVersion> versions =
        new ArrayList<>(
            List.of(
                new SemanticVersion(1, 2, 0),
                new SemanticVersion(1, 0, 5),
                new SemanticVersion(2, 0, 0),
                new SemanticVersion(1, 2, 3)));
    Collections.sort(versions);

    TreeSet<SemanticVersion> tree = new TreeSet<>(versions);

    int index = Collections.binarySearch(versions, new SemanticVersion(1, 2, 0));

    return new OrderingResponse(
        versions.stream().map(SemanticVersion::toString).toList(),
        tree.stream().map(SemanticVersion::toString).toList(),
        index,
        "Comparable defines the natural order used by Collections.sort, TreeSet and binarySearch");
  }
}
