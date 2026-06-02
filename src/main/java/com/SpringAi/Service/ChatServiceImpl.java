package com.SpringAi.Service;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.core.io.Resource;
import org.springframework.ai.document.Document;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class ChatServiceImpl implements ChatService {

    private final ChatClient chatClient;

    @Value("classpath:Prompts/user_message.st")
    private Resource resourceUserMessage;

    private final VectorStore vectorStore;

    // Inject ChatClient.Builder, not ChatClient directly
    public ChatServiceImpl(ChatClient.Builder chatClientBuilder, VectorStore vectorStore) {
        this.vectorStore = vectorStore;
        this.chatClient = chatClientBuilder.build();
    }

    @Override
    public String chatTemplate(String query,String userID) {

        return this.chatClient
                .prompt()
                .advisors(advisorSpec -> advisorSpec.param(ChatMemory.CONVERSATION_ID,userID))
                .system(system ->
                        system.text(
                                "you are a good coder in java and spring boot"
                        ))
                .user(user ->
                        user.text(this.resourceUserMessage)
                                .param("name", query)
                                .param("example", "spring boot"))
                .call()
                .content();
    }

    @Override
    public void saveData(List<String> list) {
      List<Document>documentList= list.stream().map(Document::new).toList();
      this.vectorStore.add(documentList);
    }
}