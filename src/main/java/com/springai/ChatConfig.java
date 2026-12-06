package com.springai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatConfig {

    @Bean
    public ChatClient chatClient(
            OllamaChatModel chatModel,
            ChatTimingAdvisor timingAdvisor) {

        return ChatClient.builder(chatModel)
                .defaultAdvisors(timingAdvisor)
                .build();
    }
}
