package com.aeravt.supportops.dto;

import java.time.Instant;

import com.aeravt.supportops.domain.Category;
import com.aeravt.supportops.domain.Priority;
import com.aeravt.supportops.domain.Sentiment;

public record TicketResponse(
		Long id,
		String rawText,
		Category category,
		Priority priority,
		Sentiment sentiment,
		Instant createdAt
		
		) {

}
