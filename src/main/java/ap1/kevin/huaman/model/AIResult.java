package ap1.kevin.huaman.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "ai_results")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AIResult {
    @Id
    private String id;
    private String prompt;
    private List<String> imageUrls;
    private LocalDateTime createdAt = LocalDateTime.now();
}