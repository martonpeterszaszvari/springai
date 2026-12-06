package com.springai;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chat")
public class PromptController {

    private final AiService aiService;

    public PromptController(AiService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/{conversationId}")
    public SpringAnswer chat(
            @PathVariable String conversationId,
            @RequestBody String prompt) {

        return aiService.chat(prompt, conversationId);
    }
}