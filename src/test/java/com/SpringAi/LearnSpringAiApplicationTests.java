package com.SpringAi;

import com.SpringAi.Service.ChatService;
import com.SpringAi.Service.DataLoader;
import com.SpringAi.Service.DataTransformer;
import com.SpringAi.helper.Helper;
import org.junit.jupiter.api.Test;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOError;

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
	@Autowired
	private DataLoader dataLoader;
	@Autowired
	private DataTransformer dataTransformer;

	@Autowired
	private VectorStore vectorStore;
	@Test
	void saveDataToVectorDatabase(){
		System.out.println("saving data to database");
		this.chatService.saveData(Helper.getData());
		System.out.println("data is saved successfully");
	}

	@Test
	void testDatalLoader(){
       var  doucment= dataLoader.loadDatafromJson();
		System.out.println(doucment.size());
		doucment.forEach(documentss -> System.out.println(documentss));
	}
	@Test
	void testPdfDataLoader(){
		var pdfDocument=dataLoader.loadDatafromPdf();
		System.out.println(pdfDocument.size());
		pdfDocument.forEach(pdf-> System.out.println(pdf));
		System.out.println("----------------");
		System.out.println("data reader now transforming the data");
		var transformedDocument = this.dataTransformer.transformData(pdfDocument);
		System.out.println(transformedDocument.size());

//		going to save the db

		this.vectorStore.add(pdfDocument);
	}

}
