package com.openmapper.core.query.model;

import java.lang.reflect.Type;
import java.sql.Connection;
import java.util.Map;

import javax.sql.DataSource;

import com.openmapper.core.query.handlers.ResultSetHandler;
import com.openmapper.model.operations.DmlOperation;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QuerySpecifications {

    private DataSource dataSource;
    private Connection connection;
    private ResultSetHandler<?> handler;
    private Type returnType;
    private DmlOperation operation;
    @Getter(lombok.AccessLevel.NONE)
    private boolean shouldReturnGeneratedKeys;
    private Object previousOptimisticLockValue;
    @Getter(lombok.AccessLevel.NONE)
    private boolean hasOptimisticLock;
    private Map<String, Object> params;

    public boolean shouldReturnGeneratedKeys() {
        return shouldReturnGeneratedKeys;
    }

    public boolean hasOptimisticLock() {
        return hasOptimisticLock;
    }
}
