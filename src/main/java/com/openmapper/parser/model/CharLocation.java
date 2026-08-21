package com.openmapper.parser.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class CharLocation {
    private final int line;
    private final int column;
    private final int offset;

    @Override
    public String toString() {
        return line + ":" + column;
    }
}
