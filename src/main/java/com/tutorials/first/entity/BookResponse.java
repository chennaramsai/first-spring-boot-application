package com.tutorials.first.entity;


import lombok.Data;

@Data
public class BookResponse {

    private int statusCode;
    private String message;
    private Book book;
}
