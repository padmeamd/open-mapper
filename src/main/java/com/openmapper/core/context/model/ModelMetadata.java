package com.openmapper.core.context.model;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.Map;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class ModelMetadata {

    private final Field optimisticLockField;
    private final Map<Field, Annotation> annotatedFields;
}
