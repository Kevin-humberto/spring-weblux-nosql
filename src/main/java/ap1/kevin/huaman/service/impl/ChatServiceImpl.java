package ap1.kevin.huaman.service.impl;

import ap1.kevin.huaman.model.ChatResult;
import ap1.kevin.huaman.repository.ChatRepository;
import ap1.kevin.huaman.service.ChatService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import java.util.List;
import java.util.Map;

@Service
public class ChatServiceImpl implements ChatService {

    private final WebClient webClient;
    private final ChatRepository chatRepository;

    @Value("${api.chat-gpt.url}")
    private String apiUrl;

    @Value("${api.chat-gpt.host}")
    private String apiHost;

    @Value("${api.chat-gpt.key}")
    private String apiKey;

    public ChatServiceImpl(WebClient.Builder webClientBuilder, ChatRepository chatRepository) {
        this.webClient = webClientBuilder.build();
        this.chatRepository = chatRepository;
    }

    @Override
    public Mono<ChatResult> askChatGpt(String prompt) {
        Map<String, Object> body = Map.of(
            "messages", List.of(Map.of("role", "user", "content", prompt)),
            "system_prompt", "",
            "temperature", 0.9,
            "top_k", 5,
            "top_p", 0.9,
            "max_tokens", 256,
            "web_access", false
        );

        return webClient.post()
            .uri(apiUrl)
            .header("x-rapidapi-key", apiKey)
            .header("x-rapidapi-host", apiHost)
            .header("Content-Type", "application/json")
            .bodyValue(body)
            .retrieve()
            .bodyToMono(Map.class)
            .map(response -> {
                ChatResult chatResult = new ChatResult();
                chatResult.setUserQuery(prompt);
                // Extraemos el campo 'result' del JSON (Ver image_1273db.png)
                chatResult.setAssistantResponse(response.get("result").toString());
                return chatResult;
            })
            .flatMap(chatRepository::save);
    }
}