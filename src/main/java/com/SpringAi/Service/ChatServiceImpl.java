package com.SpringAi.Service;

import com.SpringAi.entity.Tut;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.stereotype.Service;

@Service
public class ChatServiceImpl implements ChatService{

    private ChatClient chatClient;

    public ChatServiceImpl(ChatClient.Builder builder){
//        return builder
//                .defaultSystem("you are a coding assistant").build();
        this.chatClient=builder.build();
    }

    @Override
    public String chat(String query) {

        String promptResponse="who is the president of USA?";
//        LLM call for response

//       String response = chatClient
//               .prompt()
//               .user(promptResponse)
//               .system("he is not a good president")
//               .call()
//               .content();

//        Prompt prompt=new Prompt();
//
//        String response=chatClient
//                .prompt(promptResponse)
//                .call()
//                .content();

//        chatResponse

//        var response=chatClient
//                .prompt(promptResponse)
//                .call()
//                .chatResponse()
//                .getMetadata();
//
//        System.out.println(response);
//
//        return "";

//         normal way

//        Tut response=chatClient
//                .prompt(query)
//                .call()
//                .entity(Tut.class);
//
//
//     return response;



//        Prompt res=new Prompt(query, OpenAiChatOptions.builder()
//                .temperature(0.3)
//                .maxTokens(100)
//                .build());


        Prompt res=new Prompt(query, OpenAiChatOptions.builder()
                .temperature(0.3)
                .maxTokens(100)
                .build());



        var response=chatClient
                .prompt(query)
                .call()
                .content();


   return response;


    }
}
