package com.SpringAi.Controller;

import com.SpringAi.Service.ChatServiceImpl;
import com.SpringAi.entity.Tut;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class AiController {

//    private final ChatClient client;
//
//    public AiController(ChatClient.Builder builder){
//        this.client = builder.build();
//    }

//    @GetMapping("/api")
//    public ResponseEntity<String> chat(@RequestParam(value = "q", required = true) String query){
//        var chatResponse = client.prompt(query).call().content();
//        return ResponseEntity.ok(chatResponse);
//    }


    private ChatServiceImpl chatService;

    public AiController (ChatServiceImpl chatService){
        this.chatService=chatService;
    }


    @GetMapping("/api")
    public ResponseEntity<String> chat(@RequestParam(value = "q", required = true) String query){

        return ResponseEntity.ok(chatService.chat(query));
    }

//
//    @GetMapping("/api")
//    public ResponseEntity<String> chat(@RequestParam(value = "q", required = true) String query){
//
//        return ResponseEntity.ok(chatService.chat(query));
//    }
}
