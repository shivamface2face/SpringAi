package com.SpringAi.Tool;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SimpledatetimeTool {

//    normal tool method
    @Tool(description = "get the current date and time")
    public String getCurrentDataTime(){
        return LocalDateTime
                .now()
                .toString();
    }

//     action Tool method
    @Tool(description = "set the alarm for a specific time")
    void setAlarm(@ToolParam(description = "Time in ISO-8602 format") String time){
       var dateTime= LocalDateTime.parse(time, DateTimeFormatter.ISO_DATE_TIME);
        System.out.println("alarm set for "+dateTime);
    }

}
