package com.alura.literalura.service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;


import java.util.Comparator;
import java.util.List;
import java.util.Locale;


@Service
@RequiredArgsConstructor
public class BookService {
private static final Logger log = LoggerFactory.getLogger(BookService.class);


private final GutendexClient gutendexClient;
private final AuthorRepository authorRepository;
private final BookRepository bookRepository;


public record SearchResult(SearchStatus status, Book book) {}
public enum SearchStatus { SAVED, ALREADY_EXISTS, NOT_FOUND }


public SearchResult searchAndSaveByTitle(String query) {
GutendexResponse response = gutendexClient.search(query);
if (response == null || response.getResults() == null || response.getResults().isEmpty()) {
return new SearchResult(SearchStatus.NOT_FOUND, null);
}


// Elegimos el resultado con más descargas (heurística útil)
GutendexBook gb = response.getResults().stream()
.max(Comparator.comparing(g -> g.getDownload_count() == null ? 0 : g.getDownload_count()))
.orElse(response.getResults().getFirst());


Long gutendexId = gb.getId();
if (gutendexId != null && bookRepository.existsByGutendexId(gutendexId)) {
return new SearchResult(SearchStatus.ALREADY_EXISTS, null);
}


// Autor
Author author = mapOrFindAuthor(gb.getAuthors());


// Idioma (si hay varios, tomamos el primero)
String language = "";
List<String> langs = gb.getLanguages();
if (langs != null && !langs.isEmpty()) {
language = langs.get(0).toUpperCase(Locale.ROOT);
}


// Crear y guardar libro
Book book = new Book();
book.setTitle(gb.getTitle());
book.setLanguage(language);
book.setDownloadCount(gb.getDownload_count());
book.setGutendexId(gb.getId());
book.setAuthor(author);


Book saved = bookRepository.save(book);
return new SearchResult(SearchStatus.SAVED, saved);
}


private Author mapOrFindAuthor(List<GutendexAuthor> apiAuthors) {
String name = (apiAuthors != null && !apiAuthors.isEmpty()) ? apiAuthors.get(0).getName() : "Autor Desconocido";
Integer birth = (apiAuthors != null && !apiAuthors.isEmpty()) ? apiAuthors.get(0).getBirth_year() : null;
Integer death = (apiAuthors != null && !apiAuthors.isEmpty()) ? apiAuthors.get(0).getDeath_year() : null;


return authorRepository.findByNameIgnoreCase(name)
.orElseGet(() -> {
Author a = new Author();
a.setName(name);
a.setBirthYear(birth);
a.setDeathYear(death);
return authorRepository.save(a);
});
}
}