//package com.SpringAi.AiConfig;
//
//import org.springframework.ai.chat.client.ChatClient;
//import org.springframework.ai.chat.model.ChatModel;
//import org.springframework.ai.openai.OpenAiChatModel;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//@Configuration
//public class config {
//
//    @Bean(name = "openAiChatModel")
//    public ChatClient openAiChatModel(OpenAiChatModel openAiChatModel){
//       return ChatClient.builder(openAiChatModel).build();
//    }
//
//    @Bean(name = "ollamaChatModel")
//    public ChatClient ollamaChatModel(OllamaChatModel ollamaChatModel){
//        return ChatClient.builder(ollamaChatModel).build();
//    }
//}
//
