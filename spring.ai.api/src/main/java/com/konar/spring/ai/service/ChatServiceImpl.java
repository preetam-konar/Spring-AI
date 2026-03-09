package com.konar.spring.ai.service;

import com.konar.spring.ai.entity.Tut;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatServiceImpl implements ChatService {

    private ChatClient openAiChatClient;

    public ChatServiceImpl(@Qualifier("openAiChatClient") ChatClient openAiChatClient) {
        this.openAiChatClient = openAiChatClient;
    }


    @Override
    public String chat(String query) {
        return openAiChatClient
                .prompt(query)
                .call()
                .content();
    }

    @Override
    public List<Tut> chatCustomEntity(String q) {
        Prompt prompt = new Prompt(q);

        var result = openAiChatClient
                .prompt(prompt)
                .call()
                .entity(new ParameterizedTypeReference<List<Tut>>() {
                });

        return result;
    }
}
