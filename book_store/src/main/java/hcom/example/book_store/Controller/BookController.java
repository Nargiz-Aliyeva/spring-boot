package hcom.example.book_store.Controller;

import hcom.example.book_store.Services.BookService;
import hcom.example.book_store.dto.BookDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/book")
@RequiredArgsConstructor

public class BookController {
    private final BookService bookService;

    @PostMapping("/add")
    public void createBook(@RequestBody BookDto dto){
        bookService.createBook(dto);
    }
}
