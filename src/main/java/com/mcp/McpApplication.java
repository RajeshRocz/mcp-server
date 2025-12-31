package com.mcp;

import com.mcp.service.CaseMgntService;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class McpApplication {

	public static void main(String[] args) {
		SpringApplication.run(McpApplication.class, args);
	}

	@Bean
	public List<ToolCallback> tools(CaseMgntService caseMgntService){
		return List.of(ToolCallbacks.from(caseMgntService));
	}

}
