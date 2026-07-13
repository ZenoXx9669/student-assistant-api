package kz.studentassistant.dto.news;

import jakarta.validation.constraints.NotBlank;

public record CreateNewsRequest(

        @NotBlank
        String title,

        @NotBlank
        String description,

        String imageUrl

) {
}