package com.libdoctor.catalog.infraestructure.adapters.out;

import com.libdoctor.catalog.domain.model.Book;
import com.libdoctor.catalog.domain.ports.out.BookRepositoryPort;
import com.libdoctor.catalog.infraestructure.adapters.out.persistence.BookEntity;
import com.libdoctor.catalog.infraestructure.adapters.out.persistence.BookPanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.Optional;

@ApplicationScoped
public class BookRepositoryAdapter implements BookRepositoryPort {  // ← faltava isso

    @Inject
    BookPanacheRepository panacheRepository;

    @Override
    public Optional<Book> findByIsbn(String isbn) {
        return panacheRepository.findByIdOptional(isbn)
                .map(this::toModel);
    }

    @Override
    @Transactional
    public void save(Book book) {
        BookEntity entity = toEntity(book);
        panacheRepository.persist(entity);
    }

    private Book toModel(BookEntity entity) {
        return new Book(entity.isbn, entity.title, entity.author);
    }

    private BookEntity toEntity(Book book) {
        BookEntity entity = new BookEntity();
        entity.isbn = book.getIsbn();
        entity.title = book.getTitle();
        entity.author = book.getAuthor();
        return entity;
    }
}