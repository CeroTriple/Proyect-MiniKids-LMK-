package com.minikids.ast;

import java.util.List;

/**
 * Nodo que representa una instrucción condicional SI.
 */
public final class IfNode implements Node {

    private final ExpressionNode condition;
    private final List<Node> body;

    public IfNode(ExpressionNode condition, List<Node> body) {
        this.condition = condition;
        this.body = body;
    }

    public ExpressionNode getCondition() {
        return condition;
    }

    public List<Node> getBody() {
        return body;
    }

    @Override
    public String toString() {
        return "SI " + condition + " {" + body + " } FIN";
    }
}
