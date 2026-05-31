package com.SpringAi.Service;


import org.jspecify.annotations.Nullable;
import reactor.core.publisher.Flux;

public interface ChatService {

    public String chatTemplate(String query);

    Flux<String> streamChat(String query);
}
