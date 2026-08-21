package com.openmapper.core.query.executors.operations;

import java.lang.reflect.Type;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Set;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import com.openmapper.core.query.common.PreparedStatementActions;
import com.openmapper.core.query.handlers.ResultSetHandler;
import com.openmapper.core.query.model.QuerySpecifications;
import com.openmapper.model.operations.DmlOperation;

@Component
@RequiredArgsConstructor
public class DmlSelectOperationExecutor implements DatabaseOperation {

    private final PreparedStatementActions preparedStatementActions;

    @Override
    public Object executeQuery(
            PreparedStatement preparedStatement,
            QuerySpecifications methodSpecifications)
            throws SQLException {
        ResultSetHandler<?> resultHandler = methodSpecifications.getHandler();
        Type returnType = methodSpecifications.getReturnType();
        return preparedStatementActions.executeQuery(resultHandler, returnType, preparedStatement);
    }

    @Override
    public Set<DmlOperation> getSupportedOperations() {
        return Set.of(DmlOperation.SELECT);
    }
}
