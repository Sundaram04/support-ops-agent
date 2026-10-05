package com.aeravt.supportops.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateTicketRequest(
		@NotBlank(message = "text must not be blank")
		
		//Maximum text length of ticket request
		@Size(max = 4000, message = "text must be at most 4000 characters")
		String text
		) {
	

}
