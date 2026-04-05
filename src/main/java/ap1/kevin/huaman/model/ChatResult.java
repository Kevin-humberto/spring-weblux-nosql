package ap1.kevin.huaman.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Document(collection = "chat_results")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ChatResult {
    @Id
    private String id;
    private String userQuery;
    private String assistantResponse;
    private LocalDateTime createdAt = LocalDateTime.now();
}