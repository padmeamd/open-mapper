package com.openmapper.parser.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

@Getter
@RequiredArgsConstructor
@ToString
public class SQLProcedure {
    private final String functionName;
    private final String functionBody;
}
