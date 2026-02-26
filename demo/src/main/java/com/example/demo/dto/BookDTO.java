package com.example.demo.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class BookDTO {

    @NotBlank
    private String bookName;

    @NotBlank
    private String genre;

    @NotBlank
    private String author;
}
