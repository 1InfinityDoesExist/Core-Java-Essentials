package com.codivora.education.list.dto;

public record AccessResponse(
    int size,
    int index,
    int arrayListReads,
    int linkedListHops,
    boolean linkedListWalkedFromTail,
    String note) {}
