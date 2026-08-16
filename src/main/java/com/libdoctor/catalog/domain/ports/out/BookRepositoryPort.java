package com.libdoctor.catalog.domain.ports.out;

import com.libdoctor.catalog.domain.model.Book;

import java.util.Optional;

public interface BookRepositoryPort {
    Optional<Book> findByIsbn(String isbn);
    void save(Book book);
}

