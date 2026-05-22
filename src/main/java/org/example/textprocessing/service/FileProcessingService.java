package org.example.textprocessing.service;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

public class FileProcessingService {
    public List<String> getLines(String sourcePath) {
        Path filePath = Path.of(sourcePath);
        try (BufferedReader reader = Files.newBufferedReader(filePath);
             Stream<String> lines = reader.lines();) {
            return lines.map(String::trim).toList();
        } catch (IOException e) {
            throw new RuntimeException("Failed to read file: " + sourcePath, e);
        }
    }

    public void writeLines(String destPath, List<String> linesOfText) {
        try (BufferedWriter writer = Files.newBufferedWriter(Path.of(destPath))) {
            for (String line : linesOfText) {
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to write file: " + destPath, e);
        }
    }
}
