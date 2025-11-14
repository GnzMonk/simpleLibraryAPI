package com.example.libraryApi.service.impl;

import com.example.libraryApi.dto.AuthorResponseDto;
import com.example.libraryApi.dto.BookRequestDto;
import com.example.libraryApi.dto.BookResponseDto;
import com.example.libraryApi.dto.BookSimpleResponseDto;
import com.example.libraryApi.entity.Author;
import com.example.libraryApi.entity.Book;
import com.example.libraryApi.mapper.AuthorMapper;
import com.example.libraryApi.mapper.BookMapper;
import com.example.libraryApi.repository.AuthorRepository;
import com.example.libraryApi.repository.BookRepository;
import com.example.libraryApi.service.BookService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    @Override
    public List<BookSimpleResponseDto> getAllBooks() {
        List<Book> books = bookRepository.findAll();
        return books.stream()
                .map(BookMapper::mapToSimpleDto)
                .collect(Collectors.toList());
    }

    @Override
    public BookResponseDto createBook(BookRequestDto bookRequestDto) {
        Author author = authorRepository.getById(bookRequestDto.getAuthorId());
        Book savedBook = BookMapper.mapToBook(bookRequestDto, author);
        bookRepository.save(savedBook);
        AuthorResponseDto authorResponseDto = AuthorMapper.mapToAuthorResponse(author);
        return BookMapper.mapToResponseDto(savedBook, authorResponseDto);
    }

    @Override
    public BookResponseDto getBook(Long id) {
        Book book = bookRepository.getById(id);
        AuthorResponseDto authorResponseDto = AuthorMapper.mapToAuthorResponse(book.getAuthor());
        return BookMapper.mapToResponseDto(book, authorResponseDto);
    }

    @Override
    public BookResponseDto updateBook(Long id, BookRequestDto bookRequestDto) {
        Book bookToUpdate = bookRepository.getById(id);
        Author author = authorRepository.getById(bookRequestDto.getAuthorId());
        bookToUpdate.setAuthor(author);
        bookToUpdate.setIsbn(bookRequestDto.getIsbn());
        bookToUpdate.setPublicationYear(bookRequestDto.getPublicationYear());
        bookToUpdate.setTitle(bookRequestDto.getTitle());
        bookToUpdate.setGenre(bookRequestDto.getGenre());
        Book savedBook = bookRepository.save(bookToUpdate);
        AuthorResponseDto authorResponseDto = AuthorMapper.mapToAuthorResponse(author);
        return BookMapper.mapToResponseDto(savedBook, authorResponseDto);
    }

    @Override
    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }
}
