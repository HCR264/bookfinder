// Controlador REST
package com.trainibit.labs.bookfinder.controller;

import com.trainibit.labs.bookfinder.model.Book;
import com.trainibit.labs.bookfinder.service.BookService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/v1/books")
public class BookController {

    private static final Logger logger = LoggerFactory.getLogger(BookController.class);

    @Autowired
    private BookService bookService;

    @GetMapping // Indica que cuando venga una petición será atendida por getBooks()
    public List<Book> getBooks() {
        logger.info("Getting all books");
        return bookService.findAll();
    }

    @GetMapping("/{id}")
    public Book getById(@PathVariable int id) {
        logger.info("Getting book with id {}", id);
        return bookService.getById(id);
    }

    @PostMapping
    public void save(@RequestBody Book book) {
        logger.info("Saving book {}", book.getTitle());
        bookService.save(book);
    }
}
