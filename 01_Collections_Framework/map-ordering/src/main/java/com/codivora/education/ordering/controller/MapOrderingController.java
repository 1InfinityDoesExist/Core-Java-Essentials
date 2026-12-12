package com.codivora.education.ordering.controller;

import com.codivora.education.ordering.dto.LruRequest;
import com.codivora.education.ordering.dto.LruResponse;
import com.codivora.education.ordering.dto.OrderResponse;
import com.codivora.education.ordering.dto.TreeNavigationResponse;
import com.codivora.education.ordering.service.MapOrderingService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/maps")
public class MapOrderingController {
  private final MapOrderingService service;

  public MapOrderingController(MapOrderingService service) {
    this.service = service;
  }

  @PostMapping("/lru")
  public LruResponse lru(@RequestBody LruRequest request) {
    return service.runLru(request);
  }

  @GetMapping("/linkedhashmap/order")
  public OrderResponse order(
      @RequestParam(defaultValue = "delhi,mumbai,chennai,kolkata,pune") List<String> keys) {
    return service.insertionOrder(keys);
  }

  @GetMapping("/treemap/navigate")
  public TreeNavigationResponse navigate(
      @RequestParam(defaultValue = "540,600,660,780,900") List<Integer> keys,
      @RequestParam(defaultValue = "630") int query) {
    return service.navigate(keys, query);
  }
}
