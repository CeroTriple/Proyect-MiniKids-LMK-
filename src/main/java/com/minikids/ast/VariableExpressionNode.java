package com.minikids.ast;

/**
 * Nodo que representa una referencia a una variable.
 */
public final class VariableExpressionNode extends ExpressionNode {

    private final String name;

    public VariableExpressionNode(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }
}
