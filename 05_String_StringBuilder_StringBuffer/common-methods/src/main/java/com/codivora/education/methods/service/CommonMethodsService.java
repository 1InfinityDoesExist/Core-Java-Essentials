package com.codivora.education.methods.service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class CommonMethodsService {
  public Map<String, Object> inspect(String text) {
    Map<String, Object> result = new LinkedHashMap<>();
    result.put("input", text);
    result.put("length", text.length());
    result.put("upperCase", text.toUpperCase());
    result.put("indexOfSpace", text.indexOf(' '));
    result.put("substring0to4", text.length() >= 4 ? text.substring(0, 4) : text);
    result.put("replaceSpaceWithDash", text.replace(' ', '-'));
    result.put("splitOnSpace", List.of(text.split(" ")));
    result.put("startsWithHello", text.startsWith("Hello"));
    result.put("containsWorld", text.contains("world"));
    result.put("stripped", ("  " + text + "  ").strip());
    result.put("compareToCodivora", text.compareTo("codivora"));
    result.put("equalsIgnoreCase", text.equalsIgnoreCase(text.toUpperCase()));
    return result;
  }
}
