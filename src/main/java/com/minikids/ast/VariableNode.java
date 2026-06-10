package com.minikids.ast;

import com.minikids.lexer.TokenType;

/**
 * Nodo que representa una declaración de variable.
 */
public final class VariableNode implements Node {

    private final TokenType type;
    private final String name;
    private final ExpressionNode value;

    public VariableNode(TokenType type, String name, ExpressionNode value) {
        this.type = type;
        this.name = name;
        this.value = value;
    }

    public TokenType getType() {
        return type;
    }

    public String getName() {
        return name;
    }

    public ExpressionNode getValue() {
        return value;
    }

    @Override
    public String toString() {
        return type + " " + name + " = " + value;
    }
}
