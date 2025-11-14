package com.example.libraryApi.dto;

import com.example.libraryApi.entity.Book;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AuthorWithBooksResponseDto {
    private Long id;
    private String name;
    private LocalDate birthDate;
    private String country;
    private List<Book> books;
}
