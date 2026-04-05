package ap1.kevin.huaman.service;

import ap1.kevin.huaman.model.ChatResult;
import reactor.core.publisher.Mono;

public interface ChatService {
    Mono<ChatResult> askChatGpt(String prompt);
}