package com.codivora.education.flatmap.service;

import com.codivora.education.flatmap.domain.LineItem;
import com.codivora.education.flatmap.domain.Order;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class FlatMapService {
  private static final List<Order> ORDERS =
      List.of(
          new Order(
              "ORD-1",
              List.of(
                  new LineItem("KEYB-01", 2, new BigDecimal("5999")),
                  new LineItem("HUB-02", 1, new BigDecimal("2499")))),
          new Order("ORD-2", List.of(new LineItem("MON-4K", 1, new BigDecimal("28999")))),
          new Order(
              "ORD-3",
              List.of(
                  new LineItem("KEYB-01", 1, new BigDecimal("5999")),
                  new LineItem("STAND-03", 3, new BigDecimal("1799")))));

  public List<String> allItems() {
    return ORDERS.stream()
        .flatMap(order -> order.items().stream())
        .map(item -> item.sku() + " x" + item.quantity())
        .toList();
  }

  public List<String> distinctSkus() {
    return ORDERS.stream()
        .flatMap(order -> order.items().stream())
        .map(LineItem::sku)
        .distinct()
        .sorted()
        .toList();
  }

  public int totalUnits() {
    return ORDERS.stream()
        .flatMap(order -> order.items().stream())
        .mapToInt(LineItem::quantity)
        .sum();
  }

  public List<String> flattenTags() {
    List<List<String>> nested =
        List.of(List.of("new", "sale"), List.of("clearance"), List.of("gift", "boxed"));
    return nested.stream().flatMap(List::stream).toList();
  }

  public List<String> expandToPicks() {
    return ORDERS.stream()
        .flatMap(order -> order.items().stream())
        .<String>mapMulti(
            (item, downstream) -> {
              for (int copy = 0; copy < item.quantity(); copy++) {
                downstream.accept(item.sku());
              }
            })
        .toList();
  }
}
