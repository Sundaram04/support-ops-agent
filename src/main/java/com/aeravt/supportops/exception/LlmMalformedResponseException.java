package com.aeravt.supportops.exception;

public class LlmMalformedResponseException extends ClassificationException {
	public LlmMalformedResponseException(String message, Throwable cause) {
		super(message, cause);
	}
}
