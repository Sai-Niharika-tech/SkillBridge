package com.skillgapanalyzer.service;

import com.skillgapanalyzer.ai.AIResponseParser;
import com.skillgapanalyzer.ai.GeminiClient;
import com.skillgapanalyzer.ai.PromptBuilder;
import com.skillgapanalyzer.util.SkillExtractor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ResumeService {

    private final SkillExtractor skillExtractor;
    private final GeminiClient geminiClient;
    private final AIResponseParser aiResponseParser;
    private final PromptBuilder promptBuilder;

    /**
     * Main entry point. Tries Gemini PDF extraction first,
     * then falls back to text-based Gemini, then pattern matching.
     */
    public List<String> extractSkillsFromResume(MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Resume file is empty or missing");
        }

        log.info("=== Resume extraction started ===");
        log.info("File: name={}, size={} bytes, contentType={}",
                file.getOriginalFilename(),
                file.getSize(),
                file.getContentType());

        byte[] pdfBytes = file.getBytes();

        // ── ATTEMPT 1: Send PDF directly to Gemini ──────────────────
        log.info("Attempt 1: Gemini PDF extraction");
        try {
            String prompt = promptBuilder.buildPdfSkillExtractionPrompt();
            String aiResponse = geminiClient.generateContentWithPdf(pdfBytes, prompt);

            log.debug("Gemini PDF raw response:\n{}", aiResponse);

            List<String> skills = aiResponseParser.parseSkillList(aiResponse);

            if (skills.size() >= 3) {
                log.info("✅ Gemini PDF extraction SUCCESS: {} skills found: {}",
                        skills.size(), skills);
                return skills;
            }

            log.warn("Gemini PDF returned too few skills ({}), trying text fallback",
                    skills.size());

        } catch (Exception e) {
            log.warn("Gemini PDF attempt failed: {}", e.getMessage());
        }

        // ── ATTEMPT 2: Extract text, send text to Gemini ────────────
        log.info("Attempt 2: Gemini text-based extraction");
        try {
            String resumeText = extractRawText(pdfBytes);
            log.debug("Extracted raw text ({} chars)", resumeText.length());

            if (resumeText.length() > 100) {
                String prompt = promptBuilder.buildTextSkillExtractionPrompt(resumeText);
                String aiResponse = geminiClient.generateContent(prompt);

                log.debug("Gemini text raw response:\n{}", aiResponse);

                List<String> skills = aiResponseParser.parseSkillList(aiResponse);

                if (skills.size() >= 3) {
                    log.info("✅ Gemini text extraction SUCCESS: {} skills: {}",
                            skills.size(), skills);
                    return skills;
                }

                log.warn("Gemini text returned too few skills ({}), trying pattern matching",
                        skills.size());
            } else {
                log.warn("Extracted text too short ({} chars), skipping text Gemini attempt",
                        resumeText.length());
            }

        } catch (Exception e) {
            log.warn("Gemini text attempt failed: {}", e.getMessage());
        }

        // ── ATTEMPT 3: Local pattern matching ───────────────────────
        log.info("Attempt 3: Local pattern matching fallback");
        try {
            String resumeText = extractRawText(pdfBytes);
            List<String> skills = skillExtractor.extractFromText(resumeText);
            log.info("✅ Pattern matching found {} skills: {}", skills.size(), skills);
            return skills;
        } catch (Exception e) {
            log.error("All extraction methods failed: {}", e.getMessage());
            return List.of();
        }
    }

    /**
     * Reads raw text from PDF bytes using PDFBox 2.x.
     */
    private String extractRawText(byte[] pdfBytes) {
        try {
            org.apache.pdfbox.pdmodel.PDDocument doc =
                    org.apache.pdfbox.pdmodel.PDDocument.load(pdfBytes);

            if (doc.isEncrypted()) {
                log.warn("PDF is encrypted, cannot extract text");
                doc.close();
                return "";
            }

            org.apache.pdfbox.text.PDFTextStripper stripper =
                    new org.apache.pdfbox.text.PDFTextStripper();
            stripper.setSortByPosition(true);

            String text = stripper.getText(doc);
            doc.close();

            log.debug("PDFBox extracted {} characters from {} pages",
                    text.length(), doc.getNumberOfPages());
            return text;

        } catch (Exception e) {
            log.warn("PDFBox text extraction failed: {}", e.getMessage());
            // Last resort: try reading raw bytes as string
            return new String(pdfBytes);
        }
    }

    /**
     * Validates and normalizes manually entered skills.
     */
    public List<String> processManualSkills(List<String> skills) {
        if (skills == null || skills.isEmpty()) return List.of();
        return skillExtractor.validateAndNormalize(skills);
    }
}