package com.codivora.education.records.service;

import com.codivora.education.records.domain.GeoPoint;
import com.codivora.education.records.dto.RecordsResponse;
import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class RecordsService {
  public RecordsResponse demonstrate() {
    GeoPoint first = new GeoPoint(12, 77);
    GeoPoint second = new GeoPoint(12, 77);

    Map<GeoPoint, String> cities = new HashMap<>();
    cities.put(first, "Bengaluru");
    String lookup = cities.get(second);

    return new RecordsResponse(
        first.equals(second),
        first.hashCode() == second.hashCode(),
        first.toString(),
        lookup,
        "a record derives equals, hashCode and toString from its components, so it is "
            + "a correct value object and a safe map key with no boilerplate");
  }
}
