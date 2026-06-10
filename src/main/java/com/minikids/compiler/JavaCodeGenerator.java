package com.minikids.compiler;

import com.minikids.ast.*;
import com.minikids.lexer.TokenType;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Generador de código Java a partir del AST de MiniKids.
 */
public final class JavaCodeGenerator {

    public Path generate(ProgramNode program, Path outputDirectory) throws IOException {
        String sourceCode = buildJavaSource(program);
        Path outputPath = outputDirectory.resolve("MiniKidsGenerated.java");
        Files.writeString(outputPath, sourceCode);
        return outputPath;
    }

    private String buildJavaSource(ProgramNode program) {
        return "import java.util.*;\n" +
                "public class MiniKidsGenerated {\n" +
                "    public static void main(String[] args) {\n" +
                "        " + buildBody(program.getStatements(), 2) + "\n" +
                "    }\n" +
                "}\n";
    }

    private String buildBody(List<Node> statements, int indentLevel) {
        String indent = "    ".repeat(indentLevel);
        return statements.stream()
                .map(statement -> indent + generateStatement(statement, indentLevel))
                .collect(Collectors.joining("\n"));
    }

    private String generateStatement(Node statement, int indentLevel) {
        if (statement instanceof PrintNode printNode) {
            return "System.out.println(" + generateExpression(printNode.getExpression()) + ");";
        }
        if (statement instanceof VariableNode variableNode) {
            String type = variableNode.getType() == TokenType.NUMERO ? "double" : "String";
            return type + " " + variableNode.getName() + " = " + generateExpression(variableNode.getValue()) + ";";
        }
        if (statement instanceof IfNode ifNode) {
            String indent = "    ".repeat(indentLevel + 1);
            return "if (" + generateExpression(ifNode.getCondition()) + ") {\n" +
                    ifNode.getBody().stream()
                            .map(node -> indent + generateStatement(node, indentLevel + 1))
                            .collect(Collectors.joining("\n")) +
                    "\n" + "    ".repeat(indentLevel) + " }";
        }
        if (statement instanceof RepeatNode repeatNode) {
            String indent = "    ".repeat(indentLevel + 1);
            return "for (int i = 0; i < (int) (" + generateExpression(repeatNode.getCount()) + "); i++) {\n" +
                    repeatNode.getBody().stream()
                            .map(node -> indent + generateStatement(node, indentLevel + 1))
                            .collect(Collectors.joining("\n")) +
                    "\n" + "    ".repeat(indentLevel) + " }";
        }
        return "// Declaración no reconocida";
    }

    private String generateExpression(ExpressionNode expression) {
        if (expression instanceof LiteralExpressionNode literal) {
            Object value = literal.getValue();
            if (value instanceof String text) {
                return '"' + text.replace("\"", "\\\"") + '"';
            }
            return value.toString();
        }
        if (expression instanceof VariableExpressionNode variableExpression) {
            return variableExpression.getName();
        }
        if (expression instanceof BinaryExpressionNode binary) {
            return "(" + generateExpression(binary.getLeft()) + " " + binary.getOperator().getLexeme() + " " + generateExpression(binary.getRight()) + ")";
        }
        return "null";
    }
}
