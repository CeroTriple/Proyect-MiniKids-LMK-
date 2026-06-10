package com.minikids.lexer;

import com.minikids.exception.LexerException;

import java.util.ArrayList;
import java.util.List;

/**
 * Analizador léxico de MiniKids. Convierte texto de código en tokens.
 */
public final class Lexer {

    private final String source;
    private final List<Token> tokens = new ArrayList<>();
    private int position;
    private int line;

    public Lexer(String source) {
        this.source = source;
        this.position = 0;
        this.line = 1;
    }

    public List<Token> tokenize() {
        while (!isAtEnd()) {
            skipWhitespace();
            if (isAtEnd()) {
                break;
            }
            int start = position;
            char current = advance();
            if (isAlpha(current)) {
                handleIdentifierOrKeyword(start);
            } else if (Character.isDigit(current)) {
                handleNumber(start);
            } else {
                switch (current) {
                    case '"' -> handleString(start);
                    case '+' -> addToken(TokenType.PLUS, "+");
                    case '-' -> addToken(TokenType.MINUS, "-");
                    case '*' -> addToken(TokenType.MULTIPLY, "*");
                    case '/' -> addToken(TokenType.DIVIDE, "/");
                    case '=' -> {
                        if (match('=')) {
                            addToken(TokenType.EQUAL, "==");
                        } else {
                            addToken(TokenType.ASSIGN, "=");
                        }
                    }
                    case '!' -> {
                        if (match('=')) {
                            addToken(TokenType.NOT_EQUAL, "!=");
                        } else {
                            throw new LexerException("Token inesperado '!'", line);
                        }
                    }
                    case '>' -> {
                        if (match('=')) {
                            addToken(TokenType.GREATER_EQUAL, ">=");
                        } else {
                            addToken(TokenType.GREATER, ">");
                        }
                    }
                    case '<' -> {
                        if (match('=')) {
                            addToken(TokenType.LESS_EQUAL, "<=");
                        } else {
                            addToken(TokenType.LESS, "<");
                        }
                    }
                    case '\n' -> line++;
                    default -> throw new LexerException("Token inesperado: " + current, line);
                }
            }
        }
        tokens.add(new Token(TokenType.EOF, "", line));
        return tokens;
    }

    private void handleIdentifierOrKeyword(int start) {
        while (!isAtEnd() && isAlphaNumeric(peek())) {
            advance();
        }
        String lexeme = source.substring(start, position).toUpperCase();
        TokenType type = switch (lexeme) {
            case "DECIR" -> TokenType.DECIR;
            case "NUMERO" -> TokenType.NUMERO;
            case "TEXTO" -> TokenType.TEXTO;
            case "SI" -> TokenType.SI;
            case "FIN" -> TokenType.FIN;
            case "REPETIR" -> TokenType.REPETIR;
            default -> TokenType.IDENTIFIER;
        };
        addToken(type, source.substring(start, position));
    }

    private void handleNumber(int start) {
        while (!isAtEnd() && Character.isDigit(peek())) {
            advance();
        }
        if (!isAtEnd() && peek() == '.' && Character.isDigit(peekNext())) {
            advance();
            while (!isAtEnd() && Character.isDigit(peek())) {
                advance();
            }
        }
        addToken(TokenType.NUMBER, source.substring(start, position));
    }

    private void handleString(int start) {
        while (!isAtEnd() && peek() != '"') {
            if (peek() == '\n') {
                line++;
            }
            advance();
        }
        if (isAtEnd()) {
            throw new LexerException("Cadena sin cerrar", line);
        }
        advance();
        String text = source.substring(start + 1, position - 1);
        addToken(TokenType.STRING, text);
    }

    private void skipWhitespace() {
        while (!isAtEnd()) {
            char current = peek();
            if (current == ' ' || current == '\r' || current == '\t' || current == '\n') {
                if (current == '\n') {
                    line++;
                }
                advance();
            } else {
                break;
            }
        }
    }

    private boolean isAtEnd() {
        return position >= source.length();
    }

    private char peek() {
        return isAtEnd() ? '\0' : source.charAt(position);
    }

    private char peekNext() {
        return position + 1 >= source.length() ? '\0' : source.charAt(position + 1);
    }

    private char advance() {
        return source.charAt(position++);
    }

    private boolean match(char expected) {
        if (isAtEnd() || source.charAt(position) != expected) {
            return false;
        }
        position++;
        return true;
    }

    private void addToken(TokenType type, String lexeme) {
        tokens.add(new Token(type, lexeme, line));
    }

    private boolean isAlpha(char c) {
        return Character.isLetter(c);
    }

    private boolean isAlphaNumeric(char c) {
        return Character.isLetterOrDigit(c) || c == '_';
    }
}
