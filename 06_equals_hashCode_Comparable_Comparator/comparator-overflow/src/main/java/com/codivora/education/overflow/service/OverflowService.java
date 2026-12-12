package com.codivora.education.overflow.service;

import com.codivora.education.overflow.dto.OverflowResponse;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class OverflowService {
  public OverflowResponse demonstrate() {
    List<Long> input = List.of((long) Integer.MIN_VALUE, -1L, 0L, 1L, (long) Integer.MAX_VALUE);

    List<Long> broken = new ArrayList<>(input);
    broken.sort((left, right) -> (int) (left - right));

    List<Long> correct = new ArrayList<>(input);
    correct.sort(Comparator.naturalOrder());

    return new OverflowResponse(
        input,
        broken,
        correct,
        !broken.equals(correct),
        "casting left - right to int overflows for far-apart values, so the broken "
            + "comparator scrambles the order; Comparator.naturalOrder and Long.compare are safe");
  }
}
