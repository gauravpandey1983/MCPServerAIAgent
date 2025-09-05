package com.example.faqaiagrentdemo;

import java.util.List;

import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.faqaiagrentdemo.service.FQAService;

@SpringBootApplication
public class FaqaiagrentdemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(FaqaiagrentdemoApplication.class, args);
	}

	@Bean
	public List<ToolCallback> tools(FQAService faqService)
	{
        return List.of(ToolCallbacks.from(faqService));
	}
}
