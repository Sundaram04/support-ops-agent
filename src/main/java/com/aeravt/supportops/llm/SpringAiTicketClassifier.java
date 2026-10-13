package com.aeravt.supportops.llm;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

@Component
@Primary
@Profile("!fake")
public class SpringAiTicketClassifier implements TicketClassifier {

	private static final String USER_TEMPLATE = """
			Classify the support ticket between the <ticket> tags.
			<ticket>
			{ticket}
			</ticket>
			{format}
			""";
	private final ChatClient chatClient;
	private final ClassificationParser parser;

	public SpringAiTicketClassifier(ChatClient.Builder builder,
			@Value("classpath:prompts/ticket-classification-system.st") Resource systemPrompt,
			ClassificationParser parser) {
		this.chatClient = builder.defaultSystem(systemPrompt).defaultAdvisors(new SimpleLoggerAdvisor()).build();
		this.parser = parser;
	}

	@Override
	public TicketClassification classify(String ticketText) {
		String raw = chatClient.prompt().user(
				u -> u.text(USER_TEMPLATE).param("ticket", ticketText).param("format", parser.formatInstructions()))
				.call().content();
		return parser.parse(raw);
	}

}
