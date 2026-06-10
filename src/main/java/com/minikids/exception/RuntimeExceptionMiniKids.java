package com.minikids.exception;

/**
 * Excepción lanzada durante la ejecución del intérprete.
 */
public class RuntimeExceptionMiniKids extends RuntimeException {

    public RuntimeExceptionMiniKids(String message) {
        super("Error de ejecución: " + message);
    }
}
