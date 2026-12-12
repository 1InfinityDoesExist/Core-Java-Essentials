package com.codivora.education.queue.controller;

import com.codivora.education.queue.dto.ItemsRequest;
import com.codivora.education.queue.dto.OrderTraceResponse;
import com.codivora.education.queue.dto.TopKRequest;
import com.codivora.education.queue.dto.TopKResponse;
import com.codivora.education.queue.service.DequeAndHeapService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DequeAndHeapController {
  private final DequeAndHeapService service;

  public DequeAndHeapController(DequeAndHeapService service) {
    this.service = service;
  }

  @PostMapping("/deque/stack")
  public OrderTraceResponse stack(@RequestBody ItemsRequest request) {
    return service.stack(request);
  }

  @PostMapping("/deque/queue")
  public OrderTraceResponse queue(@RequestBody ItemsRequest request) {
    return service.queue(request);
  }

  @PostMapping("/heap/top-k")
  public TopKResponse topK(@RequestBody TopKRequest request) {
    return service.topK(request);
  }
}
