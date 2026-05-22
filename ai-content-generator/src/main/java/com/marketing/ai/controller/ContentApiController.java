package com.marketing.ai.controller;

import com.marketing.ai.model.ContentRequest;
import com.marketing.ai.model.ContentResponse;
import com.marketing.ai.model.GeneratedContent;
import com.marketing.ai.service.ContentGeneratorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/content")
public class ContentApiController {
    private static final Logger log = LoggerFactory.getLogger(ContentApiController.class);
    private final ContentGeneratorService service;

    public ContentApiController(ContentGeneratorService service) {
        this.service = service;
    }

    @PostMapping("/generate")
    public ResponseEntity<ContentResponse> generateContent(@RequestBody ContentRequest request) {
        try {
            GeneratedContent content = service.generateContent(request);
            ContentResponse response = new ContentResponse(
                    content.getId(),
                    content.getContentType(),
                    content.getGeneratedText(),
                    content.getTopic(),
                    content.getStatus(),
                    "Content generated successfully",
                    true
            );
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error in generateContent: ", e);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ContentResponse(null, request.getContentType(), null, request.getTopic(),
                            "FAILED", e.getMessage(), false));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<GeneratedContent> getContent(@PathVariable Long id) {
        Optional<GeneratedContent> content = service.getContent(id);
        return content.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<GeneratedContent>> getAllContent() {
        List<GeneratedContent> contents = service.getAllContent();
        return ResponseEntity.ok(contents);
    }

    @GetMapping("/type/{contentType}")
    public ResponseEntity<List<GeneratedContent>> getContentByType(@PathVariable String contentType) {
        List<GeneratedContent> contents = service.getContentByType(contentType);
        return ResponseEntity.ok(contents);
    }

    @GetMapping("/search")
    public ResponseEntity<List<GeneratedContent>> searchContent(@RequestParam String keyword) {
        List<GeneratedContent> contents = service.searchContent(keyword);
        return ResponseEntity.ok(contents);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContent(@PathVariable Long id) {
        service.deleteContent(id);
        return ResponseEntity.noContent().build();
    }
}
