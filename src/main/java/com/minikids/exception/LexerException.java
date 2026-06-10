package com.minikids.exception;

/**
 * Excepción lanzada por el analizador léxico.
 */
public class LexerException extends RuntimeException {

    public LexerException(String message, int line) {
        super(String.format("Error línea %d: %s", line, message));
    }
}
