package com.minikids.ast;

/**
 * Nodo que representa una instrucción DECIR.
 */
public final class PrintNode implements Node {

    private final ExpressionNode expression;

    public PrintNode(ExpressionNode expression) {
        this.expression = expression;
    }

    public ExpressionNode getExpression() {
        return expression;
    }

    @Override
    public String toString() {
        return "DECIR " + expression;
    }
}
