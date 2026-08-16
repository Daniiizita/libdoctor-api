package com.libdoctor.catalog.application.services;

import com.libdoctor.catalog.domain.exception.BookNotFoundException;
import com.libdoctor.catalog.domain.model.Book;
import com.libdoctor.catalog.domain.ports.in.BookServicePort;
import com.libdoctor.catalog.domain.ports.out.BookRepositoryPort;
import com.libdoctor.catalog.domain.ports.out.ExternalBookApiPort;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class BookService implements BookServicePort {

    private final BookRepositoryPort repository;
    private final ExternalBookApiPort externalApi;

    public BookService(BookRepositoryPort repository,
                       ExternalBookApiPort externalApi){
        this.repository = repository;
        this.externalApi = externalApi;
    }

    @Override
    public Book findByIsbn(String isbn) {
        return repository.findByIsbn(isbn)
                .orElseGet(() -> externalApi
                        .fetchFromExternalApi(isbn)
                        .orElseThrow(() -> new BookNotFoundException(isbn)));
    }

    @Override
    public List<Book> listAll() {
        return List.of();
    }

    @Override
    public Book save(Book book) {
        return null;
    }


}
