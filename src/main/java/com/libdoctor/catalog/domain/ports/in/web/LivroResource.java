package com.libdoctor.catalog.domain.ports.in.web;

import com.libdoctor.catalog.domain.model.Book;
import com.libdoctor.catalog.domain.ports.in.BookServicePort;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/livros")
@Produces (MediaType.APPLICATION_JSON)
public class LivroResource {

    private final BookServicePort bookService;

    public LivroResource(BookServicePort bookService){
        this.bookService = bookService;
    }

    @GET
    @Path("/{isbn}")
    public Response buscar(@PathParam("isbn") String isbn) {
        Book book = bookService.findByIsbn(isbn);
        return Response.ok(book).build();
    }

}
