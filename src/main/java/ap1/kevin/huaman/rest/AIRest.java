// AIRest.java
package ap1.kevin.huaman.rest;

import ap1.kevin.huaman.model.AIResult;
import ap1.kevin.huaman.service.AIService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/ai")
public class AIRest {

    private final AIService aiService;

    public AIRest(AIService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/generate-image")
    public Mono<AIResult> generate(@RequestParam String prompt) {
        return aiService.generateImage(prompt);
    }
}