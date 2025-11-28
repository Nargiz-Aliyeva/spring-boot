package hcom.example.redislemek.mapper;

import hcom.example.redislemek.dao.entity.BookEntity;
import hcom.example.redislemek.dto.BookRequestDto;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {

public BookEntity dtoToEntity(BookRequestDto dto){
    return BookEntity.builder().title(dto.getTitle())
            .author(dto.getAuthor()).price(dto.getPrice())
            .category(dto.getCategory()).build();
}

}
