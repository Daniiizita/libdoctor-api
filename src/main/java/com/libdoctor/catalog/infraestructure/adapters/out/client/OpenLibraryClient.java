package com.libdoctor.catalog.infraestructure.adapters.out.client;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient; // ✅ esse fica igual
import java.util.Map;

@RegisterRestClient(configKey = "open-library-api")
@Path("/api/books")
public interface OpenLibraryClient {

    @GET
    Map<String, Object> fetchByIsbn(
            @QueryParam("bibkeys") String bibkeys,
            @QueryParam("format") String format,
            @QueryParam("jscmd") String jscmd
    );
}
