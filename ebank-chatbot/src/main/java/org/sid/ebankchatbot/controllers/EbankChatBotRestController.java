package org.sid.ebankchatbot.controllers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EbankChatBotRestController {
    private ChatClient chatClient;

    public EbankChatBotRestController(ChatClient.Builder chatClient) {
        this.chatClient = chatClient.build();
    }

    @GetMapping("/chat")
    public String chat(@RequestParam(name = "query", defaultValue = "hello") String query){
        return chatClient.prompt(query).call().content();
    }
}
