package com.openmapper.core.query.model;

import java.util.Map;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ModelSpecifications {

    private Map<String, Object> params = null;
    private Object generatedOptimisticLockValue = null;
    private Object previousOptimisticLockValue = null;
    private String optimisticLockName = null;

    public ModelSpecifications(Map<String, Object> params) {
        this.params = params;
    }
}
