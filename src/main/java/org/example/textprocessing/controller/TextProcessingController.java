package org.example.textprocessing.controller;

import org.example.textprocessing.dto.TextMatchResponse;
import org.example.textprocessing.dto.TextReplacementResponse;
import org.example.textprocessing.service.FileProcessingService;
import org.example.textprocessing.service.TextProcessingService;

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
        int dot = filePath.lastIndexOf('.');
        String editedPath = filePath.substring(0, dot) + "-(edited)" + filePath.substring(dot);
        fileProcessingService.writeLines(editedPath, editedText);
        return new TextReplacementResponse(editedText);
    }

    public TextMatchResponse textMatchResponse(String filePath, String targetText) {
        return null;
    }
}
