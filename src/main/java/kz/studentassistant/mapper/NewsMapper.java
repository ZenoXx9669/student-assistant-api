package kz.studentassistant.mapper;

import kz.studentassistant.dto.news.CreateNewsRequest;
import kz.studentassistant.dto.news.NewsResponse;
import kz.studentassistant.dto.news.UpdateNewsRequest;
import kz.studentassistant.entity.News;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface NewsMapper {

    News toEntity(CreateNewsRequest request);

    NewsResponse toResponse(News news);

    void update(UpdateNewsRequest request,
                @MappingTarget News news);

}