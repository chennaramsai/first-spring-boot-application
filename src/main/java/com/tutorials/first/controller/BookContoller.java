package com.tutorials.first.controller;

import com.tutorials.first.entity.Book;
import com.tutorials.first.entity.BookResponse;
import com.tutorials.first.service.BookService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/book")
public class BookContoller {

    private BookService bookService;

    public BookContoller(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public String connection()
    {
        return "Success";
    }

    @PostMapping
    public BookResponse createBook(@RequestBody Book book)
    {
        BookResponse response = new BookResponse();
        try {
            response = bookService.createBook(book);
        } catch(Exception ex) {
            response.setStatusCode(500);
            response.setMessage("Error while creating the book");
        }
        return response;
    }

    @GetMapping("/{id}")
    public BookResponse fetchBook(@PathVariable Long id)
    {
        BookResponse response = new BookResponse();
        try {
            response = bookService.fetchBook(id);
        } catch(Exception ex) {
            response.setStatusCode(500);
            response.setMessage("Error while fetching the book");
        }
        return response;
    }

    @PatchMapping
    public Book updateBook(@RequestBody Book book)
    {
        // patch doesn't work using hiberate, it completely updates the row but not partially.
        Book updatedBook = bookService.updateBook(book);
        return updatedBook;
    }

    @DeleteMapping("/{id}")
    public BookResponse deleteBook(@PathVariable Long id)
    {
        BookResponse response = bookService.deleteBook(id);
        return response;
    }
}
