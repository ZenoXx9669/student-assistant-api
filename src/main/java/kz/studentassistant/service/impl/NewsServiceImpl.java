package kz.studentassistant.service.impl;

import kz.studentassistant.dto.news.CreateNewsRequest;
import kz.studentassistant.dto.news.NewsResponse;
import kz.studentassistant.dto.news.UpdateNewsRequest;
import kz.studentassistant.entity.News;
import kz.studentassistant.common.exception.ResourceNotFoundException;
import kz.studentassistant.mapper.NewsMapper;
import kz.studentassistant.repository.NewsRepository;
import kz.studentassistant.service.NewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class NewsServiceImpl implements NewsService {

    private final NewsRepository newsRepository;
    private final NewsMapper newsMapper;

    @Override
    public NewsResponse create(CreateNewsRequest request) {

        News news = newsMapper.toEntity(request);

        newsRepository.save(news);

        return newsMapper.toResponse(news);
    }

    @Override
    public List<NewsResponse> getAll() {

        return newsRepository.findAll()
                .stream()
                .map(newsMapper::toResponse)
                .toList();
    }

    @Override
    public NewsResponse getById(UUID id) {

        News news = newsRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("News not found"));

        return newsMapper.toResponse(news);
    }

    @Override
    public NewsResponse update(UUID id, UpdateNewsRequest request) {

        News news = newsRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("News not found"));

        newsMapper.update(request, news);

        newsRepository.save(news);

        return newsMapper.toResponse(news);
    }

    @Override
    public void delete(UUID id) {

        News news = newsRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("News not found"));

        newsRepository.delete(news);

    }

}