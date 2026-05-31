package com.SpringAi.Service;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.core.io.Resource;
import reactor.core.publisher.Flux;


@Service
public class ChatServiceImpl implements ChatService {

    private final ChatClient chatClient;

    @Value("classpath:Prompts/user_message.st")
    private Resource resourceUserMessage;

    public ChatServiceImpl(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @Override
    public String chatTemplate(String query) {

        return this.chatClient
                .prompt()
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

    @Override
    public Flux<String> streamChat(String query) {
        return chatClient
                .prompt()
                .system(system ->system.text("you are a python dev"))
                .user(user ->user.text(this.resourceUserMessage).param("name",query).param("example","gen ai"))
                .stream()
                .content();
    }
}