package com.aeravt.supportops.llm;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
@Profile("probe")
public class RawGeminiProbe implements CommandLineRunner{
	private final RestClient restClient;
	private final String apiKey;
	
	public RawGeminiProbe(
			RestClient.Builder builder,
			@Value("${GEMINI_API_KEY}") String apiKey) {
		
		this.restClient = builder
				.baseUrl("https://generativelanguage.googleapis.com")
				.build();
		this.apiKey = apiKey;
		
		
	}
	
	@Override
	public void run(String... args) {
		String body = """
                {
                "contents": [
                  {
                    "parts": [
                      {
                        "text": "Translate to French: Good morning"
                      }
                    ]
                  }
                ]
              }
              """;
		
		long start = System.currentTimeMillis();
		
		String response = restClient.post()
				.uri("/v1beta/models/gemini-3.8-flash:generateContent?key=" + apiKey)
				.contentType(MediaType.APPLICATION_JSON)
				.body(body)
				.retrieve()
				.body(String.class);
			
		System.out.println("Latency: " +
                (System.currentTimeMillis() - start) +
                " ms");
		System.out.println(response);
		
	}

}
