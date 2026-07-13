package kz.studentassistant.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import kz.studentassistant.common.response.ApiResponse;
import kz.studentassistant.dto.news.CreateNewsRequest;
import kz.studentassistant.dto.news.NewsResponse;
import kz.studentassistant.dto.news.UpdateNewsRequest;
import kz.studentassistant.service.NewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/news")
@RequiredArgsConstructor
@Tag(name = "News", description = "API для управления новостями")
public class NewsController {

    private final NewsService newsService;

    @PostMapping
    @Operation(summary = "Создать новость")
    public ApiResponse<NewsResponse> create(
            @Valid @RequestBody CreateNewsRequest request
    ) {

        return ApiResponse.<NewsResponse>builder()
                .success(true)
                .message("News created successfully")
                .data(newsService.create(request))
                .build();
    }

    @GetMapping
    @Operation(summary = "Получить список всех новостей")
    public ApiResponse<List<NewsResponse>> getAll() {

        return ApiResponse.<List<NewsResponse>>builder()
                .success(true)
                .message("News list")
                .data(newsService.getAll())
                .build();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить новость по ID")
    public ApiResponse<NewsResponse> getById(
            @PathVariable UUID id
    ) {

        return ApiResponse.<NewsResponse>builder()
                .success(true)
                .message("News found")
                .data(newsService.getById(id))
                .build();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить новость")
    public ApiResponse<NewsResponse> update(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateNewsRequest request
    ) {

        return ApiResponse.<NewsResponse>builder()
                .success(true)
                .message("News updated successfully")
                .data(newsService.update(id, request))
                .build();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить новость")
    public ApiResponse<Void> delete(
            @PathVariable UUID id
    ) {

        newsService.delete(id);

        return ApiResponse.<Void>builder()
                .success(true)
                .message("News deleted successfully")
                .build();
    }
}