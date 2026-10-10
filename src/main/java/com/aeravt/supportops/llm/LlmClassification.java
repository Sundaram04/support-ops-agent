
package com.aeravt.supportops.llm;

/** What the model said. Untrusted: not yet validated. */
public record LlmClassification(String category, String priority, String sentiment) {
}
