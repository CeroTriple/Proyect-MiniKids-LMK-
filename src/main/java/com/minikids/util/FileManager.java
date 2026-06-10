package com.minikids.util;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Utilidad para leer y escribir archivos utilizando java.nio.
 */
public final class FileManager {

    private FileManager() {
        // Clase de utilidad.
    }

    public static String readSource(Path path) throws IOException {
        return Files.readString(path, StandardCharsets.UTF_8);
    }

    public static void writeSource(Path path, String content) throws IOException {
        Files.writeString(path, content, StandardCharsets.UTF_8);
    }
}
