package com.example.libraryApi.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BookSimpleResponseDto {
    private Long id;
    private String title;
    private String isbn;
    private Integer publicationYear;
    private String genre;
    private AuthorSimpleDto author;
}
