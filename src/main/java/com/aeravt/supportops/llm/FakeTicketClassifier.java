package com.aeravt.supportops.llm;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import com.aeravt.supportops.domain.Category;
import com.aeravt.supportops.domain.Priority;
import com.aeravt.supportops.domain.Sentiment;

@Component  // Spring, identify this class and automatically create and manage its object (bean).
@Profile("fake")
public class FakeTicketClassifier implements TicketClassifier {
	
	@Override  // I am implementing the method defined in the interface.
	public TicketClassification classify(String ticketText) {
		// A hard-coded "brain". Replaced by the real LLM in Concepts 5-8.
		return new TicketClassification(Category.TECHNICAL, Priority.MEDIUM, Sentiment.NEUTRAL);
	}

}
