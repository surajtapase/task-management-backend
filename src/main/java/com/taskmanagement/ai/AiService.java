package com.taskmanagement.ai;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;
import java.util.Map;
import java.util.regex.*;

@Service
public class AiService {
  private static final Pattern OUTPUT_TEXT = Pattern.compile("\\\"output_text\\\"\\s*:\\s*\\\"((?:\\\\\\\\.|[^\\\"\\\\])*)\\\"", Pattern.DOTALL);
  private final String apiKey;
  private final String model;
  private final RestClient client = RestClient.builder().baseUrl("https://api.openai.com/v1").build();
  public AiService(@Value("${app.ai.api-key:}") String apiKey, @Value("${app.ai.model:gpt-5.6}") String model) { this.apiKey = apiKey; this.model = model; }
  public String generateTaskDescription(String title, String context) {
    if (apiKey.isBlank()) throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "AI is not configured. Set OPENAI_API_KEY on the server.");
    String prompt = "Write a concise, actionable task description in plain text. Include the goal, scope, and clear completion criteria. Do not add a title, markdown, or invent facts.\n\nTask title: " + title + "\nContext: " + (context == null || context.isBlank() ? "No additional context provided." : context);
    try {
      String response = client.post().uri("/responses").header("Authorization", "Bearer " + apiKey).contentType(MediaType.APPLICATION_JSON).body(Map.of("model", model, "input", prompt, "store", false)).retrieve().body(String.class);
      Matcher match = OUTPUT_TEXT.matcher(response == null ? "" : response);
      if (!match.find()) throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "AI returned an empty response.");
      return match.group(1).replace("\\n", "\n").replace("\\\"", "\"").replace("\\\\", "\\").trim();
    } catch (ResponseStatusException exception) { throw exception;
    } catch (Exception exception) { throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Unable to generate a description from the AI service."); }
  }
  public String model() { return model; }
}
