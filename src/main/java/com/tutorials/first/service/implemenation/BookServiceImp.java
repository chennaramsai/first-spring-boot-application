package com.tutorials.first.service.implemenation;

import com.tutorials.first.entity.Book;
import com.tutorials.first.entity.BookResponse;

public interface BookServiceImp {

    Book save(Book book);

    BookResponse createBook(Book book);

    BookResponse fetchBook(Long bookId);

    Book updateBook(Book book);

    BookResponse deleteBook(Long bookId);
}
