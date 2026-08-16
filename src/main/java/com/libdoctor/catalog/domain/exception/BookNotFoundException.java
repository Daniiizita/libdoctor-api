package com.libdoctor.catalog.domain.exception;

public class BookNotFoundException extends RuntimeException {
    public BookNotFoundException (String isbn){
        super("Book with ISBN " + isbn + " not found in local repository or external API.");
    }
}
