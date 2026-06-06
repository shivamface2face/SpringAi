package com.SpringAi.Service;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.rag.advisor.RetrievalAugmentationAdvisor;
import org.springframework.ai.rag.generation.augmentation.ContextualQueryAugmenter;
import org.springframework.ai.rag.preretrieval.query.transformation.RewriteQueryTransformer;
import org.springframework.ai.rag.preretrieval.query.transformation.TranslationQueryTransformer;
import org.springframework.ai.rag.retrieval.join.ConcatenationDocumentJoiner;
import org.springframework.ai.rag.retrieval.search.VectorStoreDocumentRetriever;
import org.springframework.ai.vectorstore.SearchRequest;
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

        private Logger logger = LoggerFactory.getLogger("chat Memory implimentation class "+ChatServiceImpl.class);


    @Value("classpath:Prompts/user_message.st")
    private Resource resourceUserMessage;
    @Value("classpath:Prompts/system-message.st")
    private Resource systemMessage;

    private final VectorStore vectorStore;

    // Inject ChatClient.Builder, not ChatClient directly
    public ChatServiceImpl(ChatClient.Builder chatClientBuilder, VectorStore vectorStore) {
        this.vectorStore = vectorStore;
        this.chatClient = chatClientBuilder.build();
    }

    @Override
    public String chatTemplate(String query,String userID) {

//        load the data from vector store

//        SearchRequest searchRequest=SearchRequest
//                                    .builder()
//                                  .topK(5)
//                .similarityThreshold(0.6)
//                .query(query)
//                                 .build();
//
//      List<Document> documentList=this.vectorStore.similaritySearch(searchRequest);
//
////        similar search in vector
//        List<String> document =documentList.stream().map(Document::getText).toList();
//         String context= String.join(",",document);
//
//         logger.info("context from vector store "+context);

//        pass in context to the prompt

//        advance rag

        var advisor= RetrievalAugmentationAdvisor.builder()
                .documentRetriever(VectorStoreDocumentRetriever.
                builder()
                        .vectorStore(this.vectorStore)
                                .topK(3)
                                .similarityThreshold(0.5)
                                .build()
                        )
                .queryAugmenter(ContextualQueryAugmenter.builder().allowEmptyContext(true).build())
                .build();



        return this.chatClient
                .prompt()
//                .advisors(advisorSpec -> advisorSpec.param(ChatMemory.CONVERSATION_ID,userID))
//                .system(system ->
//                        system.text(
//                                this.systemMessage
//                        ).param("document", context))
//                .advisors(new QuestionAnswerAdvisor(vectorStore))
//                .advisors(QuestionAnswerAdvisor.builder(vectorStore).searchRequest(SearchRequest.builder().topK(3).similarityThreshold(0.5).build()).build())
                .advisors(advisor)
                .user(user ->
                        user.text(this.resourceUserMessage)
                                .param("query", query))
                .call()
                .content();
    }

    @Override
    public void saveData(List<String> list) {
      List<Document>documentList= list.stream().map(Document::new).toList();
      this.vectorStore.add(documentList);
    }

    @Override
    public String getResponse(String query) {

//        adviosr
//  1-       pre retrival query transformation
        var advisor=RetrievalAugmentationAdvisor.builder()
                .queryTransformers(
                        RewriteQueryTransformer.builder()
                                .chatClientBuilder(chatClient.mutate().clone())
                                .build(),
                        TranslationQueryTransformer.builder().chatClientBuilder(chatClient.mutate().clone()).targetLanguage("en").build()
                )

                //  2-       doucment retrival
                .documentRetriever(
                        VectorStoreDocumentRetriever.builder()
                                .vectorStore(vectorStore)
                                .topK(3)
                                .similarityThreshold(0.5)
                                .build()
                )

//                 3- post retrival document processing

                .documentJoiner(new ConcatenationDocumentJoiner())
                .queryAugmenter(ContextualQueryAugmenter.builder().build())
                .build();




//        call to LLM
        return chatClient
                .prompt()
                .user(resourceUserMessage)
                .advisors(advisor)
                .call()
                .content();
    }
}