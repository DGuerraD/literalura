package com.alura.literalura.console;
private void listarLibros() {
List<Book> books = bookRepository.findAllByOrderByTitleAsc();
if (books.isEmpty()) {
System.out.println("No hay libros registrados.\n");
return;
}
System.out.println("\nLibros registrados:\n--------------------");
books.forEach(b -> System.out.printf("- %s (%s) – %s [descargas: %d]\n",
b.getTitle(), b.getLanguage(), NameUtils.formatLastCommaFirst(b.getAuthor().getName()), b.getDownloadCount()));
System.out.println();
}


private void listarAutores() {
List<Author> authors = authorRepository.findAll();
if (authors.isEmpty()) {
System.out.println("No hay autores registrados.\n");
return;
}
System.out.println("\nAutores registrados:\n--------------------");
authors.forEach(a -> System.out.printf("- %s %s\n",
NameUtils.formatLastCommaFirst(a.getName()), yearsSpan(a)));
System.out.println();
}


private String yearsSpan(Author a) {
String b = Optional.ofNullable(a.getBirthYear()).map(Object::toString).orElse("?");
String d = Optional.ofNullable(a.getDeathYear()).map(Object::toString).orElse("?");
return "(" + b + " - " + d + ")";
}


private void listarAutoresVivos(Scanner sc) {
System.out.print("Ingresa un año (e.g., 1600): ");
while (!sc.hasNextInt()) { sc.next(); System.out.print("Año válido: "); }
int year = sc.nextInt(); sc.nextLine();


List<Author> alive = authorRepository.findAliveInYear(year);
if (alive.isEmpty()) {
System.out.println("No se encontraron autores vivos en ese año.\n");
return;
}
System.out.printf("\nAutores vivos en %d:\n--------------------\n", year);
alive.forEach(a -> System.out.println("- " + NameUtils.formatLastCommaFirst(a.getName()) + " " + yearsSpan(a)));
System.out.println();
}


private void listarLibrosPorIdioma(Scanner sc) {
System.out.print("Ingresa el idioma [EN, ES, FR, PT]: ");
String code = sc.nextLine().trim().toUpperCase(Locale.ROOT);
if (!(code.equals("EN") || code.equals("ES") || code.equals("FR") || code.equals("PT"))) {
System.out.println("Código inválido. Usa EN, ES, FR o PT.\n");
return;
}
List<Book> books = bookRepository.findByLanguageIgnoreCase(code);
if (books.isEmpty()) {
System.out.println("No hay libros registrados en ese idioma.\n");
return;
}
System.out.printf("\nLibros en %s:\n-----------\n", code);
books.forEach(b -> System.out.printf("- %s – %s [descargas: %d]%n",
b.getTitle(), NameUtils.formatLastCommaFirst(b.getAuthor().getName()), b.getDownloadCount()));
System.out.println();
}
}