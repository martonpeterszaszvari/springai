package com.springai;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClientRequest;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.ai.chat.client.advisor.api.CallAdvisorChain;
import org.springframework.stereotype.Component;

import org.springframework.ai.chat.client.advisor.api.CallAdvisor;

@Component
@Slf4j
public class ChatTimingAdvisor implements CallAdvisor {
    @Override
    public ChatClientResponse adviseCall(
            ChatClientRequest request,
            CallAdvisorChain chain) {

        // Before the model call
        long start = System.currentTimeMillis();

        log.debug("Intercepting AI request");

        // Continue the chain
        ChatClientResponse response = chain.nextCall(request);

        // After the model call
        long duration = System.currentTimeMillis() - start;

        log.debug("AI response took {}ms", duration);

        return response;
    }

    @Override
    public String getName() {
        return "ChatTimingAdvisor";
    }

    @Override
    public int getOrder() {
        return 0;
    }
}
