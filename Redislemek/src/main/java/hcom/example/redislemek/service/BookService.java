package hcom.example.redislemek.service;

import hcom.example.redislemek.dao.repository.BookRepository;
import hcom.example.redislemek.dto.BookRequestDto;
import hcom.example.redislemek.mapper.BookMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookService {


    private final BookRepository bookRepository;
    private final RedisServis redisServis;
    private final BookMapper bookMapper;


    @Value("${redis.book.key}")
    private String BOOK_PREFIX;
    public void addBook(BookRequestDto dto){
        var book = bookRepository.save(bookMapper.dtoToEntity(dto));
        redisServis.setValue(BOOK_PREFIX,book   );
    }


}
