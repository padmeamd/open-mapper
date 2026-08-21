package com.openmapper.parser.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class SpanLocation {
    private final CharLocation start;
    private final CharLocation end;

    @Override
    public String toString() {
        return start.toString() + "-" + end.toString();
    }
}
