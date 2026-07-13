package kz.studentassistant.dto.news;

import jakarta.validation.constraints.NotBlank;

public record UpdateNewsRequest(

        @NotBlank
        String title,

        @NotBlank
        String description,

        String imageUrl

) {
}