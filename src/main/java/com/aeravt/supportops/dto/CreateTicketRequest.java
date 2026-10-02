package com.aeravt.supportops.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateTicketRequest(
		@NotBlank(message = "text must not be blank")
		String text
		) {
	

}
