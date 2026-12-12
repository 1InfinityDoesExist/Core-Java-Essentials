package com.codivora.education.translation.service;

import com.codivora.education.translation.domain.Order;
import com.codivora.education.translation.exception.OrderLoadException;
import com.codivora.education.translation.exception.PersistenceException;
import com.codivora.education.translation.repository.OrderRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
  private final OrderRepository repository;

  public OrderService(OrderRepository repository) {
    this.repository = repository;
  }

  public Order load(String id, boolean dropCause) {
    try {
      return repository.load(id);
    } catch (PersistenceException lowLevel) {
      if (dropCause) {
        throw new OrderLoadException("failed to load order " + id);
      }
      throw new OrderLoadException("failed to load order " + id, lowLevel);
    }
  }
}
