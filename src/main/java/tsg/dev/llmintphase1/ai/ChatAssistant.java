package tsg.dev.llmintphase1.ai;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ChatAssistant {

    private static final Logger logger = LoggerFactory.getLogger(ChatAssistant.class);

    public static final String CHAT_MEMORY_CONVERSATION_ID_KEY = "chat_memory_conversation_id";
    public static final String CHAT_MEMORY_RETRIEVE_SIZE_KEY = "chat_memory_response_size";

    private final ChatClient chatClient;

    public ChatAssistant(ChatClient.Builder modelBuilder) {
        this.chatClient = modelBuilder.build();
    }

    public String chat(String chatId, String userMessageContent) {
        logger.info("Received question: {}", userMessageContent);
        return this.chatClient.prompt(userMessageContent)
                .user(userMessageContent)
                .advisors(a -> a
                        .param(CHAT_MEMORY_CONVERSATION_ID_KEY, chatId)
                        .param(CHAT_MEMORY_RETRIEVE_SIZE_KEY, 100))
                .call().content();
    }

}
