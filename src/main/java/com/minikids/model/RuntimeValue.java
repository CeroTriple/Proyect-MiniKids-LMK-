package com.minikids.model;

/**
 * Modelo que representa un valor en tiempo de ejecución.
 */
public final class RuntimeValue {

    private final String type;
    private final Object value;

    public RuntimeValue(String type, Object value) {
        this.type = type;
        this.value = value;
    }

    public String getType() {
        return type;
    }

    public Object getValue() {
        return value;
    }

    @Override
    public String toString() {
        return String.format("%s(%s)", type, value);
    }
}
