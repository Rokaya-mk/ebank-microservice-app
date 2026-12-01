package org.sid.ebankchatbot.controllers;
import org.sid.ebankchatbot.agents.EbankAIAgent;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.session.advisor.SessionMemoryAdvisor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EbankChatBotRestController {
    private EbankAIAgent ebankAIAgent;

    public EbankChatBotRestController(EbankAIAgent ebankAIAgent) {
        this.ebankAIAgent = ebankAIAgent;
    }

    @GetMapping(value = "/chat",produces = MediaType.TEXT_PLAIN_VALUE)
    public String chat(@RequestParam String message, @RequestParam(defaultValue = "hello") String sessionId) {

        return ebankAIAgent.chat(message,sessionId) ;
    }
}
