package com.alura.literalura.model;


import jakarta.persistence.*;
import lombok.*;


import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "authors", uniqueConstraints = {
@UniqueConstraint(columnNames = {"name"})
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @ToString(exclude = "books")
public class Author {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;


@Column(nullable = false)
private String name; // Nombre completo "Nombre Apellido"


private Integer birthYear;
private Integer deathYear;


@OneToMany(mappedBy = "author", cascade = CascadeType.ALL, orphanRemoval = false)
private List<Book> books = new ArrayList<>();
}