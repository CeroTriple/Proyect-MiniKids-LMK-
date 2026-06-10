package com.minikids.ast;

import java.util.List;

/**
 * Nodo que representa una instrucción REPETIR.
 */
public final class RepeatNode implements Node {

    private final ExpressionNode count;
    private final List<Node> body;

    public RepeatNode(ExpressionNode count, List<Node> body) {
        this.count = count;
        this.body = body;
    }

    public ExpressionNode getCount() {
        return count;
    }

    public List<Node> getBody() {
        return body;
    }

    @Override
    public String toString() {
        return "REPETIR " + count + " {" + body + " } FIN";
    }
}
