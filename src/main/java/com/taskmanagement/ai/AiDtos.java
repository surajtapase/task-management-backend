package com.taskmanagement.ai;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public final class AiDtos {
  private AiDtos() { }
  public record GenerateDescriptionRequest(@NotBlank @Size(max = 200) String title, @Size(max = 4_000) String context) { }
  public record GenerateDescriptionResponse(String description, String model) { }
}
