package com.tutorials.first.service;

import com.tutorials.first.entity.Book;
import com.tutorials.first.entity.BookResponse;
import com.tutorials.first.repository.BookRepository;
import com.tutorials.first.service.implemenation.BookServiceImp;
import org.springframework.stereotype.Service;

@Service
public class BookService implements BookServiceImp {

    private BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public BookResponse createBook(Book book)
    {
        Book createdBook = bookRepository.save(book);
        BookResponse response = new BookResponse();
        response.setBook(createdBook);
        response.setStatusCode(200);
        response.setMessage("Book created successfully");
        return response;
    }

    public BookResponse fetchBook(Long bookId)
    {
        BookResponse response = new BookResponse();
        Book fetchBook = new Book();
        if(bookRepository.existsById(bookId)) {
            fetchBook = bookRepository.getReferenceById(bookId);
            response.setBook(fetchBook);
            response.setMessage("Book fetched successfully");
            response.setStatusCode(200);
        } else  {
            response.setMessage("There is no Book with id " + bookId);
            response.setStatusCode(200);
        }
        return response;
    }

    @Override
    public Book updateBook(Book book) {
        Book updatedBook = new Book();
        if(bookRepository.existsById(book.getId()))
        {
            updatedBook = bookRepository.save(book);
        }
        return updatedBook;
    }

    @Override
    public BookResponse deleteBook(Long bookId) {
        BookResponse response = new BookResponse();
        if(bookRepository.existsById(bookId))
        {
            bookRepository.deleteById(bookId);
            response.setStatusCode(200);
            response.setMessage("The book is deleted successfully with id " + bookId);
        }
        return response;
    }

    @Override
    public Book save(Book book) {
        return null;
    }
}
