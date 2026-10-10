package com.aeravt.supportops.llm;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import com.aeravt.supportops.domain.Category;
import com.aeravt.supportops.domain.Priority;
import com.aeravt.supportops.domain.Sentiment;
import com.aeravt.supportops.exception.InvalidClassificationException;

public class ClassificationValidatorTest {
	private final ClassificationValidator validator = new ClassificationValidator();

	@Test
	void acceptsValidValues() {
		TicketClassification c = validator.validate(new LlmClassification("BILLING", "HIGH", "FRUSTRATED"));
		assertEquals(Category.BILLING, c.category());
		assertEquals(Priority.HIGH, c.priority());
		assertEquals(Sentiment.FRUSTRATED, c.sentiment());
	}

	@Test
	void normalisesCaseAndWhitespace() {
		TicketClassification c = validator.validate(new LlmClassification(" billing ", "High", "neutral"));
		assertEquals(Category.BILLING, c.category());
		assertEquals(Priority.HIGH, c.priority());
		assertEquals(Sentiment.NEUTRAL, c.sentiment());
	}

	@Test
	void rejectsValueOutsideAllowedSet() {
		assertThrows(InvalidClassificationException.class,
				() -> validator.validate(new LlmClassification("BILLING", "URGENT", "NEUTRAL")));
	}

	@Test
	void rejectsMissingField() {
		assertThrows(InvalidClassificationException.class,
				() -> validator.validate(new LlmClassification("BILLING", null, "NEUTRAL")));
	}

	@Test
	void rejectsNullObject() {
		assertThrows(InvalidClassificationException.class, () -> validator.validate(null));
	}

}
