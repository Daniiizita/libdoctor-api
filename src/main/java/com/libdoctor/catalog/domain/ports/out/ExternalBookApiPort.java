package com.libdoctor.catalog.domain.ports.out;

import com.libdoctor.catalog.domain.model.Book;

import java.util.Optional;

public interface ExternalBookApiPort {
    Optional<Book> fetchFromExternalApi(String isbn);
}
