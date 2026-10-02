package com.aeravt.supportops.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aeravt.supportops.dto.CreateTicketRequest;
import com.aeravt.supportops.dto.TicketResponse;
import com.aeravt.supportops.service.TicketService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/tickets")
public class TicketController {
	private final TicketService ticketService;

	public TicketController(TicketService ticketService) {
		super();
		this.ticketService = ticketService;
	}
	
	@PostMapping
	public ResponseEntity<TicketResponse> create(@Valid @RequestBody CreateTicketRequest request) {
		TicketResponse response = ticketService.create(request.text());
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
		
	}
	
	

}
