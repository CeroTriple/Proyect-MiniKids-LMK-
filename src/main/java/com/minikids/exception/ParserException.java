package com.minikids.exception;

/**
 * Excepción lanzada por el analizador sintáctico.
 */
public class ParserException extends RuntimeException {

    public ParserException(String message) {
        super(message);
    }
}
