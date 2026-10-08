package com.aeravt.supportops.llm;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("probe")
public class SpringAiProbe implements CommandLineRunner{
	private final ChatClient chatClient;
	
	public SpringAiProbe(ChatClient.Builder builder) {
		this.chatClient = builder.defaultAdvisors(new SimpleLoggerAdvisor())
				.build();
		
	}
	
	
	@Override
	public void run(String... args) {
		long start = System.currentTimeMillis();
		
		ChatResponse response = chatClient.prompt()
				.system("You classify support tickets. Reply with exactly one word: BILLING, TECHNICAL or ACCOUNT.")
				.user("I was charged twice for my subscription this month.")
				.call()
				.chatResponse();
		
		System.out.println("Latency: " + (System.currentTimeMillis() - start) + " ms");
		System.out.println("Text: " + response.getResult().getOutput().getText());
		System.out.println("Metadata: " + response.getMetadata());
	}
	

}
