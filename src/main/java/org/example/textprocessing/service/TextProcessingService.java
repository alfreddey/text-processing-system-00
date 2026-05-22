package org.example.textprocessing.service;

import java.util.List;

public class TextProcessingService {
    public String searchTerm(String term, List<String> linesOfText) {
        return linesOfText.stream()
                .filter(line -> line.toLowerCase().contains(term.toLowerCase()))
                .findAny()
                .orElseThrow(() -> new RuntimeException("%s not found".formatted(term)));
    }

    public List<String> replaceText(String targetText, String replacementText, List<String> linesOfText) {
        return linesOfText.stream()
                .map(line -> line.replace(targetText, replacementText))
                .toList();
    }
}
