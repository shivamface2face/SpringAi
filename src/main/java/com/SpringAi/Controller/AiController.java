package com.SpringAi.Controller;

import com.SpringAi.Service.ChatServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;


@RestController
public class AiController {

    private ChatServiceImpl chatService;

    public AiController (ChatServiceImpl chatService){
        this.chatService=chatService;
    }


    @GetMapping("/api")
    public ResponseEntity<String> chatTemplate(
            @RequestParam(value = "q", required = true) String query){

        return ResponseEntity.ok(
                chatService.chatTemplate(query)
        );
    }
    @GetMapping("/api/stream")
    public ResponseEntity<Flux<String>>chatTemplateStream(
            @RequestParam (value = "q",required = true)String query
    ){
        return ResponseEntity.ok(this.chatService.streamChat(query));
    }


}
