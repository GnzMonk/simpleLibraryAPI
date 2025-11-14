package com.example.libraryApi.controller;

import com.example.libraryApi.dto.AuthorRequestDto;
import com.example.libraryApi.dto.AuthorResponseDto;
import com.example.libraryApi.dto.AuthorWithBooksResponseDto;
import com.example.libraryApi.service.impl.AuthorServiceImpl;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
public class AuthorController {

    private final AuthorServiceImpl authorService;

    @PostMapping("api/authors")
    public ResponseEntity<AuthorResponseDto> createAuthor(@RequestBody AuthorRequestDto authorRequestDto) {
        AuthorResponseDto authorResponseDto = authorService.createAuthor(authorRequestDto);
        return new ResponseEntity<>(authorResponseDto, HttpStatus.CREATED);
    }

    @GetMapping("api/authors/{id}")
    public ResponseEntity<AuthorWithBooksResponseDto> getAuthor(@PathVariable Long id) {
        AuthorWithBooksResponseDto authorResponse =  authorService.getAuthor(id);
        return ResponseEntity.ok(authorResponse);
    }

    @GetMapping("api/authors")
    public ResponseEntity<List<AuthorResponseDto>> getAllAuthors() {
        List<AuthorResponseDto> authorResponseDtoList = authorService.getAllAuthors();
        return ResponseEntity.ok(authorResponseDtoList);
    }

    @PutMapping("api/authors/{id}")
    public ResponseEntity<AuthorResponseDto> updateAuthor(@PathVariable Long id, @RequestBody AuthorRequestDto authorRequestDto) {
        AuthorResponseDto authorResponseDto = authorService.updateAuthor(id, authorRequestDto);
        return ResponseEntity.ok(authorResponseDto);
    }

    @DeleteMapping("api/authors/{id}")
    public ResponseEntity<Void> deleteAuthor(@PathVariable Long id) {
        authorService.deleteAuthor(id);
        return ResponseEntity.noContent().build();
    }
}
