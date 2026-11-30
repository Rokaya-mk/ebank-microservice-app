package org.sid.ebankchatbot.agents;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.ai.session.advisor.SessionMemoryAdvisor;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Service;


@Service
public class EbankAIAgent {
    private ChatClient chatClient;
    private static final String SYSTEM_PROMPT = """
            Vous etes un assistant qui se charge de répondre au question 
            de l'utilisateur en fonction du contexte fourni.
            si aucune contexte n'est fourni , repond avec JE NE SAIS PAS
            """;

    public EbankAIAgent(
            ChatClient.Builder chatClient,
            SessionService sessionService,
            ToolCallbackProvider tools
    ) {
        this.chatClient = chatClient
                .defaultSystem(SYSTEM_PROMPT)
                .defaultAdvisors(
                        SessionAdvisors.builder(sessionService).build()
                )
                .defaultTools(tools)
                .build();
    }

    public String chat(String message, String sessionId) {

        return this.chatClient.prompt()
                .user(message)
                .advisors(a -> a.param(SessionMemoryAdvisor.SESSION_ID_CONTEXT_KEY, sessionId))
                .call()
                .content();
    }
}
