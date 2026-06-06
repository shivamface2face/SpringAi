package com.SpringAi.Service;

import com.SpringAi.Tool.SimpledatetimeTool;
import com.SpringAi.entity.Tut;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;

import java.util.logging.Logger;

@Service
@Slf4j
public class ChatServiceImpl implements ChatService{

    private ChatClient chatClient;


    public ChatServiceImpl(ChatClient.Builder builder){
        this.chatClient=builder.build();
    }



//    chat Method from LLm model
//    chatClient will LLm
    @Override
    public String chat(String query) {
//        log.info("calling the LLM tool");
//        log.info("get the current date and time");
        return  chatClient
                .prompt()
                .tools(new SimpledatetimeTool())
                .user(query)
                .call()
                .content();

    }
}
