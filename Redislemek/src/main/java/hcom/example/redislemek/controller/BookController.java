package hcom.example.redislemek.controller;

import hcom.example.redislemek.dto.BookRequestDto;
import hcom.example.redislemek.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/book")
public class BookController {
    private final BookService bookService;


    @PostMapping("/add")
    public void addBook(@RequestBody BookRequestDto dto) {
        bookService.addBook(dto);
    }
}
