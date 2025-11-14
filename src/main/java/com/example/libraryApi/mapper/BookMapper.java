package com.example.libraryApi.mapper;

import com.example.libraryApi.dto.*;
import com.example.libraryApi.entity.Author;
import com.example.libraryApi.entity.Book;

public class BookMapper {

    public static BookSimpleResponseDto mapToSimpleDto(Book book) {
        return new BookSimpleResponseDto(
                book.getId(),
                book.getTitle(),
                book.getIsbn(),
                book.getPublicationYear(),
                book.getGenre(),
                new AuthorSimpleDto(
                    book.getAuthor().getId(),
                    book.getAuthor().getName()
                )
        );
    }

    public static Book mapToBook(BookRequestDto bookRequestDto, Author author) {
        Book book = new Book();
        book.setTitle(bookRequestDto.getTitle());
        book.setGenre(bookRequestDto.getGenre());
        book.setIsbn(bookRequestDto.getIsbn());
        book.setPublicationYear(bookRequestDto.getPublicationYear());
        book.setAuthor(author);
        return book;
    }

    public static BookResponseDto mapToResponseDto(Book book, AuthorResponseDto authorResponseDto) {
        return new BookResponseDto(
                book.getId(),
                book.getTitle(),
                book.getIsbn(),
                book.getPublicationYear(),
                book.getGenre(),
                authorResponseDto
        );
    }
}
