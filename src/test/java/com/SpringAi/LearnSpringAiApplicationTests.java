package com.SpringAi;

import com.SpringAi.Service.ChatService;
import com.SpringAi.helper.Helper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class LearnSpringAiApplicationTests {

//	@Autowired
//	private ChatService chatService;

//	@Test
//	void contextLoads() {
//	}
//	@Test
//	void chatTemplate(){
//		System.out.println("template renderer");
//		org.junit.jupiter.api.Assertions.assertNotNull(chatService, "ChatService should be autowired");
//		Object output = this.chatService.chatTemplate(String query);
//		System.out.println(output);
//		org.junit.jupiter.api.Assertions.assertNotNull(output, "chatTemplate output should not be null");
//	}

//	@Test
//	void saveData(){
//		System.out.println("save data to vector store");
//		this.chatService.saveData(Helper.getData());
//		System.out.println("data saved successfully");
//	}

	@Autowired
	private  ChatService chatService;
	@Test
	void saveDataToVectorDatabase(){
		System.out.println("saving data to database");
		this.chatService.saveData(Helper.getData());
		System.out.println("data is saved successfully");
	}

}
