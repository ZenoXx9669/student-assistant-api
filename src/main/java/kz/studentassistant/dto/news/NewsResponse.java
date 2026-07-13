package kz.studentassistant.dto.news;

import java.time.LocalDateTime;
import java.util.UUID;

public record NewsResponse(

        UUID id,

        String title,

        String description,

        String imageUrl,

        LocalDateTime createdAt

) {
}