package com.example.libraryApi.service;

import com.example.libraryApi.dto.AuthorRequestDto;
import com.example.libraryApi.dto.AuthorResponseDto;
import com.example.libraryApi.dto.AuthorWithBooksResponseDto;

import java.util.List;

public interface AuthorService {

    AuthorResponseDto createAuthor(AuthorRequestDto authorRequestDto);

    AuthorWithBooksResponseDto getAuthor(Long id);

    List<AuthorResponseDto> getAllAuthors();

    AuthorResponseDto updateAuthor(Long id, AuthorRequestDto authorRequestDto);

    void deleteAuthor(Long id);
}
