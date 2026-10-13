package com.aeravt.supportops.entity;

import java.time.Instant;

import com.aeravt.supportops.domain.Category;
import com.aeravt.supportops.domain.Priority;
import com.aeravt.supportops.domain.Sentiment;
import com.aeravt.supportops.llm.TicketClassification;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="tickets")
public class Ticket {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="raw_text", nullable = false, columnDefinition="text")
	private String rawText;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private Category category;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private Priority priority;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20)
	private Sentiment sentiment;
	
	@Column(name = "created_at", nullable = false)
	private Instant createdAt;
	
	protected Ticket() {}

	public Ticket(String rawText, TicketClassification c, Instant createdAt) {
		this.rawText = rawText;
		this.category = c.category();
		this.priority = c.priority();
		this.sentiment = c.sentiment();
		this.createdAt = createdAt;
	}

	public Long getId() {
		return id;
	}

	public String getRawText() {
		return rawText;
	}

	public Category getCategory() {
		return category;
	}

	public Priority getPriority() {
		return priority;
	}

	public Sentiment getSentiment() {
		return sentiment;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}
	
	
	
	
	
	
	
}
