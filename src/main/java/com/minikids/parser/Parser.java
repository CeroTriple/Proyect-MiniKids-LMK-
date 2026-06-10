package com.minikids.parser;

import com.minikids.ast.*;
import com.minikids.exception.ParserException;
import com.minikids.lexer.Token;
import com.minikids.lexer.TokenType;

import java.util.ArrayList;
import java.util.List;

/**
 * Analizador sintáctico de MiniKids. Construye el AST a partir de tokens.
 */
public final class Parser {

    private final List<Token> tokens;
    private int current;

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
        this.current = 0;
    }

    public ProgramNode parseProgram() {
        List<Node> statements = new ArrayList<>();
        while (!isAtEnd()) {
            statements.add(parseStatement());
        }
        return new ProgramNode(statements);
    }

    private Node parseStatement() {
        if (match(TokenType.DECIR)) {
            return parsePrint();
        }
        if (match(TokenType.NUMERO, TokenType.TEXTO)) {
            return parseVariableDeclaration(previous());
        }
        if (match(TokenType.SI)) {
            return parseIf();
        }
        if (match(TokenType.REPETIR)) {
            return parseRepeat();
        }
        throw error(peek(), "Se esperaba una instrucción válida");
    }

    private Node parsePrint() {
        ExpressionNode expression = parseExpression();
        return new PrintNode(expression);
    }

    private Node parseVariableDeclaration(Token typeToken) {
        Token name = consume(TokenType.IDENTIFIER, "Se esperaba el nombre de la variable");
        consume(TokenType.ASSIGN, "Se esperaba '=' en la declaración de variable");
        ExpressionNode expression = parseExpression();
        return new VariableNode(typeToken.getType(), name.getLexeme(), expression);
    }

    private Node parseIf() {
        ExpressionNode condition = parseExpression();
        List<Node> body = new ArrayList<>();
        while (!check(TokenType.FIN) && !isAtEnd()) {
            body.add(parseStatement());
        }
        consume(TokenType.FIN, "Se esperaba FIN al final del bloque SI");
        return new IfNode(condition, body);
    }

    private Node parseRepeat() {
        ExpressionNode count = parseExpression();
        List<Node> body = new ArrayList<>();
        while (!check(TokenType.FIN) && !isAtEnd()) {
            body.add(parseStatement());
        }
        consume(TokenType.FIN, "Se esperaba FIN al final del bloque REPETIR");
        return new RepeatNode(count, body);
    }

    private ExpressionNode parseExpression() {
        return parseComparison();
    }

    private ExpressionNode parseComparison() {
        ExpressionNode expression = parseAddition();
        while (match(TokenType.EQUAL, TokenType.NOT_EQUAL, TokenType.GREATER, TokenType.LESS,
                TokenType.GREATER_EQUAL, TokenType.LESS_EQUAL)) {
            Token operator = previous();
            ExpressionNode right = parseAddition();
            expression = new BinaryExpressionNode(expression, operator, right);
        }
        return expression;
    }

    private ExpressionNode parseAddition() {
        ExpressionNode expression = parseMultiplication();
        while (match(TokenType.PLUS, TokenType.MINUS)) {
            Token operator = previous();
            ExpressionNode right = parseMultiplication();
            expression = new BinaryExpressionNode(expression, operator, right);
        }
        return expression;
    }

    private ExpressionNode parseMultiplication() {
        ExpressionNode expression = parseUnary();
        while (match(TokenType.MULTIPLY, TokenType.DIVIDE)) {
            Token operator = previous();
            ExpressionNode right = parseUnary();
            expression = new BinaryExpressionNode(expression, operator, right);
        }
        return expression;
    }

    private ExpressionNode parseUnary() {
        if (match(TokenType.MINUS)) {
            Token operator = previous();
            ExpressionNode right = parseUnary();
            return new BinaryExpressionNode(new LiteralExpressionNode(0.0), operator, right);
        }
        return parsePrimary();
    }

    private ExpressionNode parsePrimary() {
        if (match(TokenType.NUMBER)) {
            return new LiteralExpressionNode(Double.parseDouble(previous().getLexeme()));
        }
        if (match(TokenType.STRING)) {
            return new LiteralExpressionNode(previous().getLexeme());
        }
        if (match(TokenType.IDENTIFIER)) {
            return new VariableExpressionNode(previous().getLexeme());
        }
        throw error(peek(), "Se esperaba un valor, variable o cadena");
    }

    private boolean match(TokenType... types) {
        for (TokenType type : types) {
            if (check(type)) {
                advance();
                return true;
            }
        }
        return false;
    }

    private Token consume(TokenType type, String message) {
        if (check(type)) {
            return advance();
        }
        throw error(peek(), message);
    }

    private boolean check(TokenType type) {
        if (isAtEnd()) {
            return false;
        }
        return peek().getType() == type;
    }

    private Token advance() {
        if (!isAtEnd()) {
            current++;
        }
        return previous();
    }

    private boolean isAtEnd() {
        return peek().getType() == TokenType.EOF;
    }

    private Token peek() {
        return tokens.get(current);
    }

    private Token previous() {
        return tokens.get(current - 1);
    }

    private ParserException error(Token token, String message) {
        return new ParserException(String.format("Error línea %d: %s (token '%s')", token.getLine(), message, token.getLexeme()));
    }
}
