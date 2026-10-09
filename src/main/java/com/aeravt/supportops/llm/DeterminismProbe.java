package com.aeravt.supportops.llm;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

@Component
@Profile("probe")
public class DeterminismProbe implements CommandLineRunner {
	private final ChatClient chatClient;
	private final String modelName;

	public DeterminismProbe(ChatClient.Builder builder,
			@Value("classpath:prompts/ticket-classification-system.st") Resource systemPrompt,
			@Value("${spring.ai.google.genai.chat.options.model}") String modelName) {
		this.chatClient = builder.defaultSystem(systemPrompt).build();
		this.modelName = modelName;
	}

	@Override
	public void run(String... args) {
		System.out.println("=== DETERMINISM PROBE STARTED ===");

		String ticket = "Overall we're happy with the platform, but search has been slow "
				+ "(around 8 seconds) since last week's update. " + "It's usable, just annoying.";

		for (double temperature : new double[] { 1.0, 0.0 }) {
			System.out.println("Testing temperature: " + temperature);
			List<String> outputs = new ArrayList<>();

			for (int i = 0; i < 5; i++) {
				try {
					String out = chatClient.prompt()
							.options(ChatOptions.builder().model(modelName).temperature(temperature).maxTokens(300))
							.user(u -> u.text("Classify the support ticket between the " + "<ticket> tags.\n\n"
									+ "<ticket>\n{ticket}\n</ticket>\n\n" + "Respond with a JSON object with the keys "
									+ "category, priority and sentiment.").param("ticket", ticket))
							.call().content();
					outputs.add(out == null ? "null" : out.replaceAll("\\s+", " ").trim());
					System.out.println("Response received: " + out);

				} catch (Exception e) {
					e.printStackTrace();
					return;
				}

			}

			Map<String, Long> counts = outputs.stream().collect(Collectors.groupingBy(s -> s, Collectors.counting()));

			System.out.println("temperature=" + temperature);

			counts.forEach((output, count) -> System.out.println(count + " x " + output));
		}
	}

}
