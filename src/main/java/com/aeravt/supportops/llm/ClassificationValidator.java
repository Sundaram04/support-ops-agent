package com.aeravt.supportops.llm;

import java.util.Locale;

import org.springframework.stereotype.Component;

import com.aeravt.supportops.domain.Category;
import com.aeravt.supportops.domain.Priority;
import com.aeravt.supportops.domain.Sentiment;
import com.aeravt.supportops.exception.InvalidClassificationException;

//ClassificationValidator validates the LLM's raw string outputs, performs harmless whitespace and case normalization, and converts them into allowed Java enums.
@Component
public class ClassificationValidator {

	public TicketClassification validate(LlmClassification raw) {
		if (raw == null) {
			throw new InvalidClassificationException("Model returned no classification");
		}

		return new TicketClassification(toEnum(Category.class, "category", raw.category()),
				toEnum(Priority.class, "priority", raw.priority()),
				toEnum(Sentiment.class, "sentiment", raw.sentiment()));

	}

	// This private generic method converts a string into the appropriate Java enum
	// and throws an exception if the value is invalid.

	private <E extends Enum<E>> E toEnum(Class<E> type, String field, String value) {
		if (value == null || value.isBlank()) {
			throw new InvalidClassificationException(field, value);
		}

		try {
			return Enum.valueOf(type, value.trim().toUpperCase(Locale.ROOT)); // harmless normalisation only
		} catch (IllegalArgumentException ex) {
			throw new InvalidClassificationException(field, value);
		}

	}

}
