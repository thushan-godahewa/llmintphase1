package tsg.dev.llmintphase1.controllers;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import tsg.dev.llmintphase1.ai.ChatAssistant;

@RestController
public class ChatAssistController {

     @Autowired
    private ChatAssistant chatAssistant;

    @GetMapping(value = "/ask-question", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public String askQuestion(@RequestParam(value = "question", defaultValue = "How are you") String question) {
        return chatAssistant.chat(UUID.randomUUID().toString(), question);
    }
}
