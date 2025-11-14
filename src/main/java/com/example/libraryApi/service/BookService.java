package com.example.libraryApi.service;

import com.example.libraryApi.dto.BookRequestDto;
import com.example.libraryApi.dto.BookResponseDto;
import com.example.libraryApi.dto.BookSimpleResponseDto;

import java.util.List;

public interface BookService {

    List<BookSimpleResponseDto> getAllBooks();

    BookResponseDto createBook(BookRequestDto bookRequestDto);

    BookResponseDto getBook(Long id);

    BookResponseDto updateBook(Long id, BookRequestDto bookRequestDto);

    void deleteBook(Long id);
}
