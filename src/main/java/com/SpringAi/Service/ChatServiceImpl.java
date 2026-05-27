package com.SpringAi.Service;

import com.SpringAi.entity.Tut;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;

@Service
public class ChatServiceImpl implements ChatService{

    private ChatClient chatClient;

    public ChatServiceImpl(ChatClient.Builder builder){
        this.chatClient=builder.build();
    }

    @Override
    public String chat(String query) {

        String promptResponse="who is the president of USA?";

        Prompt prompt=new Prompt(query);

        String qr="As a expert coder in java and spring boot :{query}";

//        String qr="As a expert coder in java and spring boot "+query;

        String res=chatClient
                .prompt()
                .user(q->q.text(qr).param("query",query))
                .call()
                .content();



     return res;





    }
}
