package com.taskmanagement.ai;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import static com.taskmanagement.ai.AiDtos.*;

@RestController
@RequestMapping("/api/ai")
public class AiController {
  private final AiService ai;
  public AiController(AiService ai) { this.ai = ai; }
  @PostMapping("/task-description")
  public GenerateDescriptionResponse generateDescription(@Valid @RequestBody GenerateDescriptionRequest request) { return new GenerateDescriptionResponse(ai.generateTaskDescription(request.title(), request.context()), ai.model()); }
}
