package com.aeravt.supportops.service;

import java.time.Instant;

import org.springframework.stereotype.Service;

import com.aeravt.supportops.dto.TicketResponse;
import com.aeravt.supportops.llm.TicketClassification;
import com.aeravt.supportops.llm.TicketClassifier;

@Service
public class TicketService {
	private final TicketClassifier classifier;

	public TicketService(TicketClassifier classifier) {
		super();
		this.classifier = classifier;
	}
	
	public TicketResponse create(String rawText) {
		TicketClassification c = classifier.classify(rawText);
		return new TicketResponse(null, rawText, c.category(), c.priority(), c.sentiment(), Instant.now());
	}
	

}
