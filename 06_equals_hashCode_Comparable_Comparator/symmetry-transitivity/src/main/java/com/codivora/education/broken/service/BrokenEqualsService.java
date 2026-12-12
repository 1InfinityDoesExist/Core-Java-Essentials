package com.codivora.education.broken.service;

import com.codivora.education.broken.domain.CaseInsensitiveString;
import com.codivora.education.broken.domain.ColorPoint;
import com.codivora.education.broken.domain.Point;
import com.codivora.education.broken.dto.BrokenEqualsResponse;
import org.springframework.stereotype.Service;

@Service
public class BrokenEqualsService {
  public BrokenEqualsResponse demonstrate() {
    CaseInsensitiveString ci = new CaseInsensitiveString("polish");
    String plain = "POLISH";
    boolean ciEqualsString = ci.equals(plain);
    boolean stringEqualsCi = plain.equals(ci);

    Point point = new Point(1, 2);
    ColorPoint red = new ColorPoint(1, 2, "RED");
    ColorPoint blue = new ColorPoint(1, 2, "BLUE");
    boolean colorEqualsPoint = red.equals(point);
    boolean pointEqualsOtherColor = point.equals(blue);
    boolean twoColorsEqual = red.equals(blue);

    return new BrokenEqualsResponse(
        ciEqualsString,
        stringEqualsCi,
        ciEqualsString == stringEqualsCi,
        colorEqualsPoint,
        pointEqualsOtherColor,
        twoColorsEqual,
        !(colorEqualsPoint && pointEqualsOtherColor && !twoColorsEqual),
        "CaseInsensitiveString recognises a String one way only, breaking symmetry; "
            + "ColorPoint compares plain Points blindly, so red=point and point=blue but "
            + "red!=blue, breaking transitivity");
  }
}
