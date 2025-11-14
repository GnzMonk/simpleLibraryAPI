package com.example.libraryApi.service.impl;

import com.example.libraryApi.dto.AuthorRequestDto;
import com.example.libraryApi.dto.AuthorResponseDto;
import com.example.libraryApi.dto.AuthorWithBooksResponseDto;
import com.example.libraryApi.entity.Author;
import com.example.libraryApi.mapper.AuthorMapper;
import com.example.libraryApi.repository.AuthorRepository;
import com.example.libraryApi.service.AuthorService;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;

    @Override
    public AuthorResponseDto createAuthor(AuthorRequestDto authorRequestDto) {
        Author author = AuthorMapper.mapToAuthor(authorRequestDto);
        Author savedAuthor = authorRepository.save(author);
        return AuthorMapper.mapToAuthorResponse(savedAuthor);
    }

    @Override
    public AuthorWithBooksResponseDto getAuthor(Long id) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Author not found with id: " + id));
        return AuthorMapper.mapToAuthorWithBooks(author);
    }

    @Override
    public List<AuthorResponseDto> getAllAuthors() {
        List<Author> authors = authorRepository.findAll();
        return authors.stream()
                .map(AuthorMapper::mapToAuthorResponse)
                .collect(Collectors.toList());
    }

    @Override
    public AuthorResponseDto updateAuthor(Long id, AuthorRequestDto authorRequestDto) {
        Author authorToUpdate = authorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Author not found with id: " + id));
        authorToUpdate.setName(authorRequestDto.getName());
        authorToUpdate.setBirthDate(authorRequestDto.getBirthDate());
        authorToUpdate.setCountry(authorRequestDto.getCountry());
        authorRepository.save(authorToUpdate);
        return AuthorMapper.mapToAuthorResponse(authorToUpdate);
    }

    @Override
    public void deleteAuthor(Long id) {
        authorRepository.deleteById(id);
    }
}
