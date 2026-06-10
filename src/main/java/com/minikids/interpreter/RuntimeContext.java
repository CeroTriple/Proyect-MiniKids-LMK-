package com.minikids.interpreter;

import com.minikids.model.RuntimeValue;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.logging.Logger;

/**
 * Contexto de ejecución que mantiene variables y su tipo.
 */
public final class RuntimeContext {

    private static final Logger LOGGER = Logger.getLogger(RuntimeContext.class.getName());
    private final Map<String, RuntimeValue> variables = new LinkedHashMap<>();

    public void defineVariable(String name, String type, Object value) {
        variables.put(name, new RuntimeValue(type, value));
        LOGGER.info(() -> "Variable definida: " + name + " = " + value + " (" + type + ")");
    }

    public RuntimeValue getVariable(String name) {
        if (!variables.containsKey(name)) {
            throw new IllegalStateException("Variable no definida: " + name);
        }
        return variables.get(name);
    }

    public boolean hasVariable(String name) {
        return variables.containsKey(name);
    }

    public void dumpVariables() {
        System.out.println("Variables definidas:");
        variables.forEach((name, value) -> System.out.println(name + " = " + value.getValue() + " (" + value.getType() + ")"));
    }
}
