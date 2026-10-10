package com.aeravt.supportops.llm;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.stereotype.Component;

import com.aeravt.supportops.exception.LlmMalformedResponseException;

@Component
public class ClassificationParser {
	private static final Logger log = LoggerFactory.getLogger(ClassificationParser.class);

	private final BeanOutputConverter<LlmClassification> converter = new BeanOutputConverter<>(LlmClassification.class);

	private final ClassificationValidator validator;

	public ClassificationParser(ClassificationValidator validator) {
		this.validator = validator;
	}

	public String formatInstructions() {
		return converter.getFormat();
	}

	// ClassificationParser handles the conversion of raw LLM output into a Java
	// object and delegates domain validation to ClassificationValidator. Empty or
	// unparseable output is rejected rather than silently accepted.
	public TicketClassification parse(String rawOutput) {
		if (rawOutput == null || rawOutput.isBlank()) {
			throw new LlmMalformedResponseException("Model returned an empty response", null);
		}
		String json = stripCodeFence(rawOutput.trim());
		LlmClassification parsed;
		try {
			parsed = converter.convert(json);
		} catch (RuntimeException ex) {
			log.warn("Unparseable model output: [{}]", rawOutput); // <- the raw text, finally logged
			throw new LlmMalformedResponseException("Model output was not valid classification JSON", ex);
		}
		return validator.validate(parsed);
	}

	/**
	 * Lenient on a harmless syntactic habit (```json fences); strict on everything
	 * else.
	 */
	static String stripCodeFence(String s) {
		if (s.startsWith("```")) {
			int firstNewline = s.indexOf('\n');
			int lastFence = s.lastIndexOf("```");
			if (firstNewline > 0 && lastFence > firstNewline) {
				return s.substring(firstNewline + 1, lastFence).trim();
			}
		}
		return s;
	}

}
