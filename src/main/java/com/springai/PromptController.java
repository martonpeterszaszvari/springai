package com.springai;


import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.api.CallAdvisorChain;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chat")
public class PromptController {

    private final AiService aiService;

    public PromptController(AiService aiService) {
        this.aiService = aiService;
    }

    @GetMapping("/chat")
    public String chat(@RequestBody String prompt){
        return aiService.chat(prompt);
    }

}
