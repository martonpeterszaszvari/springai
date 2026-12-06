package com.springai;

import com.springai.ChatTimingAdvisor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.api.Advisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class ChatConfig {

    @Bean
    public ChatMemory chatMemory() {
        return MessageWindowChatMemory.builder()
                .maxMessages(20)
                .build();
    }

    @Bean
    public MessageChatMemoryAdvisor memoryAdvisor(
            ChatMemory chatMemory) {

        return MessageChatMemoryAdvisor.builder(chatMemory)
                .order(10)
                .build();
    }

    @Bean
    public ChatClient chatClient(
            OllamaChatModel chatModel,
            List<Advisor> advisors) {

        return ChatClient.builder(chatModel)
                .defaultAdvisors(advisors)
                .build();
    }
}