package com.libdoctor.catalog.infraestructure.adapters.out.persistence;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class BookPanacheRepository implements PanacheRepositoryBase<BookEntity, String> {
}
