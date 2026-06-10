package com.minikids;

import com.minikids.ast.ProgramNode;
import com.minikids.compiler.JavaCodeGenerator;
import com.minikids.exception.LexerException;
import com.minikids.exception.ParserException;
import com.minikids.exception.RuntimeExceptionMiniKids;
import com.minikids.interpreter.Interpreter;
import com.minikids.lexer.Lexer;
import com.minikids.lexer.Token;
import com.minikids.parser.Parser;
import com.minikids.util.FileManager;

import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Punto de entrada de la aplicación MiniKids.
 */
public final class Main {

    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    private Main() {
        // Clase utilitaria
    }

    public static void main(String[] args) {
        try {
            if (args.length == 0) {
                runInteractiveMenu();
                return;
            }

            Path sourcePath = Path.of(args[0]);
            executeProgram(sourcePath);
        } catch (LexerException | ParserException | RuntimeExceptionMiniKids exception) {
            LOGGER.log(Level.SEVERE, exception.getMessage());
            System.err.println(exception.getMessage());
        } catch (Exception exception) {
            LOGGER.log(Level.SEVERE, "Error inesperado: " + exception.getMessage(), exception);
            System.err.println("Error inesperado: " + exception.getMessage());
        }
    }

    private static void runInteractiveMenu() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("# ================================");
            System.out.println("MINIKIDS");
            System.out.println("1. Ejecutar Programa");
            System.out.println("2. Mostrar Tokens");
            System.out.println("3. Mostrar AST");
            System.out.println("4. Generar Java");
            System.out.println("5. Mostrar Variables");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");

            String option = scanner.nextLine().trim();
            if (option.equals("6")) {
                break;
            }

            System.out.print("Ingrese la ruta del programa .mk: ");
            Path sourcePath = Path.of(scanner.nextLine().trim());

            try {
                processMenuOption(option, sourcePath);
            } catch (LexerException | ParserException | RuntimeExceptionMiniKids exception) {
                System.err.println(exception.getMessage());
            } catch (Exception exception) {
                LOGGER.log(Level.SEVERE, "Error inesperado: " + exception.getMessage(), exception);
                System.err.println("Error inesperado: " + exception.getMessage());
            }

            System.out.println();
        }
    }

    private static void processMenuOption(String option, Path sourcePath) throws Exception {
        String source = FileManager.readSource(sourcePath);
        Lexer lexer = new Lexer(source);
        List<Token> tokens = lexer.tokenize();
        Parser parser = new Parser(tokens);
        ProgramNode program = parser.parseProgram();

        switch (option) {
            case "1" -> {
                System.out.println("Ejecutando programa...");
                Interpreter interpreter = new Interpreter();
                interpreter.execute(program);
            }
            case "2" -> tokens.forEach(System.out::println);
            case "3" -> System.out.println(program.debugString());
            case "4" -> {
                Path outputDirectory = sourcePath.getParent() != null ? sourcePath.getParent() : Path.of(".");
                JavaCodeGenerator generator = new JavaCodeGenerator();
                Path output = generator.generate(program, outputDirectory);
                System.out.println("Java generado en: " + output.toAbsolutePath());
            }
            case "5" -> {
                Interpreter interpreter = new Interpreter();
                interpreter.execute(program);
                interpreter.getContext().dumpVariables();
            }
            default -> System.out.println("Opción no válida. Intente nuevamente.");
        }
    }

    private static void executeProgram(Path sourcePath) throws Exception {
        String source = FileManager.readSource(sourcePath);
        Lexer lexer = new Lexer(source);
        List<Token> tokens = lexer.tokenize();
        Parser parser = new Parser(tokens);
        ProgramNode program = parser.parseProgram();
        Interpreter interpreter = new Interpreter();
        interpreter.execute(program);
    }
}
