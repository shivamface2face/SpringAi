package com.SpringAi.Service;

import com.SpringAi.entity.Tut;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ext.javatime.ser.DurationSerializer;
import org.springframework.core.io.Resource;

import javax.validation.Valid;
import java.util.Map;

@Service
public class ChatServiceImpl implements ChatService {

    private ChatClient chatClient;

    @Value("classpath:Prompts/user_message.st")
    private Resource resourceUserMessage;

    public ChatServiceImpl(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @Override
    public String chat(String query) {
        return "";
    }


//    @Override
//    public String chat(String query) {
//
//        String promptResponse="who is the president of USA?";
//
//        Prompt prompt=new Prompt(query);
//
//        String qr="As a expert coder in java and spring boot :{query}";
//

    /// /        String qr="As a expert coder in java and spring boot "+query;
//
//        String res=chatClient
//                .prompt()
//                .user(q->q.text(qr).param("query",query))
//                .call()
//                .content();
//
//
//
//     return res;
//
//
//
//
//
//    }
    @Override
    public String chatTemplate() {
////       first step
//     PromptTemplate res=PromptTemplate.builder().template("what is tech name{}? tell me about example{}?").build();
////      render
//    String renderExample=res.render(
//            Map.of(
//                    "name","java",
//                    "example","spring boot"
//            ));
////    prompt
//
//     Prompt prompt=new Prompt(renderExample);

//       role based template
//
//       var systemPromptTemplate= SystemPromptTemplate.builder()
//               .template("you are a expert coder in java and spring boot")
//               .build();
//       var sytemMessage=systemPromptTemplate.createMessage();
//
//       var userPromptTemplate=PromptTemplate.builder().template("what is tech name{}? tell me about example{}?").build();
//       var userMessage=userPromptTemplate.createMessage(Map.of(
//               "name","java",
//               "example","spring boot"
//       ));
//
////    Prompt prompt= new Prompt(systemPromptTemplate,userMessage);
//       Prompt prompt = new Prompt(java.util.List.of(sytemMessage, userMessage));


//

//       fluent api

//
//       String java = "java";
//       return this.chatClient
//            .prompt()
//            .system(system->
//                    system.text("you are a good coder in java and spring boot"))
//               .user(user->
//                       user.text("what is tech name{}? tell me about example{}?")
//                               .param("name", "java")
//                               .param("example", "spring boot"))
//
//               .call()
//               .content();

//        external file resourceUserMessage store

        String java = "java";
        return this.chatClient
                .prompt()
                .system(system->
                        system.text("you are a good coder in java and spring boot"))
                .user(user->
                        user.text(resourceUserMessage)
                                .param("name", "java")
                                .param("example", "spring boot"))

                .call()
                .content();




    }



}
