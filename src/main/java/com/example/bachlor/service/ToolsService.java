package com.example.bachlor.service;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

@Service
public class ToolsService {

    @Tool(name = "getCurrentTime", description = "Get the current time")
    public String getCurrentTime() {
        return "The current time is " + java.time.LocalTime.now();
    }

}
