package org.example.textprocessing;

import org.example.textprocessing.dto.TextReplacementResponse;

import java.util.List;

public class TextProcessingController {
    private final TextProcessingService textProcessingService;
    private final FileProcessingService fileProcessingService;

    public TextProcessingController(TextProcessingService textProcessingService, FileProcessingService fileProcessingService) {
        this.textProcessingService = textProcessingService;
        this.fileProcessingService = fileProcessingService;
    }

    public TextReplacementResponse textReplacement(String filePath, String targetText, String replacementText) {
        List<String> fileContent = fileProcessingService.getLines(filePath);
        List<String> editedText = textProcessingService.replaceText(targetText, replacementText, fileContent);
        fileProcessingService.writeLines(filePath + "(edited)", editedText);
        return new TextReplacementResponse(editedText);
    }
}
