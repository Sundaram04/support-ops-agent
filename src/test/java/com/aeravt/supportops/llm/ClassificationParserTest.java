package com.aeravt.supportops.llm;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import com.aeravt.supportops.domain.Category;
import com.aeravt.supportops.domain.Priority;
import com.aeravt.supportops.domain.Sentiment;
import com.aeravt.supportops.exception.ClassificationException;
import com.aeravt.supportops.exception.InvalidClassificationException;
import com.aeravt.supportops.exception.LlmMalformedResponseException;

public class ClassificationParserTest {
	private final ClassificationParser parser = new ClassificationParser(new ClassificationValidator());
	private static final String VALID = "{\"category\":\"TECHNICAL\",\"priority\":\"HIGH\",\"sentiment\":\"FRUSTRATED\"}";

	@Test
	void parsesPlainJson() {
		TicketClassification c = parser.parse(VALID);
		assertEquals(Category.TECHNICAL, c.category());
		assertEquals(Priority.HIGH, c.priority());
	}

	@Test
	void toleratesMarkdownFences() {
		TicketClassification c = parser.parse("```json\n" + VALID + "\n```");
		assertEquals(Sentiment.FRUSTRATED, c.sentiment());
	}

	@Test
	void rejectsEmptyOutput() {
		assertThrows(LlmMalformedResponseException.class, () -> parser.parse(" "));
	}

	@Test
	void rejectsChattyPreamble() {
		assertThrows(LlmMalformedResponseException.class,
				() -> parser.parse("Sure! Here is the classification: " + VALID));
	}

	@Test
	void rejectsTruncatedJson() {
		assertThrows(LlmMalformedResponseException.class, () -> parser.parse("{\"category\":\"BILL"));
	}

	@Test
	void rejectsInvalidLabel() {
		assertThrows(InvalidClassificationException.class,
				() -> parser.parse("{\"category\":\"BILLING\",\"priority\":\"URGENT\",\"sentiment\":\"NEUTRAL\"}"));
	}

	@Test
	void rejectsWrongKeysWithoutAnUncontrolledException() {
		// Depending on Jackson settings this is 'malformed' or 'invalid'. Either way it
		// must be OUR exception type.
		assertThrows(ClassificationException.class, () -> parser.parse("{\"Category\":\"BILLING\",\"Prio\":\"HIGH\"}"));
	}

}
