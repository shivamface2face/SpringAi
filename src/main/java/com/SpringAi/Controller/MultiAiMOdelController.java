//package com.SpringAi.Controller;
//
//import org.springframework.ai.chat.client.ChatClient;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
//
//
//@RestController
//public class MultiAiMOdelController {
//
//    private  ChatClient openAiChatModel;
//    private ChatClient ollamaChatModel;
//
//    public MultiAiMOdelController(ChatClient openAiChatModel ,ChatClient ollamaChatModel){
//        this.openAiChatModel = openAiChatModel;
//        this.ollamaChatModel=ollamaChatModel;
//    }
//
//    @GetMapping("/api")
//    public ResponseEntity<String> chat(@RequestParam(value = "q", required = true) String query){
//        var chatResponse = openAiChatModel.prompt(query).call().content();
//        return ResponseEntity.ok(chatResponse);
//    }
//}
