package com.SpringAi.Service;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.core.io.Resource;



@Service
public class ChatServiceImpl implements ChatService {

    private final ChatClient chatClient;

    @Value("classpath:Prompts/user_message.st")
    private Resource resourceUserMessage;

    public ChatServiceImpl(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @Override
    public String chatTemplate(String query,String userID) {

        return this.chatClient
                .prompt()
                .advisors(advisorSpec -> advisorSpec.param(ChatMemory.CONVERSATION_ID,userID))
                .system(system ->
                        system.text(
                                "you are a good coder in java and spring boot"
                        ))
                .user(user ->
                        user.text(this.resourceUserMessage)
                                .param("name", query)
                                .param("example", "spring boot"))
                .call()
                .content();
    }
}