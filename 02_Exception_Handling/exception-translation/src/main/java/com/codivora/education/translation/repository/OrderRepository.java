package com.codivora.education.translation.repository;

import com.codivora.education.translation.domain.Order;
import com.codivora.education.translation.exception.PersistenceException;
import java.util.Map;
import org.springframework.stereotype.Repository;

@Repository
public class OrderRepository {
  private final Map<String, Order> table =
      Map.of(
          "ORD-1", new Order("ORD-1", "Ananya"),
          "ORD-2", new Order("ORD-2", "Rohit"));

  public Order load(String id) throws PersistenceException {
    Order order = table.get(id);
    if (order == null) {
      throw new PersistenceException("connection reset while reading row for " + id);
    }
    return order;
  }
}
