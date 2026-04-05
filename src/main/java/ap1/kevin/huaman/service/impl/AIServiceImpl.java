package ap1.kevin.huaman.service.impl;

import ap1.kevin.huaman.model.AIResult;
import ap1.kevin.huaman.repository.AIResultRepository;
import ap1.kevin.huaman.service.AIService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import java.util.List;
import java.util.Map;

@Service
public class AIServiceImpl implements AIService {

    private final WebClient webClient;
    private final AIResultRepository repository;

    @Value("${api.flux-ia.url}")
    private String apiUrl;
    @Value("${api.flux-ia.host}")
    private String apiHost;
    @Value("${api.flux-ia.key}")
    private String apiKey;

    public AIServiceImpl(WebClient.Builder builder, AIResultRepository repository) {
        this.webClient = builder.build();
        this.repository = repository;
    }

    @Override
    public Mono<AIResult> generateImage(String prompt) {
        Map<String, Object> body = Map.of(
                "prompt", prompt,
                "style_id", 4,
                "size", "1-1");

        return webClient.post()
                .uri(apiUrl)
                .header("x-rapidapi-key", apiKey)
                .header("x-rapidapi-host", apiHost)
                .header("Content-Type", "application/json")
                .bodyValue(body)
                .retrieve()
                .bodyToMono(Map.class)
                .map(response -> {
                    // 1. Obtenemos la lista 'final_result'
                    @SuppressWarnings("unchecked")
                    List<Map<String, Object>> results = (List<Map<String, Object>>) response.get("final_result");

                    // 2. Extraemos el campo 'origin' de cada item
                    List<String> urls = results.stream()
                            .map(item -> item.get("origin").toString())
                            .toList();

                    // 3. Creamos nuestra entidad para MongoDB
                    AIResult entity = new AIResult();
                    entity.setPrompt(prompt);
                    entity.setImageUrls(urls);
                    return entity;
                })
                .flatMap(repository::save); // Guarda en MongoDB Atlas
    }
}
