package com.SpringAi.Service;

import org.springframework.ai.document.Document;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;

public interface DataLoader {
    List<Document>loadDatafromJson();
    List<Document>loadDatafromPdf();
}
