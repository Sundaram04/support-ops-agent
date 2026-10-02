package com.aeravt.supportops.llm;

import com.aeravt.supportops.domain.Category;
import com.aeravt.supportops.domain.Priority;
import com.aeravt.supportops.domain.Sentiment;

// It stores the result of classifier(is doing the classification) in a proper structured object 
public record TicketClassification(
		Category category,
		Priority priority,
		Sentiment sentiment
		) {

}
