package com.minikids.ast;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Nodo raíz que contiene todas las instrucciones del programa.
 */
public final class ProgramNode implements Node {

    private final List<Node> statements;

    public ProgramNode(List<Node> statements) {
        this.statements = statements;
    }

    public List<Node> getStatements() {
        return statements;
    }

    public String debugString() {
        return statements.stream()
                .map(Object::toString)
                .collect(Collectors.joining("\n"));
    }
}
