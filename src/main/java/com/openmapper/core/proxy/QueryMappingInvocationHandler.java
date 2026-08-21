package com.openmapper.core.proxy;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

import javax.sql.DataSource;

import com.openmapper.core.query.facade.QueryFacade;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class QueryMappingInvocationHandler implements InvocationHandler {

    private final QueryFacade facade;
    @Getter(lombok.AccessLevel.PROTECTED)
    private final DataSource dataSource;

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) {
        return facade.invokeMethodQueryWithParameters(method, args, dataSource);
    }
}
