package com.SpringAi.Service;


import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;

public interface ChatService {

    public String chatTemplate(String query,String userID);
     void saveData(List<String> list);
     public String getResponse(String query);
}
