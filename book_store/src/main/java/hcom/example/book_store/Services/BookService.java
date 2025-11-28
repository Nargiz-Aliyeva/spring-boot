package hcom.example.book_store.Services;

import hcom.example.book_store.dao.Entiti.BookEntiti;
import hcom.example.book_store.dao.Repository.BookRepository;
import hcom.example.book_store.dto.BookDto;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BookService {
    final BookRepository bookRepository;

    public void createBook(BookDto dto){
        var entity = BookEntiti.builder().name(dto.getName()).auth(dto.getAuth()).price(dto.getPrice()).build();

        bookRepository.save(entity);
    }


    public List<BookEntiti>getBooks(){
        log.info("get metodu isledi datalar geldi");
        return bookRepository.findAll();
    }

}
