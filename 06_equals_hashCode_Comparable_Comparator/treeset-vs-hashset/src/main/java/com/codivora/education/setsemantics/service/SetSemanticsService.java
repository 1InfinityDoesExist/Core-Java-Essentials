package com.codivora.education.setsemantics.service;

import com.codivora.education.setsemantics.dto.SetSemanticsResponse;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import org.springframework.stereotype.Service;

@Service
public class SetSemanticsService {
  public SetSemanticsResponse demonstrate() {
    BigDecimal oneScaleOne = new BigDecimal("1.0");
    BigDecimal oneScaleTwo = new BigDecimal("1.00");

    Set<BigDecimal> hashSet = new HashSet<>(List.of(oneScaleOne, oneScaleTwo));
    Set<BigDecimal> treeSet = new TreeSet<>(List.of(oneScaleOne, oneScaleTwo));

    return new SetSemanticsResponse(
        !oneScaleOne.equals(oneScaleTwo),
        oneScaleOne.compareTo(oneScaleTwo),
        hashSet.size(),
        treeSet.size(),
        "1.0 and 1.00 are compareTo-equal but not equals-equal; TreeSet uses compareTo "
            + "so it keeps one, HashSet uses equals/hashCode so it keeps both");
  }
}
