package org.example.fileprocessing;

import java.io.BufferedReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

public class FileProcessingService {
    public List<String> getLines(String path) {
        Path filePath = Path.of(path);
        try (BufferedReader reader = Files.newBufferedReader(filePath);
             Stream<String> lines = reader.lines();) {
            return lines.map(String::trim).toList();
        } catch (Exception e) {
            throw new RuntimeException("Failed to read file: " + path, e);
        }
    }

    public String searchTerm(String term, List<String> lines) {
        return lines.stream()
                .filter(line -> line.toLowerCase().contains(term.toLowerCase()))
                .findAny()
                .orElseThrow(() -> new RuntimeException("%s not found".formatted(term)));
    }
}
