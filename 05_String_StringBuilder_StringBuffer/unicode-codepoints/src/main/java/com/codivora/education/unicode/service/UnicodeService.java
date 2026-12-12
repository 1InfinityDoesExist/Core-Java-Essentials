package com.codivora.education.unicode.service;

import com.codivora.education.unicode.dto.UnicodeResponse;
import org.springframework.stereotype.Service;

@Service
public class UnicodeService {
  public UnicodeResponse inspect() {
    String grinning = new String(Character.toChars(0x1F600));
    String musicalG = new String(Character.toChars(0x1D11E));
    String text = "AB" + grinning + "CD" + musicalG;
    return new UnicodeResponse(
        text,
        text.length(),
        text.codePoints().count(),
        text.codePoints().boxed().toList(),
        "each emoji is one code point but two chars (a surrogate pair), so length "
            + "overcounts; codePointCount reports the real character total");
  }
}
