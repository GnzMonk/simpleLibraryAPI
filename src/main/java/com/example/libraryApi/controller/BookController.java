package com.example.libraryApi.controller;

import com.example.libraryApi.dto.BookRequestDto;
import com.example.libraryApi.dto.BookResponseDto;
import com.example.libraryApi.dto.BookSimpleResponseDto;
import com.example.libraryApi.entity.Book;
import com.example.libraryApi.service.impl.BookServiceImpl;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
public class BookController {

    private final BookServiceImpl bookService;

    @GetMapping("api/books")
    public ResponseEntity<List<BookSimpleResponseDto>> getAllBooks() {
        List<BookSimpleResponseDto> gettedBooks = bookService.getAllBooks();
        return ResponseEntity.ok(gettedBooks);
    }

    @PostMapping("api/books")
    public ResponseEntity<BookResponseDto> createBook(@RequestBody BookRequestDto book) {
        BookResponseDto bookResponseDto = bookService.createBook(book);
        return new ResponseEntity<>(bookResponseDto, HttpStatus.CREATED);
    }

    @GetMapping("api/books/{id}")
    public ResponseEntity<BookResponseDto> getBook(@PathVariable Long id) {
        BookResponseDto bookResponseDto = bookService.getBook(id);
        return ResponseEntity.ok(bookResponseDto);
    }

    @PutMapping("api/books/{id}")
    public ResponseEntity<BookResponseDto> updateBook(@PathVariable Long id, @RequestBody BookRequestDto book) {
        BookResponseDto bookResponseDto = bookService.updateBook(id, book);
        return ResponseEntity.ok(bookResponseDto);
    }

    @DeleteMapping("api/books/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }
}
