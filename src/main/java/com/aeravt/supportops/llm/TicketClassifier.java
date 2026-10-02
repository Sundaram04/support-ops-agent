package com.aeravt.supportops.llm;

// Whatever classifier we use should take the ticket text as input and return a TicketClassification.
// Either it can be FakeTicketClassifier or LLMTicketClassifier


//TicketService only depends on the TicketClassifier interface.
//It should not care whether classification is done by a fake
//classifier or a real LLM-based classifier.

// TicketClassifier - THE SEAM
//A seam is a clean boundary/interface between two components
//where the implementation can be easily replaced.
public interface TicketClassifier {
	TicketClassification classify(String ticketText);

}
