package com.minikids.interpreter;

import com.minikids.ast.*;
import com.minikids.exception.RuntimeExceptionMiniKids;
import com.minikids.model.RuntimeValue;
import com.minikids.lexer.TokenType;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Intérprete que ejecuta el AST de MiniKids.
 */
public final class Interpreter {

    private static final Logger LOGGER = Logger.getLogger(Interpreter.class.getName());
    private final RuntimeContext context = new RuntimeContext();

    public RuntimeContext getContext() {
        return context;
    }

    public void execute(ProgramNode program) {
        for (Node statement : program.getStatements()) {
            executeStatement(statement);
        }
    }

    private void executeStatement(Node statement) {
        if (statement instanceof PrintNode printNode) {
            Object value = evaluateExpression(printNode.getExpression());
            System.out.println(value);
            LOGGER.info(() -> "DECIR " + value);
            return;
        }

        if (statement instanceof VariableNode variableNode) {
            Object value = evaluateExpression(variableNode.getValue());
            if (variableNode.getType() == TokenType.NUMERO) {
                if (!(value instanceof Number)) {
                    throw new RuntimeExceptionMiniKids("Tipo incorrecto en variable NUMERO: " + variableNode.getName());
                }
                context.defineVariable(variableNode.getName(), "NUMERO", ((Number) value).doubleValue());
            } else {
                context.defineVariable(variableNode.getName(), "TEXTO", value.toString());
            }
            return;
        }

        if (statement instanceof IfNode ifNode) {
            Object condition = evaluateExpression(ifNode.getCondition());
            if (!(condition instanceof Boolean)) {
                throw new RuntimeExceptionMiniKids("La condición de SI debe ser booleana");
            }
            if ((Boolean) condition) {
                for (Node bodyStatement : ifNode.getBody()) {
                    executeStatement(bodyStatement);
                }
            }
            return;
        }

        if (statement instanceof RepeatNode repeatNode) {
            Object countValue = evaluateExpression(repeatNode.getCount());
            if (!(countValue instanceof Number)) {
                throw new RuntimeExceptionMiniKids("El valor de REPETIR debe ser numérico");
            }
            int count = ((Number) countValue).intValue();
            if (count < 0) {
                throw new RuntimeExceptionMiniKids("El número de repeticiones no puede ser negativo");
            }
            for (int i = 0; i < count; i++) {
                for (Node bodyStatement : repeatNode.getBody()) {
                    executeStatement(bodyStatement);
                }
            }
            return;
        }

        LOGGER.log(Level.WARNING, "Instrucción desconocida: " + statement);
    }

    private Object evaluateExpression(ExpressionNode expression) {
        if (expression instanceof LiteralExpressionNode literal) {
            return literal.getValue();
        }
        if (expression instanceof VariableExpressionNode variableExpression) {
            if (!context.hasVariable(variableExpression.getName())) {
                throw new RuntimeExceptionMiniKids("Variable no definida: " + variableExpression.getName());
            }
            return context.getVariable(variableExpression.getName()).getValue();
        }
        if (expression instanceof BinaryExpressionNode binary) {
            Object left = evaluateExpression(binary.getLeft());
            Object right = evaluateExpression(binary.getRight());
            return evaluateBinary(binary.getOperator().getLexeme(), left, right);
        }
        throw new RuntimeExceptionMiniKids("Expresión desconocida: " + expression);
    }

    private Object evaluateBinary(String operator, Object left, Object right) {
        if (operator.equals("+")) {
            if (left instanceof String || right instanceof String) {
                return String.valueOf(left) + String.valueOf(right);
            }
            return toDouble(left) + toDouble(right);
        }
        if (operator.equals("-")) {
            return toDouble(left) - toDouble(right);
        }
        if (operator.equals("*")) {
            return toDouble(left) * toDouble(right);
        }
        if (operator.equals("/")) {
            return toDouble(left) / toDouble(right);
        }
        if (operator.equals("==")) {
            return left == null ? right == null : left.equals(right);
        }
        if (operator.equals("!=")) {
            return left == null ? right != null : !left.equals(right);
        }
        if (operator.equals(">")) {
            return toDouble(left) > toDouble(right);
        }
        if (operator.equals("<")) {
            return toDouble(left) < toDouble(right);
        }
        if (operator.equals(">=")) {
            return toDouble(left) >= toDouble(right);
        }
        if (operator.equals("<=")) {
            return toDouble(left) <= toDouble(right);
        }
        throw new RuntimeExceptionMiniKids("Operador no soportado: " + operator);
    }

    private double toDouble(Object value) {
        if (value instanceof Number number) {
            return number.doubleValue();
        }
        throw new RuntimeExceptionMiniKids("Se esperaba un número en la operación, pero se obtuvo: " + value);
    }
}
