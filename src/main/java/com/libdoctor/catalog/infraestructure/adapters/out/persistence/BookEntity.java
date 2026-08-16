package com.libdoctor.catalog.infraestructure.adapters.out.persistence;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

@Entity
@Table(name = "books")
public class BookEntity {

    @Id
    @Column(name = "isbn", nullable = false, unique = true)
    public String isbn;

    @Column(name = "title", nullable = false)
    public String title;

    @Column(name = "author", nullable = false)
    public String author;

    @Column(name = "year_publication")
    public int yearPublication;
}
