package com.minikids.ast;

import com.minikids.lexer.Token;

/**
 * Nodo que representa una operación binaria.
 */
public final class BinaryExpressionNode extends ExpressionNode {

    private final ExpressionNode left;
    private final Token operator;
    private final ExpressionNode right;

    public BinaryExpressionNode(ExpressionNode left, Token operator, ExpressionNode right) {
        this.left = left;
        this.operator = operator;
        this.right = right;
    }

    public ExpressionNode getLeft() {
        return left;
    }

    public Token getOperator() {
        return operator;
    }

    public ExpressionNode getRight() {
        return right;
    }

    @Override
    public String toString() {
        return left + " " + operator.getLexeme() + " " + right;
    }
}
