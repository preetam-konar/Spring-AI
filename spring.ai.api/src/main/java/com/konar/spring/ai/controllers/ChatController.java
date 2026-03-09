package com.konar.spring.ai.controllers;

import com.konar.spring.ai.entity.Tut;
import com.konar.spring.ai.service.ChatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/chat")
public class ChatController {

    private ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping
    public ResponseEntity<String> chat(@RequestParam(value = "q", required = true) String q) {
        var resultResponse = chatService.chat(q);
        return ResponseEntity.ok(resultResponse);
    }

    @GetMapping(path = "/customEntity")
    public ResponseEntity<List<Tut>> customEntity(@RequestParam(value = "q", required = true) String q) {
        return ResponseEntity.ok(chatService.chatCustomEntity(q));
    }

}
