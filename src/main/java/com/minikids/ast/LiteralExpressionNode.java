package com.minikids.ast;

/**
 * Nodo que representa un valor literal numérico o de texto.
 */
public final class LiteralExpressionNode extends ExpressionNode {

    private final Object value;

    public LiteralExpressionNode(Object value) {
        this.value = value;
    }

    public Object getValue() {
        return value;
    }

    @Override
    public String toString() {
        if (value instanceof String) {
            return '"' + value.toString() + '"';
        }
        return value.toString();
    }
}
