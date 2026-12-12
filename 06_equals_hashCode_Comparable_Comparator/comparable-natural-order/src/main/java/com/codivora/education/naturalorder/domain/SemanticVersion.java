package com.codivora.education.naturalorder.domain;

public record SemanticVersion(int major, int minor, int patch)
    implements Comparable<SemanticVersion> {
  @Override
  public int compareTo(SemanticVersion other) {
    int byMajor = Integer.compare(major, other.major);
    if (byMajor != 0) {
      return byMajor;
    }
    int byMinor = Integer.compare(minor, other.minor);
    if (byMinor != 0) {
      return byMinor;
    }
    return Integer.compare(patch, other.patch);
  }

  @Override
  public String toString() {
    return major + "." + minor + "." + patch;
  }
}
