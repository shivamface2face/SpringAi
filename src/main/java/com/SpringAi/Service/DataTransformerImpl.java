package com.SpringAi.Service;

import org.springframework.ai.document.Document;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DataTransformerImpl implements DataTransformer{
    @Override
    public List<Document> transformData(List<Document> documentList) {
        var splitter=  new TokenTextSplitter();

        return splitter.transform(documentList);
    }
}
