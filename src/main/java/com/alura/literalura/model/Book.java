package com.alura.literalura.model;


import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "books", uniqueConstraints = {
@UniqueConstraint(columnNames = {"gutendex_id"})
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @ToString(exclude = "author")
public class Book {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;


@Column(nullable = false)
private String title;


@Column(length = 5)
private String language; // EN, ES, FR, PT


private Integer downloadCount;


@Column(name = "gutendex_id", unique = true)
private Long gutendexId;


@ManyToOne(optional = false, fetch = FetchType.EAGER)
private Author author;
}