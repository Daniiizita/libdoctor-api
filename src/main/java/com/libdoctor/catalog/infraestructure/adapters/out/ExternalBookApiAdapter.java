package com.libdoctor.catalog.infraestructure.adapters.out;

import com.libdoctor.catalog.domain.model.Book;
import com.libdoctor.catalog.domain.ports.out.ExternalBookApiPort;
import com.libdoctor.catalog.infraestructure.adapters.out.client.OpenLibraryClient;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@ApplicationScoped
public class ExternalBookApiAdapter implements ExternalBookApiPort {

    @RestClient
    OpenLibraryClient openLibraryClient;

    @Override
    public Optional<Book> fetchFromExternalApi(String isbn) {
        try {
            String key = "ISBN:" + isbn;
            Map<String, Object> response = openLibraryClient.fetchByIsbn(key, "json", "data");

            if (response == null || !response.containsKey(key)) {
                return Optional.empty();
            }

            Map<String, Object> bookData = (Map<String, Object>) response.get(key);

            String title = (String) bookData.getOrDefault("title", "Título desconhecido");

            // Pegando o primeiro autor da lista, se existir
            String author = "Autor desconhecido";
            if (bookData.containsKey("authors")) {
                var authors = (java.util.List<Map<String, Object>>) bookData.get("authors");
                if (!authors.isEmpty()) {
                    author = (String) authors.get(0).getOrDefault("name", "Autor desconhecido");
                }
            }

            Book book = new Book(isbn, title, author);
            return Optional.of(book);

        } catch (Exception e) {
            return Optional.empty();
        }
    }

}