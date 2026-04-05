package ap1.kevin.huaman.rest;

import ap1.kevin.huaman.model.ChatResult;
import ap1.kevin.huaman.service.ChatService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/chat")
public class ChatRest {

    private final ChatService chatService;

    public ChatRest(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping("/ask")
    public Mono<ChatResult> ask(@RequestParam String prompt) {
        return chatService.askChatGpt(prompt);
    }
}