package com.libdoctor.catalog.domain.ports.in;

import com.libdoctor.catalog.domain.model.Book;

import java.util.List;
import java.util.Optional;

//Quem chama são os adaptadores de entrada (como o REST Resource).
public interface BookServicePort {
    Book findByIsbn(String isbn);
    List<Book> listAll();
    Book save (Book book);
}
