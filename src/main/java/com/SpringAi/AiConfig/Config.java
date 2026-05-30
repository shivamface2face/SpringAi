package com.SpringAi.AiConfig;

import com.SpringAi.Advisor.TokenPrintAdvisor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SafeGuardAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class Config {

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder) {

        return builder
                .defaultAdvisors(
//                        new SimpleLoggerAdvisor(),
                        new TokenPrintAdvisor(),
                        new SafeGuardAdvisor(List.of("games"))
                )
                .build();
    }
}
