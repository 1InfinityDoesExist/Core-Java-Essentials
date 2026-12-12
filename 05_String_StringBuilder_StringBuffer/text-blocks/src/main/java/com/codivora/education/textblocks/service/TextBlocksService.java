package com.codivora.education.textblocks.service;

import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class TextBlocksService {
  public Map<String, Object> modern(String name) {
    String json =
        """
        {
          "name": "%s",
          "role": "engineer"
        }
        """
            .formatted(name);
    Map<String, Object> result = new LinkedHashMap<>();
    result.put("textBlockJson", json);
    result.put("lineCount", json.lines().count());
    result.put("repeat", "ab".repeat(3));
    result.put("blankIsBlank", "   ".isBlank());
    result.put("stripped", "  padded  ".strip());
    result.put("formatted", "user %s has %d points".formatted(name, 42));
    return result;
  }
}
