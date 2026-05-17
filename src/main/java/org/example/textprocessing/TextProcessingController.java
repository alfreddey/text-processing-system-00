package org.example.textprocessing;

import org.example.fileprocessing.FileProcessingService;
import org.example.textprocessing.dto.TextSearchResponse;

import java.util.List;

public class TextProcessingController {
    private final FileProcessingService fileProcessingService;

    TextProcessingController(FileProcessingService fileProcessingService) {
        this.fileProcessingService = fileProcessingService;
    }

    public TextSearchResponse textSearch(String filePath, String searchTerm) {
        List<String> fileContent = fileProcessingService.getLines(filePath);
        System.out.println(fileProcessingService.searchTerm(searchTerm, fileContent));
        return null;
    }

    public static void main() {
        new TextProcessingController(new FileProcessingService()).textSearch("pom.xml", "25");
    }
}
