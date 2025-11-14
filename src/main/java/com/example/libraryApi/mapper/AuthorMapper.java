package com.example.libraryApi.mapper;

import com.example.libraryApi.dto.AuthorRequestDto;
import com.example.libraryApi.dto.AuthorResponseDto;
import com.example.libraryApi.dto.AuthorWithBooksResponseDto;
import com.example.libraryApi.entity.Author;

public class AuthorMapper {
    public static AuthorResponseDto mapToAuthorResponse(Author author){
        return new AuthorResponseDto(
                author.getId(),
                author.getName(),
                author.getBirthDate(),
                author.getCountry()
        );
    }

    public static Author mapToAuthor(AuthorRequestDto authorRequestDto){
        Author author = new Author();
        author.setName(authorRequestDto.getName());
        author.setBirthDate(authorRequestDto.getBirthDate());
        author.setCountry(authorRequestDto.getCountry());
        return author;
    }

    public static AuthorWithBooksResponseDto mapToAuthorWithBooks(Author author) {
        AuthorWithBooksResponseDto authorDto = new AuthorWithBooksResponseDto();
        authorDto.setId(author.getId());
        authorDto.setName(author.getName());
        authorDto.setBirthDate(author.getBirthDate());
        authorDto.setCountry(author.getCountry());
        authorDto.setBooks(author.getBooks());
        return authorDto;
    }
}
