package com.aeravt.supportops.exception;

public class InvalidClassificationException extends ClassificationException {
	public InvalidClassificationException(String message) {
		super(message, null);
	}

	public InvalidClassificationException(String field, String value) {
		super("Invalid value for " + field + ": " + value, null); // for LOGS only, never sent to clients
	}

}
