package com.bolsadeideas.springboot.backend.apirest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import com.bolsadeideas.springboot.backend.apirest.config.CorsFilter;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.*;
import java.util.stream.Stream;

@SpringBootApplication
public class SpringBootBackendApirestApplication {

    @Bean
    public FilterRegistrationBean<CorsFilter> corsFilter() {
        FilterRegistrationBean<CorsFilter> registration = new FilterRegistrationBean<>();
        registration.setFilter(new CorsFilter());
        registration.addUrlPatterns("/*");
        registration.setOrder(0);
        return registration;
    }

    public static void main(String[] args) {
        SpringApplication.run(SpringBootBackendApirestApplication.class, args);
        System.out.println(" HOLA MUNDO SIC ");

        // Backend para el sistema SIC
        String backendOriginal = "D:\\Documents and Settings\\CT25174\\Desktop\\spring-boot-backend-apirest";
        // Backend para el Modulo de Recuperacion Automatica (MRA)
        String backendNuevo = "D:\\Documents and Settings\\CT25174\\Desktop\\GIOMBACKEND\\gamWS";
        // Frontend (común)
        String angularPath = "D:\\sicfrontend";

        // Generar primer archivo sic.txt
        try {
            analyzeProjectWithFullContent(backendOriginal, angularPath, "sic.txt");
            System.out.println("Análisis completo guardado en: sic.txt");
        } catch (IOException e) {
            System.err.println("Error al generar sic.txt: " + e.getMessage());
        }

        // Generar segundo archivo MRA.txt con el nuevo backend
        try {
            analyzeProjectWithFullContent(backendNuevo, angularPath, "MRA.txt");
            System.out.println("Análisis completo guardado en: MRA.txt");
        } catch (IOException e) {
            System.err.println("Error al generar MRA.txt: " + e.getMessage());
        }
    }

    private static void analyzeProjectWithFullContent(String backendPath, String angularPath, String outputFile) throws IOException {
        Path rootBackend = Paths.get(backendPath);
        Path rootAngular = Paths.get(angularPath);

        try (PrintWriter writer = new PrintWriter(Files.newBufferedWriter(Paths.get(outputFile),
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING))) {

            writer.println("=== ANÁLISIS COMPLETO CON CONTENIDO ===");
            writer.println("Backend: " + backendPath);
            writer.println("Frontend: " + angularPath);
            writer.println();

            // ========== BACKEND ==========
            writer.println("========== BACKEND (SPRING BOOT) ==========\n");

            // 1. Archivos de configuración (properties, yml, xml)
            writeFilesContent(rootBackend, writer, Arrays.asList("properties", "yml", "yaml", "xml"), "Archivos de configuración");

            // 2. Todas las clases Java (fuente)
            writer.println("\n=== CLASES JAVA (contenido completo) ===\n");
            List<Path> javaFiles = findFilesByExtension(rootBackend, "java");
            for (Path javaFile : javaFiles) {
                writer.println("📄 " + rootBackend.relativize(javaFile));
                writer.println("```java");
                String content = new String(Files.readAllBytes(javaFile), java.nio.charset.StandardCharsets.UTF_8);
                writer.println(content);
                writer.println("```\n");
            }

            // ========== FRONTEND ==========
            writer.println("\n========== FRONTEND (ANGULAR) ==========\n");
            if (Files.exists(rootAngular)) {
                // Archivos TypeScript (excepto node_modules, dist, etc.)
                writer.println("=== ARCHIVOS TYPESCRIPT (.ts) ===\n");
                List<Path> tsFiles = findFilesByExtension(rootAngular.resolve("src"), "ts");
                for (Path tsFile : tsFiles) {
                    writer.println("📄 " + rootAngular.relativize(tsFile));
                    writer.println("```typescript");
                    String content = new String(Files.readAllBytes(tsFile), java.nio.charset.StandardCharsets.UTF_8);
                    writer.println(content);
                    writer.println("```\n");
                }

                // Archivos HTML
                writer.println("=== ARCHIVOS HTML ===\n");
                List<Path> htmlFiles = findFilesByExtension(rootAngular.resolve("src"), "html");
                for (Path htmlFile : htmlFiles) {
                    writer.println("📄 " + rootAngular.relativize(htmlFile));
                    writer.println("```html");
                    String content = new String(Files.readAllBytes(htmlFile), java.nio.charset.StandardCharsets.UTF_8);
                    writer.println(content);
                    writer.println("```\n");
                }
            } else {
                writer.println("⚠️ No se encontró la carpeta del frontend en: " + angularPath);
            }

            writer.println("\n=== FIN DEL ANÁLISIS ===");
        }
    }

    private static List<Path> findFilesByExtension(Path root, String extension) throws IOException {
        List<Path> result = new ArrayList<>();
        if (!Files.exists(root)) return result;
        try (Stream<Path> walk = Files.walk(root)) {
            walk.filter(p -> !Files.isDirectory(p) && p.toString().endsWith("." + extension))
                .forEach(result::add);
        }
        return result;
    }

    private static void writeFilesContent(Path root, PrintWriter writer, List<String> extensions, String title) throws IOException {
        writer.println("=== " + title + " ===");
        for (String ext : extensions) {
            List<Path> files = findFilesByExtension(root, ext);
            for (Path file : files) {
                writer.println("📄 " + root.relativize(file));
                writer.println("```" + ext);
                String content = new String(Files.readAllBytes(file), java.nio.charset.StandardCharsets.UTF_8);
                writer.println(content);
                writer.println("```\n");
            }
        }
    }
}