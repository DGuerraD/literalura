package com.alura.literalura.dto;


import lombok.Data;


import java.util.List;


@Data
public class GutendexBook {
private Long id;
private String title;
private List<GutendexAuthor> authors;
private List<String> languages;
private Integer download_count;
}