package com.SpringAi.Service;

import org.springframework.ai.document.Document;

import java.util.List;

public interface DataTransformer {
    List<Document>transformData(List<Document>documentList);
}
