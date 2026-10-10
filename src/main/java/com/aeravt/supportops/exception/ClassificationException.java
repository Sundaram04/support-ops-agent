package com.aeravt.supportops.exception;

public abstract class ClassificationException extends RuntimeException{
	protected ClassificationException(String message, Throwable cause) {
		super(message, cause);
	}

}
