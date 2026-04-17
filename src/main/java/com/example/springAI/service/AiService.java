package com.example.springAI.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AiService {
  private final ChatClient chatClient;
  public AiService(ChatClient.Builder builder){
    this.chatClient = builder.build();
  }
  public String getMotivation(String topic){
    return chatClient.prompt().user("Meaning of Shubham :"+topic).call()
            .content();
  }
}
