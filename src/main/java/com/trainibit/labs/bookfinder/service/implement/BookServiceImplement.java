package com.trainibit.labs.bookfinder.service.implement;

import com.trainibit.labs.bookfinder.model.Book;
import com.trainibit.labs.bookfinder.service.BookService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class BookServiceImplement implements BookService {

    private final List<Book> books = new ArrayList<>(Arrays.asList(
            new Book(1, "El quijote", "Miguel Cervantes"),
            new Book(2,"Cien anios Soledad", "Garcia Marquez"),
            new Book(3, "Rayuela", "Julio Cortazar"),
            new Book(4, "Oliver Twist", "Charles Dickens")
    ));

    @Override
    public List<Book> findAll() {
        return books;
    }

    @Override
    public Book getById(int id) {
        return books.stream().filter(book -> book.getId() == id).findFirst().orElse(null);
        // cambiamos la lista a un stream, se filtran usando una función lambda, se toma el primer elemento y se retorna.
        // Sí la busqueda no coincide se retorna un Null.
    }

    @Override
    public void save(Book book){
        books.add(book);
    }
}
