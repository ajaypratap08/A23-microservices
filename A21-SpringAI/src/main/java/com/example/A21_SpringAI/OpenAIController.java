package com.example.A21_SpringAI;

import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OpenAIController {

    private OpenAiChatModel chatModel;
    public OpenAIController(OpenAiChatModel chatModel){
        this.chatModel = chatModel;
    }
    @GetMapping("/api/{message}")
    public String getQuestion(@PathVariable String message){
        String responce = chatModel.call(message);
        return responce;
    }
}
