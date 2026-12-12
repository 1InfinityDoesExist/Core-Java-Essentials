package com.codivora.education.hashmap.controller;

import com.codivora.education.hashmap.dto.BucketsResponse;
import com.codivora.education.hashmap.dto.ConstantHashResponse;
import com.codivora.education.hashmap.dto.MutableKeyResponse;
import com.codivora.education.hashmap.dto.ResizeResponse;
import com.codivora.education.hashmap.dto.SpreadResponse;
import com.codivora.education.hashmap.dto.TreeifyResponse;
import com.codivora.education.hashmap.service.HashMapInternalsService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hashmap")
public class HashMapInternalsController {
  private final HashMapInternalsService service;

  public HashMapInternalsController(HashMapInternalsService service) {
    this.service = service;
  }

  @GetMapping("/spread")
  public SpreadResponse spread(@RequestParam(defaultValue = "Ravi") String key) {
    return service.spread(key);
  }

  @GetMapping("/buckets")
  public BucketsResponse buckets(
      @RequestParam(defaultValue = "Ravi,Anil,Priya,Kiran,Neha,Arjun") List<String> keys) {
    return service.buckets(keys);
  }

  @GetMapping("/treeify")
  public TreeifyResponse treeify(@RequestParam(defaultValue = "12") int count) {
    return service.treeify(count);
  }

  @GetMapping("/resize")
  public ResizeResponse resize(@RequestParam(defaultValue = "50") int additions) {
    return service.resize(additions);
  }

  @GetMapping("/contract/constant-hashcode")
  public ConstantHashResponse constantHash(@RequestParam(defaultValue = "1000") int count) {
    return service.constantHash(count);
  }

  @GetMapping("/contract/mutable-key")
  public MutableKeyResponse mutableKey() {
    return service.mutableKey();
  }
}
