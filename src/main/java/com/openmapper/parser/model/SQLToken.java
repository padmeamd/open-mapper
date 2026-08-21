package com.openmapper.parser.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class SQLToken {

    private final String data;
    private final int position;

    @Override
    public String toString() {
        return data;
    }
}
