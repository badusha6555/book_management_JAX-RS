package com.badusha.service;

import com.badusha.model.BookModel;

import java.awt.print.Book;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BookService {
    private static Map<Integer, BookModel> books = new HashMap<>();
    private static int idCounter = 1;

    public List<BookModel> getAllBooks() {
        return new ArrayList<>(books.values());
    }
    public BookModel getBook(int id) {
        return books.get(id);
    }

    public BookModel addBook(BookModel book) {
        book.setId(idCounter++);
        books.put(book.getId(), book);
        return book;

    }
    public BookModel updateBook(BookModel book,int id) {
        if (books.containsKey(id)) {
            book.setId(id);
            books.put(book.getId(), book);
            return book;
        }
        return null;

    }
    public boolean deleteBook(int id) {
        return books.remove(id) != null;
    }

}
