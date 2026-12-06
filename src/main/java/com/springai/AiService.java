package com.springai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class AiService {

    private final ChatClient chatClient;
    private final Map<String, List<String>> promptMap = new HashMap<>();

    public AiService(ChatClient chatClient) {
        this.chatClient = chatClient;

        String firstPrompt = """
                You are a support agent for the Spring framework.
                Answer clearly and always include a link to the
                relevant official docs when one exists,
                never inventing URLs.
                """;

        promptMap.put("SystemPrompt", List.of(firstPrompt));
    }

    public String chat(String message) {

        List<String> promptList = promptMap.computeIfAbsent(
                "UserPrompt", key -> new ArrayList<>());

        promptList.add(message);

        List<Message> messageList = new ArrayList<>();

        promptMap.get("SystemPrompt").forEach(
                msg -> messageList.add(new SystemMessage(msg)));

        promptMap.get("UserPrompt").forEach(
                msg -> messageList.add(new UserMessage(msg)));

        return chatClient.prompt(new Prompt(messageList))
                .call()
                .content();
    }
}