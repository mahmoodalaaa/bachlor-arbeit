package com.example.bachlor;

import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.bachlor.service.ToolsService;

@SpringBootApplication
public class BachlorApplication {

	public static void main(String[] args) {
		SpringApplication.run(BachlorApplication.class, args);
	}

	@Bean
	public ToolCallbackProvider mcpTools(ToolsService toolsService) {

		return MethodToolCallbackProvider.builder()
				.toolObjects(toolsService)
				.build();
	}
}
