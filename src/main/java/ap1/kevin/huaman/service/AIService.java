package ap1.kevin.huaman.service;

import ap1.kevin.huaman.model.AIResult;
import reactor.core.publisher.Mono;

public interface AIService {
    Mono<AIResult> generateImage(String prompt);
}