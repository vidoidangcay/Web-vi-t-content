package com.marketing.ai.controller;

import com.marketing.ai.model.ContentRequest;
import com.marketing.ai.model.GeneratedContent;
import com.marketing.ai.service.ContentGeneratorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/")
public class WebController {
    private static final Logger log = LoggerFactory.getLogger(WebController.class);
    private final ContentGeneratorService service;

    public WebController(ContentGeneratorService service) {
        this.service = service;
    }

    @GetMapping
    public String index(Model model) {
        List<GeneratedContent> recentContents = service.getAllContent();
        model.addAttribute("recentContents", recentContents.stream().limit(10).toList());
        model.addAttribute("contentTypes", new String[]{"BLOG_POST", "CAPTION", "EMAIL", "SLOGAN", "SEO"});
        model.addAttribute("tones", new String[]{"Professional", "Casual", "Formal", "Creative"});
        model.addAttribute("languages", new String[]{"en", "vi"});
        return "index";
    }

    @PostMapping("/generate")
    public String generateContent(@ModelAttribute ContentRequest request, RedirectAttributes redirectAttributes) {
        try {
            GeneratedContent content = service.generateContent(request);
            redirectAttributes.addFlashAttribute("success", "Content generated successfully!");
            return "redirect:/content/" + content.getId();
        } catch (Exception e) {
            log.error("Error generating content: ", e);
            redirectAttributes.addFlashAttribute("error", "Failed to generate content: " + e.getMessage());
            return "redirect:/";
        }
    }

    @GetMapping("/content/{id}")
    public String viewContent(@PathVariable Long id, Model model) {
        service.getContent(id).ifPresent(content -> {
            model.addAttribute("content", content);
            model.addAttribute("allContents", service.getAllContent());
        });
        return "content-detail";
    }

    @GetMapping("/search")
    public String searchContent(@RequestParam(required = false) String keyword, Model model) {
        List<GeneratedContent> results;
        if (keyword != null && !keyword.isEmpty()) {
            results = service.searchContent(keyword);
        } else {
            results = service.getAllContent();
        }
        model.addAttribute("contents", results);
        model.addAttribute("keyword", keyword);
        return "search-results";
    }

    @GetMapping("/type/{contentType}")
    public String filterByType(@PathVariable String contentType, Model model) {
        List<GeneratedContent> contents = service.getContentByType(contentType);
        model.addAttribute("contents", contents);
        model.addAttribute("contentType", contentType);
        return "content-by-type";
    }

    @PostMapping("/delete/{id}")
    public String deleteContent(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            service.deleteContent(id);
            redirectAttributes.addFlashAttribute("success", "Content deleted successfully!");
        } catch (Exception e) {
            log.error("Error deleting content: ", e);
            redirectAttributes.addFlashAttribute("error", "Failed to delete content");
        }
        return "redirect:/";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }

    @GetMapping("/api-docs")
    public String apiDocs() {
        return "api-docs";
    }
}
