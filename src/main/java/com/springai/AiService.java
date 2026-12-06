package com.springai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.StructuredOutputValidationAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.stereotype.Service;
import org.springframework.ai.chat.client.advisor
        .StructuredOutputValidationAdvisor;

@Service
public class AiService {

    private final ChatClient chatClient;

    public AiService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public SpringAnswer chat(String message, String conversationId) {

        return chatClient.prompt()
                .system("""
                        You are a support agent for the Spring framework.
                        Answer clearly and always include a link to the
                        relevant official docs when one exists,
                        never inventing URLs.
                        """)
                .user(message)
                .advisors(advisor -> advisor.param(
                        ChatMemory.CONVERSATION_ID,
                        conversationId
                ))
                .call()
                .entity(SpringAnswer.class,
                        ChatClient.EntityParamSpec::validateSchema);
    }
}