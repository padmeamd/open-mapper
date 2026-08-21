package com.openmapper.core.query.model;

import com.openmapper.parser.model.SQLRecord;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class QueryParameters {
    String query;
    QuerySpecifications querySpecifications;
    SQLRecord source;
}
