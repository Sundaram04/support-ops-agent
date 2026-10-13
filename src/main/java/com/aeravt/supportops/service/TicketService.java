package com.aeravt.supportops.service;

import java.time.Instant;

import org.springframework.stereotype.Service;

import com.aeravt.supportops.dto.TicketResponse;
import com.aeravt.supportops.entity.Ticket;
import com.aeravt.supportops.llm.TicketClassification;
import com.aeravt.supportops.llm.TicketClassifier;
import com.aeravt.supportops.repository.TicketRepository;

@Service
public class TicketService {
	private final TicketClassifier classifier;
	private final TicketRepository repository;
	

	public TicketService(TicketClassifier classifier, TicketRepository repository) {
		super();
		this.classifier = classifier;
		this.repository = repository;
	}
	
	public TicketResponse create(String rawText) {
		TicketClassification classification = classifier.classify(rawText);
		Ticket saved = repository.save(new Ticket(rawText, classification, Instant.now()));
		return toResponse(saved);
	}
	
	private TicketResponse toResponse(Ticket t) {
		return new TicketResponse(t.getId(), t.getRawText(), t.getCategory(),
				t.getPriority(), t.getSentiment(), t.getCreatedAt());

		
	}
	

}
