package kz.studentassistant.service;

import kz.studentassistant.dto.news.CreateNewsRequest;
import kz.studentassistant.dto.news.NewsResponse;
import kz.studentassistant.dto.news.UpdateNewsRequest;

import java.util.List;
import java.util.UUID;

public interface NewsService {

    NewsResponse create(CreateNewsRequest request);

    List<NewsResponse> getAll();

    NewsResponse getById(UUID id);

    NewsResponse update(UUID id, UpdateNewsRequest request);

    void delete(UUID id);

}