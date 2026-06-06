package com.SpringAi.Service;

import org.springframework.ai.document.Document;
import org.springframework.ai.reader.ExtractedTextFormatter;
import org.springframework.ai.reader.JsonReader;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.reader.pdf.config.PdfDocumentReaderConfig;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import java.util.List;
@Service
public class DataLoaderServiceImpl implements DataLoader{


    @Value("classpath:sample_data.json")
    private Resource jsonResource;
    @Value("classpath:cricket_rules.pdf")
    private Resource pdfResource;

    @Override
    public List<Document> loadDatafromJson() {
       var jsonReader=new JsonReader(jsonResource,"project");
        var documentList=jsonReader.read();
        return documentList;
    }



//    Pdf data loading

    @Override
    public List<Document> loadDatafromPdf() {
        var pdfReader=new PagePdfDocumentReader(pdfResource,
                PdfDocumentReaderConfig.builder()
                        .withPageBottomMargin(0)
                        .withPageExtractedTextFormatter(ExtractedTextFormatter.builder().build())
                        .withPagesPerDocument(1)
                        .build()
                );
        return pdfReader.read();
    }
}
